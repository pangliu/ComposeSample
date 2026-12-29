package com.qpay.xcash.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qpay.xcash.R
import com.qpay.xcash.ui.theme.AppTheme
import com.qpay.xcash.ui.theme.BlackGoldColors
import com.qpay.xcash.ui.theme.LocalAppColors
import com.qpay.xcash.ui.theme.NeonColors

enum class HistoryRecordType { EARNED, USED, EXPIRED }

// 歷史紀錄分頁；type = null 表示不過濾（All）
enum class HistoryTab(val type: HistoryRecordType?) {
    ALL(null),
    EARNED(HistoryRecordType.EARNED),
    USED(HistoryRecordType.USED),
    EXPIRED(HistoryRecordType.EXPIRED);

    fun accepts(recordType: HistoryRecordType): Boolean = type == null || type == recordType
}

@Composable
fun HistoryTabRow(
    selected: HistoryTab,
    modifier: Modifier = Modifier,
    onSelected: (HistoryTab) -> Unit = {},
) {
    val colors = LocalAppColors.current.history

    Row(modifier = modifier.fillMaxWidth()) {
        HistoryTab.entries.forEach { tab ->
            val isSelected = tab == selected
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable(
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() }
                    ) { onSelected(tab) }
                    .padding(top = 6.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(
                        when (tab) {
                            HistoryTab.ALL -> R.string.history_tab_all
                            HistoryTab.EARNED -> R.string.history_tab_earned
                            HistoryTab.USED -> R.string.history_tab_used
                            HistoryTab.EXPIRED -> R.string.history_tab_expired
                        }
                    ),
                    color = if (isSelected) colors.tabSelectedText else colors.tabUnselectedText,
                    fontSize = 13.sp,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                )
                Box(
                    modifier = Modifier
                        .padding(top = 8.dp)
                        .width(44.dp)
                        .height(2.dp)
                        .clip(RoundedCornerShape(1.dp))
                        .background(if (isSelected) colors.tabIndicator else Color.Transparent)
                )
            }
        }
    }
}

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun HistoryTabRowPreviewNeon() {
    AppTheme(colors = NeonColors) {
        HistoryTabRow(HistoryTab.ALL)
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun HistoryTabRowPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors) {
        HistoryTabRow(HistoryTab.ALL)
    }
}
