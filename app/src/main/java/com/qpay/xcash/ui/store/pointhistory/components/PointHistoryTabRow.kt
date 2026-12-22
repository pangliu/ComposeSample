package com.qpay.xcash.ui.store.pointhistory.components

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
import com.qpay.xcash.ui.store.pointhistory.PointHistoryTab
import com.qpay.xcash.ui.theme.AppTheme
import com.qpay.xcash.ui.theme.BlackGoldAssets
import com.qpay.xcash.ui.theme.BlackGoldColors
import com.qpay.xcash.ui.theme.LocalAppColors
import com.qpay.xcash.ui.theme.NeonAssets
import com.qpay.xcash.ui.theme.NeonColors

@Composable
fun PointHistoryTabRow(
    selected: PointHistoryTab,
    modifier: Modifier = Modifier,
    onSelected: (PointHistoryTab) -> Unit = {},
) {
    val colors = LocalAppColors.current.pointHistory

    Row(modifier = modifier.fillMaxWidth()) {
        PointHistoryTab.entries.forEach { tab ->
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
                            PointHistoryTab.ALL -> R.string.point_history_tab_all
                            PointHistoryTab.EARNED -> R.string.point_history_tab_earned
                            PointHistoryTab.USED -> R.string.point_history_tab_used
                            PointHistoryTab.EXPIRED -> R.string.point_history_tab_expired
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
private fun PointHistoryTabRowPreviewNeon() {
    AppTheme(colors = NeonColors, assets = NeonAssets) {
        PointHistoryTabRow(PointHistoryTab.ALL)
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun PointHistoryTabRowPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        PointHistoryTabRow(PointHistoryTab.ALL)
    }
}
