package com.qpay.xcash.ui.store.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qpay.xcash.ui.theme.LocalAppColors

// 深色背景上的點擊：不顯示矩形 ripple
internal fun Modifier.noRippleClickable(enabled: Boolean = true, onClick: () -> Unit): Modifier = composed {
    clickable(
        enabled = enabled,
        indication = null,
        interactionSource = remember { MutableInteractionSource() },
        onClick = onClick
    )
}

// 有正式圖檔就顯示原色圖檔，否則顯示 Material 占位 icon（依主題著色）
@Composable
internal fun StoreIcon(
    @DrawableRes iconRes: Int?,
    placeholder: ImageVector,
    size: Dp,
    modifier: Modifier = Modifier,
    placeholderTint: Color = LocalAppColors.current.store.iconTint,
) {
    if (iconRes != null) {
        Icon(
            painter = painterResource(iconRes),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = modifier.size(size)
        )
    } else {
        Icon(
            imageVector = placeholder,
            contentDescription = null,
            tint = placeholderTint,
            modifier = modifier.size(size)
        )
    }
}

// 金色主要按鈕（Redeem / Claim / View）
@Composable
internal fun StorePrimaryButton(
    text: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    onClick: () -> Unit = {},
) {
    val colors = LocalAppColors.current.store
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(if (enabled) colors.primaryButtonFill else colors.disabledButtonFill)
            .noRippleClickable(enabled = enabled, onClick = onClick)
            .padding(horizontal = 8.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = if (enabled) colors.primaryButtonText else colors.disabledButtonText,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )
    }
}

// 區塊標題：左側金色直條 + 標題，右側可選 More >
@Composable
internal fun StoreSectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    moreText: String? = null,
    onMoreClick: () -> Unit = {},
) {
    val colors = LocalAppColors.current.store
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .width(4.dp)
                .height(18.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(colors.sectionBar)
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text = title,
            color = colors.sectionTitleText,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f)
        )
        if (moreText != null) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.noRippleClickable(onClick = onMoreClick)
            ) {
                Text(text = moreText, color = colors.sectionMoreText, fontSize = 12.sp)
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = null,
                    tint = colors.sectionMoreText,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}
