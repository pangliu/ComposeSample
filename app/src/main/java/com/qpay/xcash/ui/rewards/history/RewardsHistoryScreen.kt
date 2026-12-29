package com.qpay.xcash.ui.rewards.history

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import com.qpay.xcash.ui.components.HistoryEmptyState
import com.qpay.xcash.ui.components.HistoryRecordRow
import com.qpay.xcash.ui.components.HistoryRecordType
import com.qpay.xcash.ui.components.HistoryTab
import com.qpay.xcash.ui.components.HistoryTabRow
import com.qpay.xcash.ui.components.MonthSelector
import com.qpay.xcash.ui.components.SubPageTopBar
import com.qpay.xcash.ui.rewards.RewardsUiState
import com.qpay.xcash.ui.rewards.RewardsViewModel
import com.qpay.xcash.ui.rewards.components.RewardsMemberCard
import com.qpay.xcash.ui.theme.AppTheme
import com.qpay.xcash.ui.theme.BlackGoldAssets
import com.qpay.xcash.ui.theme.BlackGoldColors
import com.qpay.xcash.ui.theme.LocalAppAssets
import com.qpay.xcash.ui.theme.LocalAppColors
import com.qpay.xcash.ui.theme.NeonAssets
import com.qpay.xcash.ui.theme.NeonColors
import java.time.LocalDateTime
import java.time.YearMonth

@Composable
fun RewardsHistoryScreen(
    rewardsViewModel: RewardsViewModel,
    viewModel: RewardsHistoryViewModel = hiltViewModel(),
    onBack: () -> Unit = {},
) {
    val rewardsState by rewardsViewModel.uiState.collectAsState()
    val uiState by viewModel.uiState.collectAsState()

    RewardsHistoryContent(
        rewardsState = rewardsState,
        uiState = uiState,
        onBack = onBack,
        onTabSelected = viewModel::selectTab,
        onPreviousMonth = viewModel::previousMonth,
        onNextMonth = viewModel::nextMonth,
    )
}

// TODO: Go Earn Rewards / Explore Voucher Rewards 目標頁面尚未規劃，暫不處理點擊
@Composable
private fun RewardsHistoryContent(
    rewardsState: RewardsUiState = RewardsUiState(),
    uiState: RewardsHistoryUiState = RewardsHistoryUiState(),
    onBack: () -> Unit = {},
    onTabSelected: (HistoryTab) -> Unit = {},
    onPreviousMonth: () -> Unit = {},
    onNextMonth: () -> Unit = {},
) {
    val colors = LocalAppColors.current
    val records = uiState.visibleRecords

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
                title = stringResource(R.string.rewards_history_title),
                onBack = onBack,
                titleBrush = colors.gradient.goldShimmer
            )

            // 整頁一起捲動（會員卡較高，固定在上方的話小螢幕放不下列表）
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                item {
                    Column {
                        // 這頁本身就是歷史紀錄，卡片上的 View History 不需再導航
                        RewardsMemberCard(
                            tier = rewardsState.currentTier,
                            memberId = rewardsState.memberId,
                            coupons = rewardsState.couponCount,
                            vouchers = rewardsState.voucherCount,
                            eTickets = rewardsState.eTicketCount
                        )
                        Spacer(Modifier.height(16.dp))
                        HistoryTabRow(selected = uiState.selectedTab, onSelected = onTabSelected)
                        Spacer(Modifier.height(12.dp))
                        MonthSelector(
                            month = uiState.selectedMonth,
                            canGoNext = uiState.canGoNext,
                            onPrevious = onPreviousMonth,
                            onNext = onNextMonth
                        )
                        Spacer(Modifier.height(4.dp))
                    }
                }

                if (records.isEmpty()) {
                    item {
                        HistoryEmptyState(
                            iconRes = LocalAppAssets.current.rewards.historyEmptyIcon,
                            title = stringResource(R.string.rewards_history_empty_title),
                            message = stringResource(R.string.rewards_history_empty_message),
                            primaryButtonText = stringResource(R.string.rewards_history_go_earn),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                } else {
                    items(records, key = { it.id }) { record ->
                        HistoryRecordRow(title = record.name, dateTime = record.dateTime)
                    }
                }
            }
        }
    }
}

private val previewUiState = RewardsHistoryUiState(
    selectedMonth = YearMonth.of(2026, 11),
    records = listOf(
        RewardRecord(1, "Partner Discount Coupon", LocalDateTime.of(2026, 11, 28, 19, 30), HistoryRecordType.EARNED),
        RewardRecord(2, "Cash Voucher", LocalDateTime.of(2026, 11, 26, 9, 12), HistoryRecordType.EARNED),
        RewardRecord(3, "Delivery Coupon", LocalDateTime.of(2026, 11, 22, 14, 45), HistoryRecordType.EARNED),
    )
)

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun RewardsHistoryPreviewNeon() {
    AppTheme(colors = NeonColors, assets = NeonAssets) {
        RewardsHistoryContent(rewardsState = RewardsUiState(memberId = "8829031"), uiState = previewUiState)
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun RewardsHistoryPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        RewardsHistoryContent(rewardsState = RewardsUiState(memberId = "8829031"), uiState = previewUiState)
    }
}

@Preview(name = "Black Gold Empty", showBackground = true, backgroundColor = 0xFF050505, heightDp = 800)
@Composable
private fun RewardsHistoryEmptyPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        RewardsHistoryContent(
            rewardsState = RewardsUiState(memberId = "8829031"),
            uiState = RewardsHistoryUiState(selectedMonth = YearMonth.of(2026, 11))
        )
    }
}
