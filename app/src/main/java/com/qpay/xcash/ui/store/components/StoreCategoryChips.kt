package com.qpay.xcash.ui.store.components

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qpay.xcash.R
import com.qpay.xcash.ui.store.StoreCategory
import com.qpay.xcash.ui.theme.AppTheme
import com.qpay.xcash.ui.theme.BlackGoldAssets
import com.qpay.xcash.ui.theme.BlackGoldColors
import com.qpay.xcash.ui.theme.LocalAppColors
import com.qpay.xcash.ui.theme.NeonAssets
import com.qpay.xcash.ui.theme.NeonColors

// All / Themes / Rewards / Coupons / E-Tickets 可橫向捲動的分類 Chip
@Composable
fun StoreCategoryChips(
    selected: StoreCategory,
    onSelected: (StoreCategory) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalAppColors.current.store
    val shape = RoundedCornerShape(14.dp)
    val scrollState = rememberScrollState()

    // 選到頭尾的 Chip 時捲到底 / 捲回開頭，讓選中項目完整顯示
    LaunchedEffect(selected) {
        when (selected) {
            StoreCategory.entries.first() -> scrollState.animateScrollTo(0)
            StoreCategory.entries.last() -> scrollState.animateScrollTo(scrollState.maxValue)
            else -> Unit
        }
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(scrollState),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        StoreCategory.entries.forEach { category ->
            val isSelected = category == selected
            val labelRes = when (category) {
                StoreCategory.ALL -> R.string.store_category_all
                StoreCategory.THEMES -> R.string.store_category_themes
                StoreCategory.REWARDS -> R.string.store_category_rewards
                StoreCategory.COUPONS -> R.string.store_category_coupons
                StoreCategory.E_TICKETS -> R.string.store_category_e_tickets
            }
            Box(
                modifier = Modifier
                    .clip(shape)
                    .then(
                        if (isSelected) Modifier.background(colors.chipSelectedFill)
                        else Modifier.background(colors.chipBackground)
                    )
                    .noRippleClickable { onSelected(category) }
                    .padding(horizontal = 16.dp, vertical = 9.dp)
            ) {
                Text(
                    text = stringResource(labelRes),
                    color = if (isSelected) colors.chipSelectedText else colors.chipText,
                    fontSize = 13.sp,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                )
            }
        }
    }
}

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun StoreCategoryChipsPreviewNeon() {
    AppTheme(colors = NeonColors, assets = NeonAssets) {
        StoreCategoryChips(StoreCategory.ALL, {}, Modifier.padding(16.dp))
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun StoreCategoryChipsPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        StoreCategoryChips(StoreCategory.ALL, {}, Modifier.padding(16.dp))
    }
}
