package com.qpay.xcash.ui.store.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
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

private const val BANNER_PAGE_COUNT = 4 // TODO: 改由活動清單 API 決定頁數

// 限時活動 Banner：Spin & Win
@Composable
fun EventBanner(
    maxCoins: Int,
    modifier: Modifier = Modifier,
    onFreeSpinClick: () -> Unit = {},
    onTermsClick: () -> Unit = {},
) {
    val colors = LocalAppColors.current.store
    val assets = LocalAppAssets.current.store

    val highlight = stringResource(R.string.store_event_highlight, maxCoins)
    val titlePrefix = stringResource(R.string.store_event_title)
    val title = buildAnnotatedString {
        append("$titlePrefix ")
        withStyle(SpanStyle(color = colors.bannerHighlightText, fontSize = 17.sp)) { append(highlight) }
    }
    val termsPrefix = stringResource(R.string.store_event_terms_prefix)
    val termsLink = stringResource(R.string.store_event_terms_link)
    val termsSuffix = stringResource(R.string.store_event_terms_suffix)
    val terms = buildAnnotatedString {
        append("$termsPrefix ")
        withStyle(SpanStyle(fontWeight = FontWeight.Bold)) { append(termsLink) }
        append(" $termsSuffix")
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(colors.bannerFill)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = stringResource(R.string.store_event_tag),
                color = colors.bannerTagText,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = title,
                color = colors.bannerTitleText,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = stringResource(R.string.store_event_desc),
                color = colors.bannerDescText,
                fontSize = 8.sp,
                lineHeight = 10.sp
            )
            Text(
                text = terms,
                color = colors.bannerDescText,
                fontSize = 8.sp,
                lineHeight = 10.sp,
                modifier = Modifier.noRippleClickable(onClick = onTermsClick)
            )
            Spacer(Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(colors.primaryButtonFill)
                        .noRippleClickable(onClick = onFreeSpinClick)
                        .padding(horizontal = 14.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.store_free_spin),
                        color = colors.primaryButtonText,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = colors.primaryButtonText,
                        modifier = Modifier.size(14.dp)
                    )
                }
                Spacer(Modifier.width(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                    repeat(BANNER_PAGE_COUNT) { index ->
                        Box(
                            modifier = Modifier
                                .height(5.dp)
                                .width(if (index == 0) 14.dp else 5.dp)
                                .clip(CircleShape)
                                .background(
                                    if (index == 0) colors.indicatorActive
                                    else colors.indicatorInactive.copy(alpha = 0.25f)
                                )
                        )
                    }
                }
            }
        }

        Spacer(Modifier.width(8.dp))

        Image(
            painter = painterResource(assets.eventBannerImage),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(92.dp)
                .clip(CircleShape)
                .border(3.dp, colors.bannerImageBorder, CircleShape)
        )
    }
}

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun EventBannerPreviewNeon() {
    AppTheme(colors = NeonColors, assets = NeonAssets) {
        EventBanner(100, Modifier.padding(16.dp))
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun EventBannerPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        EventBanner(100, Modifier.padding(16.dp))
    }
}
