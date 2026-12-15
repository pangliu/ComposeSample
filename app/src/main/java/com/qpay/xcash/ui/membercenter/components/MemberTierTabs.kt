package com.qpay.xcash.ui.membercenter.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qpay.xcash.ui.membercenter.MemberTier
import com.qpay.xcash.ui.theme.AppTheme
import com.qpay.xcash.ui.theme.BlackGoldAssets
import com.qpay.xcash.ui.theme.BlackGoldColors
import com.qpay.xcash.ui.theme.LocalAppColors
import com.qpay.xcash.ui.theme.NeonAssets
import com.qpay.xcash.ui.theme.NeonColors

// Basic / Silver / Gold / Platinum / Elite 等級切換 Tab
@Composable
fun MemberTierTabs(
    selectedTier: MemberTier,
    onTierSelected: (MemberTier) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalAppColors.current.memberCenter
    val containerShape = RoundedCornerShape(16.dp)
    val tabShape = RoundedCornerShape(12.dp)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(containerShape)
            .background(colors.tabContainerBackground)
            .border(1.dp, colors.tabContainerBorder, containerShape)
            .padding(4.dp)
    ) {
        MemberTier.entries.forEach { tier ->
            val selected = tier == selectedTier
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(tabShape)
                    .then(
                        if (selected) Modifier.border(1.dp, colors.tabSelectedBorder, tabShape) else Modifier
                    )
                    .clickable(
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() }
                    ) { onTierSelected(tier) }
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(tier.labelRes()),
                    color = if (selected) colors.tabSelectedText else colors.tabUnselectedText,
                    fontSize = 13.sp,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                    maxLines = 1
                )
            }
        }
    }
}

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun MemberTierTabsPreviewNeon() {
    AppTheme(colors = NeonColors, assets = NeonAssets) {
        MemberTierTabs(MemberTier.BASIC, {}, Modifier.padding(16.dp))
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun MemberTierTabsPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        MemberTierTabs(MemberTier.GOLD, {}, Modifier.padding(16.dp))
    }
}
