package com.qpay.xcash.ui.store

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.qpay.xcash.R
import com.qpay.xcash.ui.Routes
import com.qpay.xcash.ui.components.SubPageTopBar
import com.qpay.xcash.ui.store.components.CouponGridSection
import com.qpay.xcash.ui.store.components.ETicketListSection
import com.qpay.xcash.ui.store.components.EventBanner
import com.qpay.xcash.ui.store.components.PartnerSection
import com.qpay.xcash.ui.store.components.StoreBalanceCard
import com.qpay.xcash.ui.store.components.StoreCategoryChips
import com.qpay.xcash.ui.store.components.StoreRewardsSection
import com.qpay.xcash.ui.store.components.StoreTierRewardsSection
import com.qpay.xcash.ui.store.components.ThemeGridSection
import com.qpay.xcash.ui.store.components.ThemeSection
import com.qpay.xcash.ui.theme.AppTheme
import com.qpay.xcash.ui.theme.BlackGoldAssets
import com.qpay.xcash.ui.theme.BlackGoldColors
import com.qpay.xcash.ui.theme.LocalAppAssets
import com.qpay.xcash.ui.theme.LocalAppColors
import com.qpay.xcash.ui.theme.NeonAssets
import com.qpay.xcash.ui.theme.NeonColors

@Composable
fun StoreScreen(
    viewModel: StoreViewModel = hiltViewModel(),
    onBack: () -> Unit = {},
    onNavigate: (String) -> Unit = {},
) {
    val uiState by viewModel.uiState.collectAsState()

    StoreContent(
        uiState = uiState,
        onBack = onBack,
        onCategorySelected = viewModel::selectCategory,
        onPointsHistoryClick = { onNavigate(Routes.POINT_HISTORY) },
    )
}

// TODO: 各按鈕（Terms / Redeem / Preview / Claim / View / Free Spin / More）目標頁面與 API 尚未規劃，暫不處理點擊
@Composable
private fun StoreContent(
    uiState: StoreUiState = StoreUiState(),
    onBack: () -> Unit = {},
    onCategorySelected: (StoreCategory) -> Unit = {},
    onPointsHistoryClick: () -> Unit = {},
) {
    val colors = LocalAppColors.current
    val assets = LocalAppAssets.current.store

    Scaffold(
        containerColor = colors.bg.page,
        contentColor = colors.text.body
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            SubPageTopBar(
                title = stringResource(R.string.store_title),
                onBack = onBack,
                titleBrush = colors.gradient.goldShimmer
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp)
            ) {
                StoreBalanceCard(
                    totalCoins = uiState.totalCoins,
                    monthlyCoins = uiState.monthlyCoins,
                    monthlyExpireDate = uiState.monthlyExpireDate,
                    regularCoins = uiState.regularCoins,
                    onPointsHistoryClick = onPointsHistoryClick
                )

                Spacer(Modifier.height(14.dp))

                StoreCategoryChips(
                    selected = uiState.selectedCategory,
                    onSelected = onCategorySelected
                )

                if (uiState.isSectionVisible(StoreCategory.THEMES)) {
                    Spacer(Modifier.height(18.dp))
                    // Themes 分頁顯示兩欄全部主題；All 分頁維持橫向滑動
                    if (uiState.selectedCategory == StoreCategory.THEMES) {
                        ThemeGridSection(themes = uiState.themes)
                    } else {
                        ThemeSection(themes = uiState.featuredThemes)
                    }
                }

                if (uiState.isSectionVisible(StoreCategory.REWARDS)) {
                    Spacer(Modifier.height(18.dp))
                    // Rewards 分頁列出各等級權益；All 分頁只顯示一排 Member Rewards
                    if (uiState.selectedCategory == StoreCategory.REWARDS) {
                        StoreTierRewardsSection(tierRewards = uiState.tierRewards)
                    } else {
                        StoreRewardsSection(rewards = uiState.rewards)
                    }
                }

                if (uiState.isSectionVisible(StoreCategory.COUPONS)) {
                    Spacer(Modifier.height(18.dp))
                    // Coupons 分頁列出兩欄類別卡；All 分頁只顯示 Partner Coupons 入口
                    if (uiState.selectedCategory == StoreCategory.COUPONS) {
                        CouponGridSection(categories = uiState.couponCategories)
                    } else {
                        PartnerSection(
                            title = stringResource(R.string.store_section_coupons),
                            partnerName = stringResource(R.string.store_partner_coupons),
                            buttonText = stringResource(R.string.store_view),
                            iconRes = assets.partnerCouponIcon
                        )
                    }
                }

                if (uiState.isSectionVisible(StoreCategory.E_TICKETS)) {
                    Spacer(Modifier.height(18.dp))
                    // E-Tickets 分頁列出全部票券；All 分頁只顯示 Partner E-Tickets 入口
                    if (uiState.selectedCategory == StoreCategory.E_TICKETS) {
                        ETicketListSection(tickets = uiState.eTickets)
                    } else {
                        PartnerSection(
                            title = stringResource(R.string.store_section_e_tickets),
                            partnerName = stringResource(R.string.store_partner_e_tickets),
                            buttonText = stringResource(R.string.store_redeem),
                            iconRes = assets.partnerTicketIcon
                        )
                    }
                }

                Spacer(Modifier.height(32.dp))
                EventBanner(maxCoins = uiState.eventMaxCoins)
                Spacer(Modifier.height(24.dp))
            }
        }
    }
}

private val previewUiState = StoreUiState(
    monthlyCoins = 280,
    monthlyExpireDate = "Nov 30",
    regularCoins = 1000,
    themes = listOf(
        StoreTheme(1, "Special Theme", 300, daysLeft = 3),
        StoreTheme(2, "Classic Theme", 150),
        StoreTheme(3, "Classic Theme", 100),
    ),
    rewards = listOf(
        StoreReward(StoreRewardType.CASH_VOUCHER, "₱10 x 2", StoreRewardStatus.AVAILABLE),
        StoreReward(StoreRewardType.X_COINS, "+20", StoreRewardStatus.AVAILABLE),
        StoreReward(StoreRewardType.VIP_DEALS, "-", StoreRewardStatus.LOCKED),
        StoreReward(StoreRewardType.ZERO_FEES, "-", StoreRewardStatus.LOCKED),
    ),
    eventMaxCoins = 100
)

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B, heightDp = 1100)
@Composable
private fun StorePreviewNeon() {
    AppTheme(colors = NeonColors, assets = NeonAssets) {
        StoreContent(uiState = previewUiState)
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505, heightDp = 1100)
@Composable
private fun StorePreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        StoreContent(uiState = previewUiState)
    }
}
