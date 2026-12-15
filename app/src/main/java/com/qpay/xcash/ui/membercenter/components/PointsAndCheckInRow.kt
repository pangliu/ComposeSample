package com.qpay.xcash.ui.membercenter.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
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

// 並排兩張卡：My Points（X-Cash Store）與 Earn X-Coins（Daily Check-in）
@Composable
fun PointsAndCheckInRow(
    xCoins: Long,
    xCoinsExpiring: Long,
    xCoinsExpireDate: String,
    modifier: Modifier = Modifier,
    onStoreClick: () -> Unit = {},
    onCheckInClick: () -> Unit = {},
) {
    val colors = LocalAppColors.current.memberCenter
    val assets = LocalAppAssets.current.memberCenter

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Max),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        InfoCard(
            iconRes = assets.pointsIcon,
            label = stringResource(R.string.member_center_my_points),
            buttonText = stringResource(R.string.member_center_x_cash_store),
            onButtonClick = onStoreClick,
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = stringResource(R.string.member_center_x_coins_amount, NumberFormat.getInstance().format(xCoins)),
                color = colors.pointsValueText,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = stringResource(
                    R.string.member_center_x_coins_expire,
                    NumberFormat.getInstance().format(xCoinsExpiring),
                    xCoinsExpireDate
                ),
                color = colors.pointsExpireText,
                fontSize = 10.sp,
                modifier = Modifier.padding(top = 2.dp)
            )
        }

        InfoCard(
            iconRes = assets.checkInIcon,
            label = stringResource(R.string.member_center_earn_x_coins),
            buttonText = stringResource(R.string.member_center_go_to_check_in),
            onButtonClick = onCheckInClick,
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = stringResource(R.string.member_center_daily_check_in),
                color = colors.checkInTitleText,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun InfoCard(
    iconRes: Int,
    label: String,
    buttonText: String,
    onButtonClick: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val colors = LocalAppColors.current.memberCenter
    val shape = RoundedCornerShape(16.dp)

    Column(
        modifier = modifier
            .fillMaxHeight()
            .clip(shape)
            .background(colors.infoCardBackground)
            .border(1.dp, colors.infoCardBorder, shape)
            .padding(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(iconRes),
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
            Spacer(Modifier.width(6.dp))
            Text(text = label, color = colors.infoLabelText, fontSize = 12.sp)
        }
        Spacer(Modifier.height(10.dp))
        content()
        Spacer(Modifier.weight(1f))
        Spacer(Modifier.height(12.dp))
        MemberActionButton(text = buttonText, onClick = onButtonClick)
    }
}

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun PointsAndCheckInRowPreviewNeon() {
    AppTheme(colors = NeonColors, assets = NeonAssets) {
        PointsAndCheckInRow(0, 0, "Nov 30", Modifier.padding(16.dp))
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun PointsAndCheckInRowPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        PointsAndCheckInRow(0, 0, "Nov 30", Modifier.padding(16.dp))
    }
}
