package com.qpay.xcash.ui.store.pointhistory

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
import com.qpay.xcash.ui.components.HistoryEmptyState
import com.qpay.xcash.ui.components.HistoryRecordType
import com.qpay.xcash.ui.components.HistoryTab
import com.qpay.xcash.ui.components.HistoryTabRow
import com.qpay.xcash.ui.components.MonthSelector
import com.qpay.xcash.ui.components.SubPageTopBar
import com.qpay.xcash.ui.store.pointhistory.components.PointBalanceCard
import com.qpay.xcash.ui.store.pointhistory.components.PointRecordRow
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
fun PointHistoryScreen(
    viewModel: PointHistoryViewModel = hiltViewModel(),
    onBack: () -> Unit = {},
) {
    val uiState by viewModel.uiState.collectAsState()

    PointHistoryContent(
        uiState = uiState,
        onBack = onBack,
        onTabSelected = viewModel::selectTab,
        onPreviousMonth = viewModel::previousMonth,
        onNextMonth = viewModel::nextMonth,
    )
}

// TODO: Go Earn Points / Explore Voucher Rewards 目標頁面尚未規劃，暫不處理點擊
@Composable
private fun PointHistoryContent(
    uiState: PointHistoryUiState = PointHistoryUiState(),
    onBack: () -> Unit = {},
    onTabSelected: (HistoryTab) -> Unit = {},
    onPreviousMonth: () -> Unit = {},
    onNextMonth: () -> Unit = {},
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
                title = stringResource(R.string.point_history_title),
                onBack = onBack,
                titleBrush = colors.gradient.goldShimmer
            )

            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                PointBalanceCard(balance = uiState.balance)
                Spacer(Modifier.height(14.dp))
                HistoryTabRow(selected = uiState.selectedTab, onSelected = onTabSelected)
                Spacer(Modifier.height(12.dp))
                MonthSelector(
                    month = uiState.selectedMonth,
                    canGoNext = uiState.canGoNext,
                    onPrevious = onPreviousMonth,
                    onNext = onNextMonth
                )
                Spacer(Modifier.height(10.dp))
            }

            val records = uiState.visibleRecords
            val contentModifier = Modifier
                .fillMaxWidth()
                .weight(1f)
            if (records.isEmpty()) {
                HistoryEmptyState(
                    iconRes = LocalAppAssets.current.pointHistory.coinIcon,
                    title = stringResource(R.string.point_history_empty_title),
                    message = stringResource(R.string.point_history_empty_message),
                    primaryButtonText = stringResource(R.string.point_history_go_earn),
                    modifier = contentModifier
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp)
                )
            } else {
                LazyColumn(
                    modifier = contentModifier,
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    items(records, key = { it.id }) { record ->
                        PointRecordRow(record = record)
                    }
                }
            }
        }
    }
}

private val previewUiState = PointHistoryUiState(
    balance = 1280,
    selectedMonth = YearMonth.of(2026, 11),
    records = listOf(
        PointRecord(1, "Points Discount", LocalDateTime.of(2026, 11, 28, 19, 30), -110, HistoryRecordType.USED),
        PointRecord(2, "Daily Check-in Bonus", LocalDateTime.of(2026, 11, 26, 9, 12), 10, HistoryRecordType.EARNED),
        PointRecord(3, "Points Expired", LocalDateTime.of(2026, 11, 15, 19, 30), -110, HistoryRecordType.EXPIRED),
    )
)

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun PointHistoryPreviewNeon() {
    AppTheme(colors = NeonColors, assets = NeonAssets) {
        PointHistoryContent(uiState = previewUiState)
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun PointHistoryPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        PointHistoryContent(uiState = previewUiState)
    }
}

@Preview(name = "Black Gold Empty", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun PointHistoryEmptyPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        PointHistoryContent(uiState = PointHistoryUiState(selectedMonth = YearMonth.of(2026, 11)))
    }
}
