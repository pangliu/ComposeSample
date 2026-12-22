package com.qpay.xcash.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// ui/store/ StoreScreen 專屬顏色

data class StoreColors(
    // ── 點數卡 ──
    val balanceCardFill: Brush,          // 點數卡底色
    val balanceValueText: Color,         // 總點數 / Monthly / Regular 數值
    val balanceBoxBackground: Color,     // Monthly / Regular 小框底色
    val balanceTitleText: Color,         // 「Monthly」「Regular」
    val balanceSubText: Color,           // 到期說明
    val secondaryButtonBackground: Color, // Points History / Terms & Rules / Preview 底色
    val secondaryButtonText: Color,      // Points History / Terms & Rules 文字與圖示

    // ── 分類 Chip ──
    val chipBackground: Color,
    val chipText: Color,
    val chipSelectedFill: Brush,
    val chipSelectedText: Color,

    // ── 區塊標題 ──
    val sectionBar: Color,
    val sectionTitleText: Color,
    val sectionMoreText: Color,

    // ── 主題商品卡 ──
    val themeCardFill: Brush,
    val themeBadgeBackground: Color,
    val themeBadgeText: Color,
    val themeNameText: Color,
    val themePriceText: Color,
    val previewButtonText: Color,

    // ── 主要按鈕（Redeem / Claim / View / Free Spin）──
    val primaryButtonFill: Brush,
    val primaryButtonText: Color,
    val disabledButtonFill: Brush,
    val disabledButtonText: Color,
    val claimedButtonBackground: Color,  // 「Claimed」已領取按鈕
    val claimedButtonText: Color,
    val tierLabelText: Color,            // Rewards 分頁「Basic Exclusive」等級標籤

    // ── 分頁圓點 ──
    val indicatorActive: Color,
    val indicatorInactive: Color,

    // ── Member Rewards ──
    val rewardCardBackground: Color,
    val rewardCardBorder: Color,
    val rewardIconBackground: Color,
    val iconTint: Color,                 // 占位 icon 著色
    val rewardTitleText: Color,
    val rewardValueText: Color,

    // ── Partner Coupons / E-Tickets ──
    val partnerRowBackground: Color,
    val partnerRowBorder: Color,
    val partnerTitleText: Color,

    // ── Coupons 類別卡 / E-Tickets 票券列 ──
    val couponCardBorder: Color,
    val couponCaptionText: Color,        // 「X-Coins Redemption」
    val ticketIconBackground: Color,     // 票券列 icon 方塊底色

    // ── 限時活動 Banner ──
    val bannerFill: Brush,
    val bannerTagText: Color,
    val bannerTitleText: Color,
    val bannerHighlightText: Color,
    val bannerDescText: Color,
    val bannerImageBorder: Color,
)

// Neon 設計稿尚未提供，先以既有 Neon 色票套用相同版型
val NeonStoreColors = StoreColors(
    balanceCardFill = Brush.verticalGradient(colors = listOf(neonCardNavy, twilightNavy)),
    balanceValueText = neonCyan,
    balanceBoxBackground = deepMidnight,
    balanceTitleText = themeWhite,
    balanceSubText = silverGray,
    secondaryButtonBackground = neonButtonGray,
    secondaryButtonText = silverGray,
    chipBackground = twilightNavy,
    chipText = silverGray,
    chipSelectedFill = Brush.horizontalGradient(colors = listOf(neonMagenta, neonViolet)),
    chipSelectedText = themeWhite,
    sectionBar = neonCyan,
    sectionTitleText = themeWhite,
    sectionMoreText = neonCyan,
    themeCardFill = Brush.verticalGradient(colors = listOf(neonCardNavy, twilightNavy)),
    themeBadgeBackground = neonCyan,
    themeBadgeText = themeBlack,
    themeNameText = themeWhite,
    themePriceText = neonCyan,
    previewButtonText = neonCyan,
    primaryButtonFill = Brush.horizontalGradient(colors = listOf(neonMagenta, neonViolet)),
    primaryButtonText = themeWhite,
    disabledButtonFill = Brush.horizontalGradient(colors = listOf(neonButtonGray, neonButtonGray)),
    disabledButtonText = silverGray,
    claimedButtonBackground = silverGray,
    claimedButtonText = themeBlack,
    tierLabelText = silverGray,
    indicatorActive = neonCyan,
    indicatorInactive = silverGray.copy(alpha = 0.4f),
    rewardCardBackground = twilightNavy,
    rewardCardBorder = neonCyan.copy(alpha = 0.3f),
    rewardIconBackground = deepMidnight,
    iconTint = neonCyan,
    rewardTitleText = themeWhite,
    rewardValueText = silverGray,
    partnerRowBackground = twilightNavy,
    partnerRowBorder = neonCyan.copy(alpha = 0.6f),
    partnerTitleText = themeWhite,
    couponCardBorder = neonCyan.copy(alpha = 0.4f),
    couponCaptionText = silverGray,
    ticketIconBackground = deepMidnight,
    bannerFill = Brush.linearGradient(colors = listOf(twilightNavy, neonCardNavy)),
    bannerTagText = neonCyan,
    bannerTitleText = themeWhite,
    bannerHighlightText = neonCyan,
    bannerDescText = silverGray,
    bannerImageBorder = neonCyan.copy(alpha = 0.4f),
)

val BlackGoldStoreColors = StoreColors(
    balanceCardFill = Brush.verticalGradient(colors = listOf(charcoalLightBlack, charcoalBlack)),
    balanceValueText = sunGold,
    balanceBoxBackground = richBlack,
    balanceTitleText = themeWhite,
    balanceSubText = warmSand,
    secondaryButtonBackground = charcoalLightBlack,
    secondaryButtonText = coolGray,
    chipBackground = charcoalLightBlack,
    chipText = coolGray,
    chipSelectedFill = Brush.horizontalGradient(colors = listOf(amberGold, paleGold)),
    chipSelectedText = themeBlack,
    sectionBar = antiqueGold,
    sectionTitleText = themeWhite,
    sectionMoreText = warmSand,
    themeCardFill = Brush.verticalGradient(colors = listOf(charcoalLightBlack, charcoalBlack)),
    themeBadgeBackground = oldGold,
    themeBadgeText = themeBlack,
    themeNameText = themeWhite,
    themePriceText = sunGold,
    previewButtonText = antiqueGold,
    // 由左至右：oldGold → champagneGold → oldGold
    primaryButtonFill = Brush.horizontalGradient(colors = listOf(oldGold, champagneGold, oldGold)),
    primaryButtonText = themeBlack,
    disabledButtonFill = Brush.horizontalGradient(
        colors = listOf(oldGold.copy(alpha = 0.25f), champagneGold.copy(alpha = 0.25f), oldGold.copy(alpha = 0.25f))
    ),
    disabledButtonText = warmSand.copy(alpha = 0.4f),
    claimedButtonBackground = steelGray,
    claimedButtonText = charcoalBlack,
    tierLabelText = steelGray,
    indicatorActive = sunGold,
    indicatorInactive = silverMist.copy(alpha = 0.6f),
    rewardCardBackground = charcoalBlack,
    rewardCardBorder = charcoalLightBlack,
    rewardIconBackground = charcoalLightBlack,
    iconTint = antiqueGold,
    rewardTitleText = antiqueGold,
    rewardValueText = coolGray,
    partnerRowBackground = charcoalBlack,
    partnerRowBorder = antiqueGold.copy(alpha = 0.7f),
    partnerTitleText = themeWhite,
    couponCardBorder = antiqueGold.copy(alpha = 0.4f),
    couponCaptionText = steelGray,
    ticketIconBackground = charcoalLightBlack,
    bannerFill = Brush.linearGradient(colors = listOf(charcoalBlack, charcoalLightBlack)),
    bannerTagText = sunGold,
    bannerTitleText = themeWhite,
    bannerHighlightText = sunGold,
    bannerDescText = warmSand.copy(alpha = 0.7f),
    bannerImageBorder = charcoalGray,
)
