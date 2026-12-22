package com.qpay.xcash.ui.store.pointhistory

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.time.LocalDateTime
import java.time.YearMonth
import javax.inject.Inject

enum class PointHistoryTab { ALL, EARNED, USED, EXPIRED }

enum class PointRecordType { EARNED, USED, EXPIRED }

data class PointRecord(
    val id: Int,
    val title: String,
    val dateTime: LocalDateTime,
    val amount: Int,             // 獲得為正數，使用 / 過期為負數
    val type: PointRecordType,
)

data class PointHistoryUiState(
    val balance: Long = 0,
    val selectedTab: PointHistoryTab = PointHistoryTab.ALL,
    val selectedMonth: YearMonth = YearMonth.now(),
    val latestMonth: YearMonth = YearMonth.now(),  // 可切換到的最後月份
    val records: List<PointRecord> = emptyList(),
) {
    val canGoNext: Boolean get() = selectedMonth < latestMonth

    // 依選中的月份與分頁過濾
    val visibleRecords: List<PointRecord>
        get() = records.filter { record ->
            YearMonth.from(record.dateTime) == selectedMonth && when (selectedTab) {
                PointHistoryTab.ALL -> true
                PointHistoryTab.EARNED -> record.type == PointRecordType.EARNED
                PointHistoryTab.USED -> record.type == PointRecordType.USED
                PointHistoryTab.EXPIRED -> record.type == PointRecordType.EXPIRED
            }
        }
}

@HiltViewModel
class PointHistoryViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(PointHistoryUiState())
    val uiState: StateFlow<PointHistoryUiState> = _uiState.asStateFlow()

    init {
        // TODO: 點數紀錄 API 尚未提供，先以固定假資料呈現（API 完成後改接 Repository，預設月份改為當月）
        val fakeMonth = YearMonth.of(2026, 11)
        _uiState.update {
            it.copy(
                balance = 1280,
                selectedMonth = fakeMonth,
                latestMonth = maxOf(YearMonth.now(), fakeMonth),
                records = fakeRecords()
            )
        }
    }

    fun selectTab(tab: PointHistoryTab) {
        _uiState.update { it.copy(selectedTab = tab) }
    }

    fun previousMonth() {
        _uiState.update { it.copy(selectedMonth = it.selectedMonth.minusMonths(1)) }
    }

    fun nextMonth() {
        _uiState.update {
            if (it.canGoNext) it.copy(selectedMonth = it.selectedMonth.plusMonths(1)) else it
        }
    }

    private fun fakeRecords(): List<PointRecord> {
        fun at(day: Int, hour: Int, minute: Int) = LocalDateTime.of(2026, 11, day, hour, minute)
        return listOf(
            PointRecord(1, "Points Expired", at(29, 19, 30), -110, PointRecordType.EXPIRED),
            PointRecord(2, "Points Discount", at(28, 19, 30), -110, PointRecordType.USED),
            PointRecord(3, "Daily Check-in Bonus", at(26, 9, 12), 10, PointRecordType.EARNED),
            PointRecord(4, "7-Eleven ₱150 E-Voucher", at(22, 14, 45), -150, PointRecordType.USED),
            PointRecord(5, "Merchant Spend Rebate", at(20, 19, 30), 100, PointRecordType.EARNED),
            PointRecord(6, "Merchant Spend Rebate", at(18, 19, 30), 50, PointRecordType.EARNED),
            PointRecord(7, "Points Expired", at(15, 19, 30), -110, PointRecordType.EXPIRED),
            PointRecord(8, "Transfer Cash Out Reward", at(12, 11, 20), 20, PointRecordType.EARNED),
            PointRecord(9, "Jollibee ₱100 Discount Voucher", at(5, 13, 5), -100, PointRecordType.USED),
            PointRecord(10, "Points Expired", at(1, 19, 56), -110, PointRecordType.EXPIRED),
        )
    }
}
