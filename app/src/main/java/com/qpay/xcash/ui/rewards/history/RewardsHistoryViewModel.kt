package com.qpay.xcash.ui.rewards.history

import androidx.lifecycle.ViewModel
import com.qpay.xcash.ui.components.HistoryRecordType
import com.qpay.xcash.ui.components.HistoryTab
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.time.LocalDateTime
import java.time.YearMonth
import javax.inject.Inject

data class RewardRecord(
    val id: Int,
    val name: String,
    val dateTime: LocalDateTime,
    val type: HistoryRecordType,
)

// 會員卡資料由 RewardsViewModel 提供（同一個 REWARDS_FLOW），這裡只管歷史紀錄
data class RewardsHistoryUiState(
    val selectedTab: HistoryTab = HistoryTab.ALL,
    val selectedMonth: YearMonth = YearMonth.now(),
    val latestMonth: YearMonth = YearMonth.now(),  // 可切換到的最後月份
    val records: List<RewardRecord> = emptyList(),
) {
    val canGoNext: Boolean get() = selectedMonth < latestMonth

    // 依選中的月份與分頁過濾
    val visibleRecords: List<RewardRecord>
        get() = records.filter {
            YearMonth.from(it.dateTime) == selectedMonth && selectedTab.accepts(it.type)
        }
}

@HiltViewModel
class RewardsHistoryViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(RewardsHistoryUiState())
    val uiState: StateFlow<RewardsHistoryUiState> = _uiState.asStateFlow()

    init {
        // TODO: 票券紀錄 API 尚未提供，先以固定假資料呈現（API 完成後改接 Repository，預設月份改為當月）
        val fakeMonth = YearMonth.of(2026, 11)
        _uiState.update {
            it.copy(
                selectedMonth = fakeMonth,
                latestMonth = maxOf(YearMonth.now(), fakeMonth),
                records = fakeRecords()
            )
        }
    }

    fun selectTab(tab: HistoryTab) {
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

    private fun fakeRecords(): List<RewardRecord> {
        fun at(day: Int, hour: Int, minute: Int) = LocalDateTime.of(2026, 11, day, hour, minute)
        return listOf(
            RewardRecord(1, "Partner Discount Coupon", at(28, 19, 30), HistoryRecordType.EARNED),
            RewardRecord(2, "Partner Discount Coupon", at(26, 19, 30), HistoryRecordType.USED),
            RewardRecord(3, "Cash Voucher", at(26, 9, 12), HistoryRecordType.EARNED),
            RewardRecord(4, "Delivery Coupon", at(22, 14, 45), HistoryRecordType.EARNED),
            RewardRecord(5, "Delivery Coupon", at(10, 15, 0), HistoryRecordType.EXPIRED),
        )
    }
}
