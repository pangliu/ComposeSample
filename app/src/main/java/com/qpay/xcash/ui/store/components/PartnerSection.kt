package com.qpay.xcash.ui.store.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import com.qpay.xcash.ui.theme.AppTheme
import com.qpay.xcash.ui.theme.BlackGoldAssets
import com.qpay.xcash.ui.theme.BlackGoldColors
import com.qpay.xcash.ui.theme.LocalAppColors
import com.qpay.xcash.ui.theme.NeonAssets
import com.qpay.xcash.ui.theme.NeonColors

// Coupons / E-Tickets 區塊：標題 + 一列合作商入口
@Composable
fun PartnerSection(
    title: String,
    partnerName: String,
    buttonText: String,
    @DrawableRes iconRes: Int?,
    modifier: Modifier = Modifier,
    onButtonClick: () -> Unit = {},
) {
    val colors = LocalAppColors.current.store
    val shape = RoundedCornerShape(14.dp)

    Column(modifier = modifier.fillMaxWidth()) {
        StoreSectionHeader(title = title)
        Spacer(Modifier.height(12.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(shape)
                .background(colors.partnerRowBackground)
                .border(1.dp, colors.partnerRowBorder, shape)
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            StoreIcon(iconRes, Icons.Outlined.Storefront, size = 24.dp)
            Spacer(Modifier.width(16.dp))
            Text(
                text = partnerName,
                color = colors.partnerTitleText,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )
            StorePrimaryButton(
                text = buttonText,
                onClick = onButtonClick,
                modifier = Modifier.width(68.dp)
            )
        }
    }
}

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun PartnerSectionPreviewNeon() {
    AppTheme(colors = NeonColors, assets = NeonAssets) {
        PartnerSection("Coupons", "Partner Coupons", "View", null, Modifier.padding(16.dp))
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun PartnerSectionPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        PartnerSection("Coupons", "Partner Coupons", "View", null, Modifier.padding(16.dp))
    }
}
