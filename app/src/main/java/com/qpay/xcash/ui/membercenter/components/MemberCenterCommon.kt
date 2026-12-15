package com.qpay.xcash.ui.membercenter.components

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qpay.xcash.R
import com.qpay.xcash.ui.membercenter.MemberTier
import com.qpay.xcash.ui.theme.LocalAppColors

@StringRes
internal fun MemberTier.labelRes(): Int = when (this) {
    MemberTier.BASIC -> R.string.member_center_tier_basic
    MemberTier.SILVER -> R.string.member_center_tier_silver
    MemberTier.GOLD -> R.string.member_center_tier_gold
    MemberTier.PLATINUM -> R.string.member_center_tier_platinum
    MemberTier.ELITE -> R.string.member_center_tier_elite
}

// 「文字 + >」連結，用於 More > / XP Details >
@Composable
internal fun ArrowLink(
    text: String,
    color: Color,
    fontSize: Int = 12,
    onClick: () -> Unit = {},
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.clickable(
            indication = null,
            interactionSource = remember { MutableInteractionSource() },
            onClick = onClick
        )
    ) {
        Text(text = text, color = color, fontSize = fontSize.sp, fontWeight = FontWeight.Medium)
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = color,
            modifier = Modifier.size((fontSize + 4).dp)
        )
    }
}

// 區塊標題：左側金色直條 + 標題（+ 副標），右側可放 More > / 完成度膠囊
@Composable
internal fun MemberSectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    trailing: @Composable () -> Unit = {},
) {
    val colors = LocalAppColors.current.memberCenter
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(if (subtitle == null) 18.dp else 34.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(colors.sectionBar)
            )
            Spacer(Modifier.width(8.dp))
            Column {
                Text(
                    text = title,
                    color = colors.sectionTitleText,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                if (subtitle != null) {
                    Text(
                        text = subtitle,
                        color = colors.sectionSubtitleText,
                        fontSize = 11.sp,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }
            }
        }
        trailing()
    }
}

// 卡片內行動按鈕（X-Cash Store > / Go to Check-in >）；Black Gold = 金色漸層
@Composable
internal fun MemberActionButton(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
) {
    val colors = LocalAppColors.current.memberCenter
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(colors.actionButtonFill)
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() },
                onClick = onClick
            )
            .padding(vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = text,
                color = colors.actionButtonText,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = colors.actionButtonText,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}
