package com.qpay.xcash.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// ui/store/pointhistory/ PointHistoryScreen 專屬顏色

data class PointHistoryColors(
    // ── 餘額卡 ──
    val balanceCardFill: Brush,
    val balanceValueText: Color,
    val balanceSubText: Color,           // 「1 X-Coins = 1₱」

    // ── 分頁 Tab ──
    val tabSelectedText: Color,
    val tabUnselectedText: Color,
    val tabIndicator: Color,

    // ── 月份切換列 ──
    val monthBarBackground: Color,
    val monthText: Color,
    val monthArrowDisabled: Color,       // 已是最後月份時的右箭頭

    // ── 紀錄列 ──
    val recordBackground: Color,
    val recordTitleText: Color,
    val recordDateText: Color,
    val coinBadgeBackground: Color,      // X 幣徽章底色
    val coinBadgeTint: Color,            // 使用 / 過期的 X 幣徽章
    val earnedText: Color,               // 獲得（+）
    val spentText: Color,                // 使用 / 過期（-）

    // ── 空狀態 ──
    val emptyHaloFill: Brush,            // 金幣後方光暈
    val emptyTitleText: Color,
    val emptyMessageText: Color,
    val primaryButtonFill: Brush,        // 「Go Earn Points」
    val primaryButtonText: Color,
    val secondaryButtonBackground: Color, // 「Explore Voucher Rewards」
    val secondaryButtonText: Color,
)

// Neon 設計稿尚未提供，先以既有 Neon 色票套用相同版型，之後依設計稿微調
val NeonPointHistoryColors = PointHistoryColors(
    balanceCardFill = Brush.linearGradient(colors = listOf(twilightNavy, neonCardNavy)),
    balanceValueText = themeWhite,
    balanceSubText = silverGray,

    tabSelectedText = neonCyan,
    tabUnselectedText = silverGray,
    tabIndicator = neonCyan,

    monthBarBackground = twilightNavy,
    monthText = themeWhite,
    monthArrowDisabled = silverGray.copy(alpha = 0.3f),

    recordBackground = twilightNavy,
    recordTitleText = themeWhite,
    recordDateText = silverGray,
    coinBadgeBackground = neonButtonGray,
    coinBadgeTint = silverGray,
    earnedText = neonCyan,
    spentText = themeWhite,

    emptyHaloFill = Brush.radialGradient(colors = listOf(neonCyan.copy(alpha = 0.25f), Color.Transparent)),
    emptyTitleText = themeWhite,
    emptyMessageText = silverGray,
    primaryButtonFill = Brush.horizontalGradient(colors = listOf(neonMagenta, neonViolet)),
    primaryButtonText = themeWhite,
    secondaryButtonBackground = neonButtonGray,
    secondaryButtonText = themeWhite,
)

val BlackGoldPointHistoryColors = PointHistoryColors(
    balanceCardFill = Brush.linearGradient(colors = listOf(charcoalLightBlack, charcoalBlack)),
    balanceValueText = themeWhite,
    balanceSubText = steelGray,

    tabSelectedText = antiqueGold,
    tabUnselectedText = steelGray,
    tabIndicator = antiqueGold,

    monthBarBackground = charcoalLightBlack.copy(alpha = 0.8f),
    monthText = themeWhite,
    monthArrowDisabled = steelGray.copy(alpha = 0.3f),

    recordBackground = charcoalLightBlack.copy(alpha = 0.8f),
    recordTitleText = themeWhite,
    recordDateText = steelGray,
    coinBadgeBackground = charcoalGray,
    coinBadgeTint = silverMist,
    earnedText = amberGold,
    spentText = themeWhite,

    emptyHaloFill = Brush.radialGradient(colors = listOf(charcoalLightBlack, Color.Transparent)),
    emptyTitleText = themeWhite,
    emptyMessageText = steelGray,
    primaryButtonFill = Brush.horizontalGradient(colors = listOf(champagneGold, amberGold, oldGold)),
    primaryButtonText = themeBlack,
    secondaryButtonBackground = charcoalLightBlack,
    secondaryButtonText = warmSand,
)
