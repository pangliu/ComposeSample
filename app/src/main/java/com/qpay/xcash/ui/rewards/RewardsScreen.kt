package com.qpay.xcash.ui.rewards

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
import com.qpay.xcash.ui.rewards.components.RewardTicketList
import com.qpay.xcash.ui.rewards.components.RewardsMemberCard
import com.qpay.xcash.ui.rewards.components.RewardsTabRow
import com.qpay.xcash.ui.theme.AppTheme
import com.qpay.xcash.ui.theme.BlackGoldAssets
import com.qpay.xcash.ui.theme.BlackGoldColors
import com.qpay.xcash.ui.theme.LocalAppColors
import com.qpay.xcash.ui.theme.NeonAssets
import com.qpay.xcash.ui.theme.NeonColors

@Composable
fun RewardsScreen(
    viewModel: RewardsViewModel = hiltViewModel(),
    onBack: () -> Unit = {},
    onNavigate: (String) -> Unit = {},
) {
    val uiState by viewModel.uiState.collectAsState()

    RewardsContent(
        uiState = uiState,
        onBack = onBack,
        onTabSelected = viewModel::selectTab,
        onViewHistoryClick = { onNavigate(Routes.REWARDS_HISTORY) },
    )
}

// TODO: Use 目標頁面與 API 尚未規劃，暫不處理點擊
@Composable
private fun RewardsContent(
    uiState: RewardsUiState = RewardsUiState(),
    onBack: () -> Unit = {},
    onTabSelected: (RewardsTab) -> Unit = {},
    onViewHistoryClick: () -> Unit = {},
) {
    val colors = LocalAppColors.current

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
                title = stringResource(R.string.rewards_title),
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
                RewardsMemberCard(
                    tier = uiState.currentTier,
                    memberId = uiState.memberId,
                    coupons = uiState.couponCount,
                    vouchers = uiState.voucherCount,
                    eTickets = uiState.eTicketCount,
                    onViewHistoryClick = onViewHistoryClick
                )

                Spacer(Modifier.height(16.dp))

                RewardsTabRow(
                    selected = uiState.selectedTab,
                    onSelected = onTabSelected
                )

                Spacer(Modifier.height(16.dp))

                RewardTicketList(tickets = uiState.visibleTickets)

                Spacer(Modifier.height(24.dp))
            }
        }
    }
}

private val previewUiState = RewardsUiState(
    memberId = "8829031",
    tickets = listOf(
        RewardTicket(1, "Partner Discount Coupon", RewardTicketCategory.COUPON, "Dec 30", "10% OFF"),
        RewardTicket(2, "Cash Voucher", RewardTicketCategory.VOUCHER, "Dec 30", "₱30 Discount"),
        RewardTicket(3, "Delivery Coupon", RewardTicketCategory.COUPON, "Dec 30", "₱30 Discount"),
    )
)

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun RewardsPreviewNeon() {
    AppTheme(colors = NeonColors, assets = NeonAssets) {
        RewardsContent(uiState = previewUiState)
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun RewardsPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        RewardsContent(uiState = previewUiState)
    }
}
