package com.qpay.xcash.ui.membercenter

import androidx.lifecycle.ViewModel
import com.qpay.xcash.network.manager.UserInfoManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

enum class MemberTier {
    BASIC, SILVER, GOLD, PLATINUM, ELITE;

    // 升級目標（Elite 已是最高等級，維持自己）
    val next: MemberTier get() = entries.getOrElse(ordinal + 1) { this }
}

enum class MemberRewardType { CASH_VOUCHER, X_COINS, VIP_DEALS, ZERO_FEES }

enum class MemberMissionType { LINK_BANK, FIRST_TRANSFER, FIRST_CASH_IN, INVITE_FRIEND }

enum class MemberMissionStatus { NOT_STARTED, IN_PROGRESS, COMPLETED }

data class MemberReward(
    val type: MemberRewardType,
    val value: String,           // 權益數值（如「P10 x 2」「+20」），無則「-」
)

data class MemberMission(
    val type: MemberMissionType,
    val status: MemberMissionStatus,
    val progress: Float,         // 0f..1f
    val isLocked: Boolean,       // true = 尚未解鎖，右側顯示 Locked 按鈕
)

data class MemberCenterUiState(
    val memberId: String = "",
    val selectedTier: MemberTier = MemberTier.BASIC,
    val currentTier: MemberTier? = null,     // 使用者目前等級；null = 尚未達成任何等級
    val coupons: Int = 0,
    val vouchers: Int = 0,
    val eTickets: Int = 0,
    val xCoins: Long = 0,
    val xCoinsExpiring: Long = 0,
    val xCoinsExpireDate: String = "",
    val rewards: List<MemberReward> = emptyList(),
    val missions: List<MemberMission> = emptyList(),
) {
    // 選中的等級尚未達成 → 預覽模式
    val isSelectedTierLocked: Boolean
        get() = currentTier == null || selectedTier.ordinal > currentTier.ordinal
    val completedMissions: Int get() = missions.count { it.status == MemberMissionStatus.COMPLETED }
}

@HiltViewModel
class MemberCenterViewModel @Inject constructor(
    userInfoManager: UserInfoManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(MemberCenterUiState())
    val uiState: StateFlow<MemberCenterUiState> = _uiState.asStateFlow()

    init {
        val userInfo = userInfoManager.userInfoFlow.value
        // TODO: 會員等級 / 點數 / 權益 / 任務 API 尚未提供，先以固定假資料呈現（比照 Fake*ApiService 做法，API 完成後改接 Repository）
        _uiState.update {
            it.copy(
                memberId = userInfo?.userId.orEmpty(),
                currentTier = null,
                coupons = 0,
                vouchers = 0,
                eTickets = 0,
                xCoins = 0,
                xCoinsExpiring = 0,
                xCoinsExpireDate = "Nov 30",
                rewards = listOf(
                    MemberReward(MemberRewardType.CASH_VOUCHER, "P10 x 2"),
                    MemberReward(MemberRewardType.X_COINS, "+20"),
                    MemberReward(MemberRewardType.VIP_DEALS, "-"),
                    MemberReward(MemberRewardType.ZERO_FEES, "-"),
                ),
                missions = MemberMissionType.entries.map { type ->
                    MemberMission(
                        type = type,
                        status = MemberMissionStatus.NOT_STARTED,
                        progress = 0f,
                        isLocked = true
                    )
                }
            )
        }
    }

    fun selectTier(tier: MemberTier) {
        _uiState.update { it.copy(selectedTier = tier) }
    }
}
