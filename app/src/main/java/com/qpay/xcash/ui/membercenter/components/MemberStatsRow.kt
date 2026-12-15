package com.qpay.xcash.ui.membercenter.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qpay.xcash.R
import com.qpay.xcash.ui.theme.AppTheme
import com.qpay.xcash.ui.theme.BlackGoldAssets
import com.qpay.xcash.ui.theme.BlackGoldColors
import com.qpay.xcash.ui.theme.LocalAppColors
import com.qpay.xcash.ui.theme.NeonAssets
import com.qpay.xcash.ui.theme.NeonColors

// Coupons / Vouchers / E-Tickets 三格統計
@Composable
fun MemberStatsRow(
    coupons: Int,
    vouchers: Int,
    eTickets: Int,
    modifier: Modifier = Modifier,
) {
    val colors = LocalAppColors.current.memberCenter
    val stats = listOf(
        coupons to stringResource(R.string.member_center_stat_coupons),
        vouchers to stringResource(R.string.member_center_stat_vouchers),
        eTickets to stringResource(R.string.member_center_stat_e_tickets),
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min),
        verticalAlignment = Alignment.CenterVertically
    ) {
        stats.forEachIndexed { index, (value, label) ->
            if (index > 0) {
                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .fillMaxHeight()
                        .padding(vertical = 4.dp)
                        .background(colors.statDivider)
                )
            }
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 6.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = value.toString(),
                    color = colors.statValueText,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(text = label, color = colors.statLabelText, fontSize = 12.sp)
            }
        }
    }
}

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun MemberStatsRowPreviewNeon() {
    AppTheme(colors = NeonColors, assets = NeonAssets) {
        MemberStatsRow(0, 0, 0, Modifier.padding(16.dp))
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun MemberStatsRowPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        MemberStatsRow(0, 0, 0, Modifier.padding(16.dp))
    }
}
