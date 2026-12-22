package com.qpay.xcash.ui.store

import androidx.lifecycle.ViewModel
import com.qpay.xcash.ui.membercenter.MemberTier
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

enum class StoreCategory { ALL, THEMES, REWARDS, COUPONS, E_TICKETS }

enum class StoreRewardType { CASH_VOUCHER, X_COINS, VIP_DEALS, ZERO_FEES }

data class StoreTheme(
    val id: Int,
    val name: String,
    val price: Int,               // 兌換所需 X-Coins；0 = 免費
    val daysLeft: Int? = null,    // 限時商品剩餘天數；null = 不顯示徽章
)

enum class StoreRewardStatus { AVAILABLE, LOCKED, CLAIMED }

data class StoreReward(
    val type: StoreRewardType,
    val value: String,            // 權益數值（如「₱10 x 2」），無則「-」
    val status: StoreRewardStatus,
    val isViewAction: Boolean = false, // true = 按鈕顯示 View（合作商優惠），否則 Claim
)

enum class StoreCouponIcon { STORE, TRANSPORT }

// Coupons 分頁：可用 X-Coins 兌換的優惠券類別
data class StoreCouponCategory(
    val id: Int,
    val name: String,
    val icon: StoreCouponIcon = StoreCouponIcon.STORE,
)

// E-Tickets 分頁：可用 X-Coins 兌換的電子票券
data class StoreETicket(
    val id: Int,
    val name: String,             // 商家 + 面額（如「7-Eleven ₱150」）
    val price: Int,               // 兌換所需 X-Coins
)

// Rewards 分頁：每個會員等級的專屬權益
data class StoreTierRewards(
    val tier: MemberTier,
    val rewards: List<StoreReward>,
)

private const val FEATURED_THEME_COUNT = 3

data class StoreUiState(
    val monthlyCoins: Long = 0,
    val monthlyExpireDate: String = "",
    val regularCoins: Long = 0,
    val selectedCategory: StoreCategory = StoreCategory.ALL,
    val themes: List<StoreTheme> = emptyList(),
    val rewards: List<StoreReward> = emptyList(),
    val tierRewards: List<StoreTierRewards> = emptyList(),
    val couponCategories: List<StoreCouponCategory> = emptyList(),
    val eTickets: List<StoreETicket> = emptyList(),
    val eventMaxCoins: Int = 0,
) {
    val totalCoins: Long get() = monthlyCoins + regularCoins

    // All 分頁的橫向列只放精選的前幾個；Themes 分頁顯示全部
    val featuredThemes: List<StoreTheme> get() = themes.take(FEATURED_THEME_COUNT)

    // 選 All 顯示全部區塊，其餘只顯示對應區塊
    fun isSectionVisible(category: StoreCategory): Boolean =
        selectedCategory == StoreCategory.ALL || selectedCategory == category
}

@HiltViewModel
class StoreViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(StoreUiState())
    val uiState: StateFlow<StoreUiState> = _uiState.asStateFlow()

    init {
        // TODO: 商城 API 尚未提供，先以設計稿的固定假資料呈現（API 完成後改接 Repository）
        _uiState.update {
            it.copy(
                monthlyCoins = 280,
                monthlyExpireDate = "Nov 30",
                regularCoins = 1000,
                themes = listOf(
                    StoreTheme(id = 1, name = "Special Theme", price = 300, daysLeft = 3),
                    StoreTheme(id = 2, name = "Classic Theme", price = 150),
                    StoreTheme(id = 3, name = "Classic Theme", price = 150),
                    StoreTheme(id = 4, name = "Classic Theme", price = 120),
                    StoreTheme(id = 5, name = "Basic Theme", price = 0),
                    StoreTheme(id = 6, name = "Basic Theme", price = 0),
                ),
                rewards = listOf(
                    StoreReward(StoreRewardType.CASH_VOUCHER, "₱10 x 2", StoreRewardStatus.AVAILABLE),
                    StoreReward(StoreRewardType.X_COINS, "+20", StoreRewardStatus.AVAILABLE),
                    StoreReward(StoreRewardType.VIP_DEALS, "-", StoreRewardStatus.LOCKED),
                    StoreReward(StoreRewardType.ZERO_FEES, "-", StoreRewardStatus.LOCKED),
                ),
                tierRewards = fakeTierRewards(),
                eTickets = listOf(
                    StoreETicket(id = 1, name = "7-Eleven ₱150", price = 150),
                    StoreETicket(id = 2, name = "7-Eleven ₱250", price = 250),
                    StoreETicket(id = 3, name = "7-Eleven ₱500", price = 500),
                    StoreETicket(id = 4, name = "Jollibee ₱200", price = 200),
                    StoreETicket(id = 5, name = "Jollibee ₱600", price = 600),
                    StoreETicket(id = 6, name = "Jollibee ₱800", price = 800),
                    StoreETicket(id = 7, name = "McDonald's ₱500", price = 500),
                ),
                couponCategories = listOf(
                    StoreCouponCategory(id = 1, name = "Fast Food & Dining"),
                    StoreCouponCategory(id = 2, name = "Coffee & Beverages"),
                    StoreCouponCategory(id = 3, name = "Convenience Stores"),
                    StoreCouponCategory(id = 4, name = "Supermarkets"),
                    StoreCouponCategory(id = 5, name = "Ride-Hailing", icon = StoreCouponIcon.TRANSPORT),
                    StoreCouponCategory(id = 6, name = "Food Delivery", icon = StoreCouponIcon.TRANSPORT),
                    StoreCouponCategory(id = 7, name = "Mobile Load"),
                    StoreCouponCategory(id = 8, name = "Data Promos"),
                ),
                eventMaxCoins = 100
            )
        }
    }

    private fun fakeTierRewards(): List<StoreTierRewards> {
        val claimed = StoreRewardStatus.CLAIMED
        val available = StoreRewardStatus.AVAILABLE
        val locked = StoreRewardStatus.LOCKED
        return listOf(
            tierRewards(MemberTier.BASIC, "₱10 x 2", "+20", "-", "-", listOf(claimed, claimed, locked, locked), hasPartnerOffers = false),
            tierRewards(MemberTier.SILVER, "₱15 x 2", "+20", "Partner Offers", "x 2", listOf(claimed, claimed, available, available)),
            tierRewards(MemberTier.GOLD, "₱25 x 2", "+50", "Partner Offers", "x 2", List(4) { locked }),
            tierRewards(MemberTier.PLATINUM, "₱20 x 4", "+80", "Partner Offers", "x 4", List(4) { locked }),
            tierRewards(MemberTier.ELITE, "₱25 x 4", "+100", "Partner Offers", "x 6", List(4) { locked }),
        )
    }

    private fun tierRewards(
        tier: MemberTier,
        cashVoucher: String,
        xCoins: String,
        vipDeals: String,
        zeroFees: String,
        statuses: List<StoreRewardStatus>,
        hasPartnerOffers: Boolean = true,
    ) = StoreTierRewards(
        tier = tier,
        rewards = listOf(
            StoreReward(StoreRewardType.CASH_VOUCHER, cashVoucher, statuses[0]),
            StoreReward(StoreRewardType.X_COINS, xCoins, statuses[1]),
            StoreReward(StoreRewardType.VIP_DEALS, vipDeals, statuses[2], isViewAction = hasPartnerOffers),
            StoreReward(StoreRewardType.ZERO_FEES, zeroFees, statuses[3]),
        )
    )

    fun selectCategory(category: StoreCategory) {
        _uiState.update { it.copy(selectedCategory = category) }
    }
}
