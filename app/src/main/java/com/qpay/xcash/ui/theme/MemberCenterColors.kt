package com.qpay.xcash.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// ui/membercenter/ MemberCenterScreen 專屬顏色

data class MemberCenterColors(
    // ── 等級 Tab ──
    val tabContainerBackground: Color,  // Tab 外層容器底色
    val tabContainerBorder: Color,      // Tab 外層容器邊框
    val tabSelectedBorder: Color,       // 選中 Tab 邊框
    val tabSelectedText: Color,         // 選中 Tab 文字
    val tabUnselectedText: Color,       // 未選中 Tab 文字

    // ── 會員卡 ──
    val cardBackground: Color,          // 會員卡底色
    val cardBorder: Color,              // 會員卡邊框
    val cardWatermarkTint: Color,       // 右上角浮水印著色（alpha 已含）
    val avatarBorder: Color,            // 頭像圓框
    val lockBadgeBackground: Color,     // 頭像鎖頭徽章底色
    val lockBadgeTint: Color,           // 頭像鎖頭徽章圖示
    val memberNameText: Color,          // 「Basic Member」
    val memberIdText: Color,            // 「XC ID-xxxx」
    val lockedPillBackground: Color,    // 右上「Locked」膠囊底色
    val lockedPillText: Color,          // 右上「Locked」膠囊文字 / 圖示
    val progressBoxBorder: Color,       // 內層進度框邊框
    val progressMainText: Color,        // 「Tier not reached」
    val progressSubText: Color,         // 「Preview only」
    val progressTrack: Color,           // 進度條（虛線）顏色
    val progressLinkText: Color,        // 「XP Details >」

    // ── 統計 ──
    val statValueText: Color,           // 數量
    val statLabelText: Color,           // Coupons / Vouchers / E-Tickets
    val statDivider: Color,             // 統計格之間分隔線

    // ── My Points / Earn X-Coins 卡片 ──
    val infoCardBackground: Color,      // 卡片底色
    val infoCardBorder: Color,          // 卡片邊框
    val infoLabelText: Color,           // 「My Points」「Earn X-Coins」
    val pointsValueText: Color,         // 「0 X-Coins」
    val pointsExpireText: Color,        // 「… expire on Nov 30」
    val checkInTitleText: Color,        // 「Daily Check-in」
    val actionButtonFill: Brush,        // 卡片內行動按鈕填滿；Black Gold = 金色橫向漸層
    val actionButtonText: Color,        // 卡片內行動按鈕文字

    // ── 區塊標題 ──
    val sectionBar: Color,              // 標題左側直條
    val sectionTitleText: Color,        // 區塊標題
    val sectionSubtitleText: Color,     // 區塊副標
    val sectionMoreText: Color,         // 「More >」

    // ── 等級權益卡 ──
    val rewardCardBackground: Color,    // 權益卡底色
    val rewardCardBorder: Color,        // 權益卡邊框
    val rewardIconBackground: Color,    // 權益圖示圓底色
    val rewardIconBorder: Color,        // 權益圖示圓邊框
    val rewardTitleText: Color,         // 權益名稱
    val rewardValueText: Color,         // 權益數值

    // ── 升級任務 ──
    val missionCardBackground: Color,   // 任務列底色
    val missionCardBorder: Color,       // 任務列邊框
    val missionIconBackground: Color,   // 任務圖示底色
    val missionTitleText: Color,        // 任務名稱
    val missionStatusText: Color,       // 「Not started」
    val missionProgressTrack: Color,    // 任務進度條底軌
    val missionProgressFill: Color,     // 任務進度條已完成部分
    val missionLockedBackground: Color, // 右側「Locked」按鈕底色
    val missionLockedText: Color,       // 右側「Locked」按鈕文字 / 圖示
    val completedPillBackground: Color, // 「0/4 Completed」膠囊底色
    val completedPillBorder: Color,     // 「0/4 Completed」膠囊邊框
    val completedPillText: Color,       // 「0/4 Completed」膠囊文字 / 圖示
)

// Neon 設計稿尚未提供，先以既有 Neon 色票套用相同版型，之後依設計稿微調
val NeonMemberCenterColors = MemberCenterColors(
    tabContainerBackground = twilightNavy,
    tabContainerBorder = neonCyan.copy(alpha = 0.3f),
    tabSelectedBorder = neonCyan,
    tabSelectedText = neonCyan,
    tabUnselectedText = silverGray,

    cardBackground = neonCardNavy,
    cardBorder = neonAzure,
    cardWatermarkTint = neonCyan.copy(alpha = 0.12f),
    avatarBorder = neonCyan,
    lockBadgeBackground = deepMidnight,
    lockBadgeTint = neonCyan,
    memberNameText = neonCyan,
    memberIdText = silverGray,
    lockedPillBackground = deepMidnight,
    lockedPillText = silverGray,
    progressBoxBorder = themeWhite.copy(alpha = 0.6f),
    progressMainText = themeWhite,
    progressSubText = silverGray,
    progressTrack = neonCyan.copy(alpha = 0.5f),
    progressLinkText = neonCyan,

    statValueText = themeWhite,
    statLabelText = silverGray,
    statDivider = neonCyan.copy(alpha = 0.2f),

    infoCardBackground = twilightNavy,
    infoCardBorder = neonCyan.copy(alpha = 0.5f),
    infoLabelText = silverGray,
    pointsValueText = neonCyan,
    pointsExpireText = neonCyan,
    checkInTitleText = themeWhite,
    actionButtonFill = Brush.horizontalGradient(colors = listOf(neonMagenta, neonViolet)),
    actionButtonText = themeWhite,

    sectionBar = neonCyan,
    sectionTitleText = themeWhite,
    sectionSubtitleText = silverGray,
    sectionMoreText = neonCyan,

    rewardCardBackground = twilightNavy,
    rewardCardBorder = neonCyan.copy(alpha = 0.4f),
    rewardIconBackground = deepMidnight,
    rewardIconBorder = neonCyan.copy(alpha = 0.6f),
    rewardTitleText = silverGray,
    rewardValueText = neonCyan,

    missionCardBackground = twilightNavy,
    missionCardBorder = neonCyan.copy(alpha = 0.3f),
    missionIconBackground = deepMidnight,
    missionTitleText = themeWhite,
    missionStatusText = silverGray,
    missionProgressTrack = neonIconGray,
    missionProgressFill = neonCyan,
    missionLockedBackground = neonButtonGray,
    missionLockedText = silverGray,
    completedPillBackground = deepMidnight,
    completedPillBorder = neonCyan.copy(alpha = 0.6f),
    completedPillText = neonCyan,
)

val BlackGoldMemberCenterColors = MemberCenterColors(
    tabContainerBackground = charcoalBlack,
    tabContainerBorder = antiqueGold.copy(alpha = 0.3f),
    tabSelectedBorder = antiqueGold,
    tabSelectedText = antiqueGold,
    tabUnselectedText = warmSand,

    cardBackground = charcoalBlack,
    cardBorder = antiqueGold.copy(alpha = 0.6f),
    cardWatermarkTint = antiqueGold.copy(alpha = 0.12f),
    avatarBorder = antiqueGold,
    lockBadgeBackground = nearBlack,
    lockBadgeTint = antiqueGold,
    memberNameText = antiqueGold,
    memberIdText = warmSand,
    lockedPillBackground = midnightIndigo,
    lockedPillText = warmSand,
    progressBoxBorder = themeWhite.copy(alpha = 0.7f),
    progressMainText = themeWhite,
    progressSubText = warmSand,
    progressTrack = antiqueGold.copy(alpha = 0.5f),
    progressLinkText = antiqueGold,

    statValueText = themeWhite,
    statLabelText = warmSand,
    statDivider = antiqueGold.copy(alpha = 0.25f),

    infoCardBackground = charcoalBlack,
    infoCardBorder = antiqueGold.copy(alpha = 0.5f),
    infoLabelText = warmSand,
    pointsValueText = antiqueGold,
    pointsExpireText = antiqueGold,
    checkInTitleText = themeWhite,
    // 由左至右：oldGold → amberGold → champagneGold → amberGold → oldGold（與 gradient.goldShimmer 一致）
    actionButtonFill = Brush.horizontalGradient(
        colors = listOf(oldGold, amberGold, champagneGold, amberGold, oldGold)
    ),
    actionButtonText = themeBlack,

    sectionBar = antiqueGold,
    sectionTitleText = antiqueGold,
    sectionSubtitleText = warmSand,
    sectionMoreText = antiqueGold,

    rewardCardBackground = charcoalBlack,
    rewardCardBorder = antiqueGold.copy(alpha = 0.4f),
    rewardIconBackground = nearBlack,
    rewardIconBorder = antiqueGold.copy(alpha = 0.6f),
    rewardTitleText = warmSand,
    rewardValueText = antiqueGold,

    missionCardBackground = charcoalBlack,
    missionCardBorder = antiqueGold.copy(alpha = 0.3f),
    missionIconBackground = nearBlack,
    missionTitleText = themeWhite,
    missionStatusText = warmSand,
    missionProgressTrack = charcoalGray,
    missionProgressFill = antiqueGold,
    missionLockedBackground = midnightIndigo,
    missionLockedText = warmSand,
    completedPillBackground = nearBlack,
    completedPillBorder = antiqueGold.copy(alpha = 0.6f),
    completedPillText = antiqueGold,
)
