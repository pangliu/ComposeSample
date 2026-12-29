package com.qpay.xcash.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qpay.xcash.R
import com.qpay.xcash.ui.theme.AppTheme
import com.qpay.xcash.ui.theme.BlackGoldColors
import com.qpay.xcash.ui.theme.LocalAppColors
import com.qpay.xcash.ui.theme.NeonColors

// 該月份 / 分頁沒有任何紀錄（Point History / Rewards History 共用）
@Composable
fun HistoryEmptyState(
    @DrawableRes iconRes: Int,
    title: String,
    message: String,
    primaryButtonText: String,
    modifier: Modifier = Modifier,
    onPrimaryClick: () -> Unit = {},
    onExploreClick: () -> Unit = {},
) {
    val colors = LocalAppColors.current.history

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(20.dp))
        Box(
            modifier = Modifier
                .size(112.dp)
                .clip(CircleShape)
                .background(colors.emptyHaloFill),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(iconRes),
                contentDescription = null,
                modifier = Modifier.size(32.dp)
            )
        }
        Spacer(Modifier.height(20.dp))
        Text(
            text = title,
            color = colors.emptyTitleText,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Text(
            text = message,
            color = colors.emptyMessageText,
            fontSize = 12.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 6.dp)
        )
        Spacer(Modifier.height(48.dp))
        EmptyButton(
            text = primaryButtonText,
            fill = colors.primaryButtonFill,
            textColor = colors.primaryButtonText,
            onClick = onPrimaryClick
        )
        Spacer(Modifier.height(10.dp))
        EmptyButton(
            text = stringResource(R.string.history_explore),
            fill = Brush.linearGradient(
                listOf(colors.secondaryButtonBackground, colors.secondaryButtonBackground)
            ),
            textColor = colors.secondaryButtonText,
            onClick = onExploreClick
        )
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun EmptyButton(
    text: String,
    fill: Brush,
    textColor: Color,
    onClick: () -> Unit,
) {
    Text(
        text = text,
        color = textColor,
        fontSize = 13.sp,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .clip(RoundedCornerShape(50))
            .background(fill)
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() },
                onClick = onClick
            )
            .padding(vertical = 11.dp)
    )
}

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun HistoryEmptyStatePreviewNeon() {
    AppTheme(colors = NeonColors) {
        HistoryEmptyState(
            iconRes = R.mipmap.ic_balance_coin,
            title = "No Rewards This Month",
            message = "Your rewards history will appear here.",
            primaryButtonText = "Go Earn Rewards",
            modifier = Modifier.fillMaxWidth().padding(16.dp)
        )
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun HistoryEmptyStatePreviewBlackGold() {
    AppTheme(colors = BlackGoldColors) {
        HistoryEmptyState(
            iconRes = R.mipmap.ic_balance_coin,
            title = "No Rewards This Month",
            message = "Your rewards history will appear here.",
            primaryButtonText = "Go Earn Rewards",
            modifier = Modifier.fillMaxWidth().padding(16.dp)
        )
    }
}
