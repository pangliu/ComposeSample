package com.qpay.xcash.ui.store.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.outlined.LocalTaxi
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qpay.xcash.R
import com.qpay.xcash.ui.store.StoreCouponCategory
import com.qpay.xcash.ui.store.StoreCouponIcon
import com.qpay.xcash.ui.theme.AppTheme
import com.qpay.xcash.ui.theme.BlackGoldAssets
import com.qpay.xcash.ui.theme.BlackGoldColors
import com.qpay.xcash.ui.theme.LocalAppAssets
import com.qpay.xcash.ui.theme.LocalAppColors
import com.qpay.xcash.ui.theme.NeonAssets
import com.qpay.xcash.ui.theme.NeonColors

private const val COUPON_GRID_COLUMNS = 2

// Coupons 分頁：兩欄類別卡、隨整頁向下捲動
@Composable
fun CouponGridSection(
    categories: List<StoreCouponCategory>,
    modifier: Modifier = Modifier,
    onSeeMoreClick: (StoreCouponCategory) -> Unit = {},
) {
    Column(modifier = modifier.fillMaxWidth()) {
        StoreSectionHeader(title = stringResource(R.string.store_section_coupons))
        Spacer(Modifier.height(12.dp))
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            categories.chunked(COUPON_GRID_COLUMNS).forEach { rowCategories ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    rowCategories.forEach { category ->
                        CouponCard(
                            category = category,
                            onSeeMoreClick = { onSeeMoreClick(category) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    repeat(COUPON_GRID_COLUMNS - rowCategories.size) { Spacer(Modifier.weight(1f)) }
                }
            }
        }
    }
}

@Composable
private fun CouponCard(
    category: StoreCouponCategory,
    onSeeMoreClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalAppColors.current.store
    val assets = LocalAppAssets.current.store
    val shape = RoundedCornerShape(14.dp)

    val (iconRes, placeholder) = when (category.icon) {
        StoreCouponIcon.STORE -> assets.couponStoreIcon to Icons.Outlined.Storefront
        StoreCouponIcon.TRANSPORT -> assets.couponTransportIcon to Icons.Outlined.LocalTaxi
    }

    Column(
        modifier = modifier
            .clip(shape)
            .background(colors.partnerRowBackground)
            .border(1.dp, colors.couponCardBorder, shape)
            .padding(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            StoreIcon(iconRes, placeholder, size = 22.dp)
            Spacer(Modifier.width(6.dp))
            Text(
                text = stringResource(R.string.store_coupon_caption),
                color = colors.couponCaptionText,
                fontSize = 9.sp,
                maxLines = 1,
                textAlign = TextAlign.End,
                modifier = Modifier.weight(1f)
            )
        }
        Spacer(Modifier.height(14.dp))
        Text(
            text = category.name,
            color = colors.partnerTitleText,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )
        Spacer(Modifier.height(12.dp))
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(colors.primaryButtonFill)
                .noRippleClickable(onClick = onSeeMoreClick)
                .padding(start = 12.dp, end = 6.dp, top = 5.dp, bottom = 5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.store_see_more),
                color = colors.primaryButtonText,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = colors.primaryButtonText,
                modifier = Modifier.size(14.dp)
            )
        }
    }
}

private val previewCategories = listOf(
    StoreCouponCategory(1, "Fast Food & Dining"),
    StoreCouponCategory(2, "Coffee & Beverages"),
    StoreCouponCategory(3, "Ride-Hailing", StoreCouponIcon.TRANSPORT),
)

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun CouponGridSectionPreviewNeon() {
    AppTheme(colors = NeonColors, assets = NeonAssets) {
        CouponGridSection(previewCategories, Modifier.padding(16.dp))
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun CouponGridSectionPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        CouponGridSection(previewCategories, Modifier.padding(16.dp))
    }
}
