package com.qpay.xcash.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// ui/rewards/ RewardsScreen 專屬顏色

data class RewardsColors(
    // ── 會員卡 ──
    val cardBackground: Color,          // 沒有背景圖時的卡片底色
    val cardBorder: Color,              // 沒有背景圖時的卡片邊框
    val cardWatermarkTint: Color,       // 沒有背景圖時的右上角浮水印
    val avatarBackground: Color,        // 頭像圓底
    val avatarIconTint: Color,          // 頭像占位 icon
    val badgeBackground: Color,         // 獎盃徽章底色
    val badgeIconTint: Color,           // 獎盃徽章占位 icon
    val memberNameText: Color,          // 「Basic Member」
    val memberIdText: Color,            // 「XC ID-xxxx」
    val currentPillBackground: Color,   // 「Current」膠囊底色
    val currentPillText: Color,
    val statBackground: Color,          // 統計格底色
    val statBorder: Color,              // 統計格外框
    val statValueText: Color,
    val statLabelText: Color,
    val historyText: Color,             // 「View History >」

    // ── 分頁 Tab ──
    val tabSelectedText: Color,
    val tabUnselectedText: Color,
    val tabIndicator: Color,

    // ── 票券列 ──
    val ticketBackground: Color,
    val ticketBorder: Color,
    val ticketTitleText: Color,
    val ticketSubText: Color,
    val useButtonFill: Brush,
    val useButtonText: Color,
)

// Neon 設計稿尚未提供，先以既有 Neon 色票套用相同版型，之後依設計稿微調
val NeonRewardsColors = RewardsColors(
    cardBackground = neonCardNavy,
    cardBorder = neonAzure,
    cardWatermarkTint = neonCyan.copy(alpha = 0.12f),
    avatarBackground = deepMidnight,
    avatarIconTint = neonCyan,
    badgeBackground = neonCyan,
    badgeIconTint = deepMidnight,
    memberNameText = neonCyan,
    memberIdText = silverGray,
    currentPillBackground = neonCyan,
    currentPillText = deepMidnight,
    statBackground = deepMidnight,
    statBorder = neonCyan.copy(alpha = 0.4f),
    statValueText = neonCyan,
    statLabelText = themeWhite,
    historyText = silverGray,

    tabSelectedText = neonCyan,
    tabUnselectedText = silverGray,
    tabIndicator = neonCyan,

    ticketBackground = twilightNavy,
    ticketBorder = neonCyan.copy(alpha = 0.3f),
    ticketTitleText = themeWhite,
    ticketSubText = silverGray,
    useButtonFill = Brush.horizontalGradient(colors = listOf(neonMagenta, neonViolet)),
    useButtonText = themeWhite,
)

val BlackGoldRewardsColors = RewardsColors(
    cardBackground = charcoalBlack,
    cardBorder = antiqueGold.copy(alpha = 0.6f),
    cardWatermarkTint = antiqueGold.copy(alpha = 0.12f),
    avatarBackground = charcoalBlack,
    avatarIconTint = champagneGold,
    badgeBackground = antiqueGold,
    badgeIconTint = themeBlack,
    memberNameText = champagneGold,
    memberIdText = steelGray,
    currentPillBackground = silverMist,
    currentPillText = themeBlack,
    statBackground = charcoalBlack,
    statBorder = Color.Transparent,
    statValueText = champagneGold,
    statLabelText = themeWhite,
    historyText = silverMist,

    tabSelectedText = antiqueGold,
    tabUnselectedText = steelGray,
    tabIndicator = antiqueGold,

    ticketBackground = charcoalLightBlack.copy(alpha = 0.8f),
    ticketBorder = Color.Transparent,
    ticketTitleText = themeWhite,
    ticketSubText = steelGray,
    // 兩端深、中央亮的金屬質感
    useButtonFill = Brush.horizontalGradient(
        colors = listOf(oldGold.copy(alpha = 0.6f), champagneGold, oldGold.copy(alpha = 0.6f))
    ),
    useButtonText = themeBlack,
)
