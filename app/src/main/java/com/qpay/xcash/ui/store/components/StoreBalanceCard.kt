package com.qpay.xcash.ui.store.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.HelpOutline
import androidx.compose.material.icons.automirrored.outlined.ReceiptLong
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qpay.xcash.R
import com.qpay.xcash.ui.theme.AppTheme
import com.qpay.xcash.ui.theme.BlackGoldAssets
import com.qpay.xcash.ui.theme.BlackGoldColors
import com.qpay.xcash.ui.theme.LocalAppAssets
import com.qpay.xcash.ui.theme.LocalAppColors
import com.qpay.xcash.ui.theme.NeonAssets
import com.qpay.xcash.ui.theme.NeonColors
import java.text.NumberFormat

// 點數總覽卡：總點數 / Monthly / Regular / Points History / Terms & Rules
@Composable
fun StoreBalanceCard(
    totalCoins: Long,
    monthlyCoins: Long,
    monthlyExpireDate: String,
    regularCoins: Long,
    modifier: Modifier = Modifier,
    onPointsHistoryClick: () -> Unit = {},
    onTermsClick: () -> Unit = {},
) {
    val colors = LocalAppColors.current.store
    val assets = LocalAppAssets.current.store
    val format = NumberFormat.getIntegerInstance()

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(colors.balanceCardFill)
            .padding(14.dp)
    ) {
        Row {
            Text(
                text = format.format(totalCoins),
                color = colors.balanceValueText,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.alignByBaseline()
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = stringResource(R.string.store_x_coins),
                color = colors.balanceValueText,
                fontSize = 11.sp,
                modifier = Modifier.alignByBaseline()
            )
        }

        Spacer(Modifier.height(10.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CoinBox(
                title = stringResource(R.string.store_monthly),
                subtitle = stringResource(R.string.store_expires, monthlyExpireDate),
                value = format.format(monthlyCoins),
                modifier = Modifier.weight(1f)
            )
            CoinBox(
                title = stringResource(R.string.store_regular),
                subtitle = stringResource(R.string.store_valid_one_year),
                value = format.format(regularCoins),
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            SecondaryButton(
                iconRes = assets.pointsHistoryIcon,
                placeholder = Icons.AutoMirrored.Outlined.ReceiptLong,
                text = stringResource(R.string.store_points_history),
                onClick = onPointsHistoryClick,
                modifier = Modifier.weight(1f)
            )
            SecondaryButton(
                iconRes = assets.termsIcon,
                placeholder = Icons.AutoMirrored.Outlined.HelpOutline,
                text = stringResource(R.string.store_terms_rules),
                onClick = onTermsClick,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun CoinBox(
    title: String,
    subtitle: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    val colors = LocalAppColors.current.store
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(colors.balanceBoxBackground)
            .padding(horizontal = 10.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, color = colors.balanceTitleText, fontSize = 12.sp)
            Text(
                text = subtitle,
                color = colors.balanceSubText,
                fontSize = 9.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        Spacer(Modifier.width(4.dp))
        Text(
            text = value,
            color = colors.balanceValueText,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun SecondaryButton(
    @DrawableRes iconRes: Int?,
    placeholder: ImageVector,
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalAppColors.current.store
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(colors.secondaryButtonBackground)
            .noRippleClickable(onClick = onClick)
            .padding(vertical = 9.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        StoreIcon(iconRes, placeholder, size = 16.dp, placeholderTint = colors.secondaryButtonText)
        Spacer(Modifier.width(6.dp))
        Text(text = text, color = colors.secondaryButtonText, fontSize = 12.sp, maxLines = 1)
    }
}

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun StoreBalanceCardPreviewNeon() {
    AppTheme(colors = NeonColors, assets = NeonAssets) {
        StoreBalanceCard(1280, 280, "Nov 30", 1000, Modifier.padding(16.dp))
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun StoreBalanceCardPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        StoreBalanceCard(1280, 280, "Nov 30", 1000, Modifier.padding(16.dp))
    }
}
