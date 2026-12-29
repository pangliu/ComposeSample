package com.qpay.xcash.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// 歷史紀錄頁共用元件顏色（PointHistory / RewardsHistory）：ui/components/ 的
// HistoryTabRow、MonthSelector、HistoryRecordRow、HistoryEmptyState

data class HistoryColors(
    // ── 分頁 Tab ──
    val tabSelectedText: Color,
    val tabUnselectedText: Color,
    val tabIndicator: Color,
    // ── 月份切換列 ──
    val monthBarBackground: Color,
    val monthText: Color,
    val monthArrowDisabled: Color,  // 已是最後月份時的右箭頭
    // ── 紀錄列 ──
    val recordBackground: Color,
    val recordTitleText: Color,
    val recordDateText: Color,
    // ── 空狀態 ──
    val emptyHaloFill: Brush,  // 金幣後方光暈
    val emptyTitleText: Color,
    val emptyMessageText: Color,
    val primaryButtonFill: Brush,  // 「Go Earn …」
    val primaryButtonText: Color,
    val secondaryButtonBackground: Color,  // 「Explore Voucher Rewards」
    val secondaryButtonText: Color,
)

// Neon 設計稿尚未提供，先以既有 Neon 色票套用相同版型，之後依設計稿微調
val NeonHistoryColors = HistoryColors(
    tabSelectedText = neonCyan,
    tabUnselectedText = silverGray,
    tabIndicator = neonCyan,
    monthBarBackground = twilightNavy,
    monthText = themeWhite,
    monthArrowDisabled = silverGray.copy(alpha = 0.3f),
    recordBackground = twilightNavy,
    recordTitleText = themeWhite,
    recordDateText = silverGray,
    emptyHaloFill = Brush.radialGradient(colors = listOf(neonCyan.copy(alpha = 0.25f), Color.Transparent)),
    emptyTitleText = themeWhite,
    emptyMessageText = silverGray,
    primaryButtonFill = Brush.horizontalGradient(colors = listOf(neonMagenta, neonViolet)),
    primaryButtonText = themeWhite,
    secondaryButtonBackground = neonButtonGray,
    secondaryButtonText = themeWhite,
)

val BlackGoldHistoryColors = HistoryColors(
    tabSelectedText = antiqueGold,
    tabUnselectedText = steelGray,
    tabIndicator = antiqueGold,
    monthBarBackground = charcoalLightBlack.copy(alpha = 0.8f),
    monthText = themeWhite,
    monthArrowDisabled = steelGray.copy(alpha = 0.3f),
    recordBackground = charcoalLightBlack.copy(alpha = 0.8f),
    recordTitleText = themeWhite,
    recordDateText = steelGray,
    emptyHaloFill = Brush.radialGradient(colors = listOf(charcoalLightBlack, Color.Transparent)),
    emptyTitleText = themeWhite,
    emptyMessageText = steelGray,
    primaryButtonFill = Brush.horizontalGradient(colors = listOf(champagneGold, amberGold, oldGold)),
    primaryButtonText = themeBlack,
    secondaryButtonBackground = charcoalLightBlack,
    secondaryButtonText = warmSand,
)
