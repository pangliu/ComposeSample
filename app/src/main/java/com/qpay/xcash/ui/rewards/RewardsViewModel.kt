package com.qpay.xcash.ui.rewards

import androidx.lifecycle.ViewModel
import com.qpay.xcash.network.manager.UserInfoManager
import com.qpay.xcash.ui.membercenter.MemberTier
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

enum class RewardsTab { MY_TICKETS, COUPONS, VOUCHERS, E_TICKETS }

enum class RewardTicketCategory { COUPON, VOUCHER, E_TICKET }

data class RewardTicket(
    val id: Int,
    val name: String,
    val category: RewardTicketCategory,
    val expireDate: String,      // 到期日（如「Dec 30」）
    val benefit: String,         // 優惠內容（如「10% OFF」）
)

data class RewardsUiState(
    val memberId: String = "",
    val currentTier: MemberTier = MemberTier.BASIC,
    val selectedTab: RewardsTab = RewardsTab.MY_TICKETS,
    val tickets: List<RewardTicket> = emptyList(),
) {
    val couponCount: Int get() = countOf(RewardTicketCategory.COUPON)
    val voucherCount: Int get() = countOf(RewardTicketCategory.VOUCHER)
    val eTicketCount: Int get() = countOf(RewardTicketCategory.E_TICKET)

    // My Tickets 顯示全部，其餘分頁依類別過濾
    val visibleTickets: List<RewardTicket>
        get() = when (selectedTab) {
            RewardsTab.MY_TICKETS -> tickets
            RewardsTab.COUPONS -> tickets.filter { it.category == RewardTicketCategory.COUPON }
            RewardsTab.VOUCHERS -> tickets.filter { it.category == RewardTicketCategory.VOUCHER }
            RewardsTab.E_TICKETS -> tickets.filter { it.category == RewardTicketCategory.E_TICKET }
        }

    private fun countOf(category: RewardTicketCategory) = tickets.count { it.category == category }
}

@HiltViewModel
class RewardsViewModel @Inject constructor(
    userInfoManager: UserInfoManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(RewardsUiState())
    val uiState: StateFlow<RewardsUiState> = _uiState.asStateFlow()

    init {
        // TODO: 票券 / 會員等級 API 尚未提供，先以固定假資料呈現（API 完成後改接 Repository）
        _uiState.update {
            it.copy(
                memberId = userInfoManager.userInfoFlow.value?.userId.orEmpty(),
                currentTier = MemberTier.BASIC,
                tickets = listOf(
                    RewardTicket(1, "Partner Discount Coupon", RewardTicketCategory.COUPON, "Dec 30", "10% OFF"),
                    RewardTicket(2, "Cash Voucher", RewardTicketCategory.VOUCHER, "Dec 30", "₱30 Discount"),
                    RewardTicket(3, "Delivery Coupon", RewardTicketCategory.COUPON, "Dec 30", "₱30 Discount"),
                )
            )
        }
    }

    fun selectTab(tab: RewardsTab) {
        _uiState.update { it.copy(selectedTab = tab) }
    }
}
