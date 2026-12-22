package com.qpay.xcash.ui.store.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qpay.xcash.R
import com.qpay.xcash.ui.store.StoreTheme
import com.qpay.xcash.ui.theme.AppTheme
import com.qpay.xcash.ui.theme.BlackGoldAssets
import com.qpay.xcash.ui.theme.BlackGoldColors
import com.qpay.xcash.ui.theme.LocalAppAssets
import com.qpay.xcash.ui.theme.LocalAppColors
import com.qpay.xcash.ui.theme.NeonAssets
import com.qpay.xcash.ui.theme.NeonColors

// Themes 區塊：標題 + 橫向商品列 + 分頁圓點
@Composable
fun ThemeSection(
    themes: List<StoreTheme>,
    modifier: Modifier = Modifier,
    onMoreClick: () -> Unit = {},
    onRedeemClick: (StoreTheme) -> Unit = {},
    onPreviewClick: (StoreTheme) -> Unit = {},
) {
    val colors = LocalAppColors.current.store
    val listState = rememberLazyListState()
    // 捲到底時最後一張未必是第一個可見項目，需另外判斷
    val currentIndex by remember(themes.size) {
        derivedStateOf {
            if (!listState.canScrollForward && listState.canScrollBackward) themes.lastIndex
            else listState.firstVisibleItemIndex
        }
    }

    Column(modifier = modifier.fillMaxWidth()) {
        StoreSectionHeader(
            title = stringResource(R.string.store_section_themes),
            moreText = stringResource(R.string.store_more),
            onMoreClick = onMoreClick
        )
        Spacer(Modifier.height(12.dp))
        LazyRow(
            state = listState,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(themes, key = { it.id }) { theme ->
                ThemeCard(
                    theme = theme,
                    onRedeemClick = { onRedeemClick(theme) },
                    onPreviewClick = { onPreviewClick(theme) },
                    modifier = Modifier.width(140.dp)
                )
            }
        }
        Spacer(Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(themes.size) { index ->
                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .size(6.dp)
                        .clip(CircleShape)
                        .background(
                            if (index == currentIndex) colors.indicatorActive else colors.indicatorInactive
                        )
                )
            }
        }
    }
}

// Themes 分頁：兩欄排列、隨整頁向下捲動（外層已是 verticalScroll，故不使用 LazyVerticalGrid）
@Composable
fun ThemeGridSection(
    themes: List<StoreTheme>,
    modifier: Modifier = Modifier,
    onRedeemClick: (StoreTheme) -> Unit = {},
    onPreviewClick: (StoreTheme) -> Unit = {},
) {
    Column(modifier = modifier.fillMaxWidth()) {
        StoreSectionHeader(title = stringResource(R.string.store_section_themes))
        Spacer(Modifier.height(12.dp))
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            themes.chunked(GRID_COLUMNS).forEach { rowThemes ->
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    rowThemes.forEach { theme ->
                        ThemeCard(
                            theme = theme,
                            onRedeemClick = { onRedeemClick(theme) },
                            onPreviewClick = { onPreviewClick(theme) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    // 最後一列不足兩個時補空位，避免卡片被撐滿整列
                    repeat(GRID_COLUMNS - rowThemes.size) { Spacer(Modifier.weight(1f)) }
                }
            }
        }
    }
}

@Composable
private fun ThemeCard(
    theme: StoreTheme,
    onRedeemClick: () -> Unit,
    onPreviewClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalAppColors.current.store
    val assets = LocalAppAssets.current.store

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(colors.themeCardFill)
            .padding(8.dp)
    ) {
        Box {
            Image(
                painter = painterResource(assets.themeThumbnail),
                contentDescription = theme.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(THUMBNAIL_ASPECT_RATIO)
                    .clip(RoundedCornerShape(12.dp))
            )
            if (theme.daysLeft != null) {
                Text(
                    text = stringResource(R.string.store_days_left, theme.daysLeft),
                    color = colors.themeBadgeText,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(4.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(colors.themeBadgeBackground)
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }
        }

        Spacer(Modifier.height(8.dp))
        Text(
            text = theme.name,
            color = colors.themeNameText,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )
        Row {
            Text(
                text = if (theme.price == 0) stringResource(R.string.store_price_free) else theme.price.toString(),
                color = colors.themePriceText,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.alignByBaseline()
            )
            Spacer(Modifier.width(3.dp))
            Text(
                text = stringResource(R.string.store_price_unit),
                color = colors.themePriceText,
                fontSize = 9.sp,
                modifier = Modifier.alignByBaseline()
            )
        }
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            StorePrimaryButton(
                text = stringResource(R.string.store_redeem),
                onClick = onRedeemClick,
                modifier = Modifier.weight(1f)
            )
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(10.dp))
                    .background(colors.secondaryButtonBackground)
                    .noRippleClickable(onClick = onPreviewClick)
                    .padding(vertical = 6.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.store_preview),
                    color = colors.previewButtonText,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )
            }
        }
    }
}

private const val GRID_COLUMNS = 2
private const val THUMBNAIL_ASPECT_RATIO = 1.4f

private val previewThemes = listOf(
    StoreTheme(1, "Special Theme", 300, daysLeft = 3),
    StoreTheme(2, "Classic Theme", 150),
    StoreTheme(3, "Classic Theme", 100),
)

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun ThemeSectionPreviewNeon() {
    AppTheme(colors = NeonColors, assets = NeonAssets) {
        ThemeSection(previewThemes, Modifier.padding(16.dp))
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun ThemeSectionPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        ThemeSection(previewThemes, Modifier.padding(16.dp))
    }
}

@Preview(name = "Grid Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun ThemeGridSectionPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        ThemeGridSection(previewThemes, Modifier.padding(16.dp))
    }
}

@Preview(name = "Grid Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun ThemeGridSectionPreviewNeon() {
    AppTheme(colors = NeonColors, assets = NeonAssets) {
        ThemeGridSection(previewThemes, Modifier.padding(16.dp))
    }
}
