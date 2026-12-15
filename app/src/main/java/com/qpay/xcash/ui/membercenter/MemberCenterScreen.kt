package com.qpay.xcash.ui.membercenter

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
import com.qpay.xcash.ui.components.SubPageTopBar
import com.qpay.xcash.ui.membercenter.components.MemberCard
import com.qpay.xcash.ui.membercenter.components.MemberStatsRow
import com.qpay.xcash.ui.membercenter.components.MemberTierTabs
import com.qpay.xcash.ui.membercenter.components.PointsAndCheckInRow
import com.qpay.xcash.ui.membercenter.components.TierRewardsSection
import com.qpay.xcash.ui.membercenter.components.UpgradeMissionSection
import com.qpay.xcash.ui.theme.AppTheme
import com.qpay.xcash.ui.theme.BlackGoldAssets
import com.qpay.xcash.ui.theme.BlackGoldColors
import com.qpay.xcash.ui.theme.LocalAppColors
import com.qpay.xcash.ui.theme.NeonAssets
import com.qpay.xcash.ui.theme.NeonColors

@Composable
fun MemberCenterScreen(
    viewModel: MemberCenterViewModel = hiltViewModel(),
    onBack: () -> Unit = {},
) {
    val uiState by viewModel.uiState.collectAsState()

    MemberCenterContent(
        uiState = uiState,
        onBack = onBack,
        onTierSelected = viewModel::selectTier,
    )
}

@Composable
private fun MemberCenterContent(
    uiState: MemberCenterUiState = MemberCenterUiState(),
    onBack: () -> Unit = {},
    onTierSelected: (MemberTier) -> Unit = {},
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
                title = stringResource(R.string.member_center_title),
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
                MemberTierTabs(
                    selectedTier = uiState.selectedTier,
                    onTierSelected = onTierSelected
                )

                Spacer(Modifier.height(16.dp))

                MemberCard(
                    tier = uiState.selectedTier,
                    memberId = uiState.memberId,
                    isLocked = uiState.isSelectedTierLocked,
                    onXpDetailsClick = { /* TODO: XP Details 頁面尚未規劃 */ }
                )

                Spacer(Modifier.height(12.dp))

                MemberStatsRow(
                    coupons = uiState.coupons,
                    vouchers = uiState.vouchers,
                    eTickets = uiState.eTickets
                )

                Spacer(Modifier.height(12.dp))

                PointsAndCheckInRow(
                    xCoins = uiState.xCoins,
                    xCoinsExpiring = uiState.xCoinsExpiring,
                    xCoinsExpireDate = uiState.xCoinsExpireDate,
                    onStoreClick = { /* TODO: X-Cash Store 頁面尚未規劃 */ },
                    onCheckInClick = { /* TODO: Daily Check-in 頁面尚未規劃 */ }
                )

                Spacer(Modifier.height(20.dp))

                TierRewardsSection(
                    tier = uiState.selectedTier,
                    rewards = uiState.rewards,
                    onMoreClick = { /* TODO: 完整權益清單頁面尚未規劃 */ }
                )

                Spacer(Modifier.height(20.dp))

                UpgradeMissionSection(
                    targetTier = uiState.selectedTier.next,
                    missions = uiState.missions
                )

                Spacer(Modifier.height(24.dp))
            }
        }
    }
}

private val previewUiState = MemberCenterUiState(
    memberId = "8829031",
    xCoinsExpireDate = "Nov 30",
    rewards = listOf(
        MemberReward(MemberRewardType.CASH_VOUCHER, "P10 x 2"),
        MemberReward(MemberRewardType.X_COINS, "+20"),
        MemberReward(MemberRewardType.VIP_DEALS, "-"),
        MemberReward(MemberRewardType.ZERO_FEES, "-"),
    ),
    missions = MemberMissionType.entries.map {
        MemberMission(it, MemberMissionStatus.NOT_STARTED, 0f, isLocked = true)
    }
)

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B, heightDp = 1200)
@Composable
private fun MemberCenterPreviewNeon() {
    AppTheme(colors = NeonColors, assets = NeonAssets) {
        MemberCenterContent(uiState = previewUiState)
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505, heightDp = 1200)
@Composable
private fun MemberCenterPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        MemberCenterContent(uiState = previewUiState)
    }
}
