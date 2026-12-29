package com.qpay.xcash.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// ui/store/pointhistory/ PointHistoryScreen 專屬顏色

data class PointHistoryColors(
    // ── 餘額卡 ──
    val balanceCardFill: Brush,
    val balanceValueText: Color,
    val balanceSubText: Color,           // 「1 X-Coins = 1₱」

    // ── 紀錄列 ──
    val coinBadgeBackground: Color,      // X 幣徽章底色
    val coinBadgeTint: Color,            // 使用 / 過期的 X 幣徽章
    val earnedText: Color,               // 獲得（+）
    val spentText: Color,                // 使用 / 過期（-）
)

// Neon 設計稿尚未提供，先以既有 Neon 色票套用相同版型，之後依設計稿微調
val NeonPointHistoryColors = PointHistoryColors(
    balanceCardFill = Brush.linearGradient(colors = listOf(twilightNavy, neonCardNavy)),
    balanceValueText = themeWhite,
    balanceSubText = silverGray,

    coinBadgeBackground = neonButtonGray,
    coinBadgeTint = silverGray,
    earnedText = neonCyan,
    spentText = themeWhite,
)

val BlackGoldPointHistoryColors = PointHistoryColors(
    balanceCardFill = Brush.linearGradient(colors = listOf(charcoalLightBlack, charcoalBlack)),
    balanceValueText = themeWhite,
    balanceSubText = steelGray,

    coinBadgeBackground = charcoalGray,
    coinBadgeTint = silverMist,
    earnedText = amberGold,
    spentText = themeWhite,
)
