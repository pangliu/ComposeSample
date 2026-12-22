package com.qpay.xcash.ui.theme

import androidx.annotation.DrawableRes
import com.qpay.xcash.R
import com.qpay.xcash.ui.membercenter.MemberTier

// ui/membercenter/ MemberCenterScreen 專屬圖示
//
// 正式 icon 尚未出圖，目前全部指向既有資源作為占位。
// 之後交付新圖時：把圖放進 res/drawable，並只改下方 NeonMemberCenterAssets / BlackGoldMemberCenterAssets 對應那一行即可，
// UI 程式碼完全不需要改動。

data class MemberCenterAssets(
    @DrawableRes val memberAvatar: Int,          // 會員卡頭像
    // 會員卡背景圖（依等級 Tab 切換），圖片本身含圓角 / 外框 / 浮水印；null = 用 MemberCenterColors 的純色底 + cardWatermark
    @DrawableRes val cardBackgroundBasic: Int?,
    @DrawableRes val cardBackgroundSilver: Int?,
    @DrawableRes val cardBackgroundGold: Int?,
    @DrawableRes val cardBackgroundPlatinum: Int?,
    @DrawableRes val cardBackgroundElite: Int?,
    val cardBackgroundAspectRatio: Float,        // 背景圖寬高比（width / height）
    @DrawableRes val cardWatermark: Int,         // 會員卡右上角鑽石浮水印（僅在沒有背景圖時顯示）
    @DrawableRes val pointsIcon: Int,            // My Points 卡片金幣圖示
    @DrawableRes val checkInIcon: Int,           // Earn X-Coins 卡片日曆打勾圖示
    @DrawableRes val rewardCashVoucherIcon: Int, // 等級權益：Cash Voucher
    @DrawableRes val rewardXCoinsIcon: Int,      // 等級權益：X-Coins
    @DrawableRes val rewardVipDealsIcon: Int,    // 等級權益：VIP Deals
    @DrawableRes val rewardZeroFeesIcon: Int,    // 等級權益：Zero Fees
    @DrawableRes val missionLinkBankIcon: Int,   // 升級任務：Link Bank Account
    @DrawableRes val missionTransferIcon: Int,   // 升級任務：Make Your First Transfer
    @DrawableRes val missionCashInIcon: Int,     // 升級任務：Make Your First Cash In
    @DrawableRes val missionInviteIcon: Int,     // 升級任務：Invite 1 Friend
)

fun MemberCenterAssets.cardBackgroundFor(tier: MemberTier): Int? = when (tier) {
    MemberTier.BASIC -> cardBackgroundBasic
    MemberTier.SILVER -> cardBackgroundSilver
    MemberTier.GOLD -> cardBackgroundGold
    MemberTier.PLATINUM -> cardBackgroundPlatinum
    MemberTier.ELITE -> cardBackgroundElite
}

val NeonMemberCenterAssets = MemberCenterAssets(
    memberAvatar = R.drawable.ic_girl,                       // TODO: 替換為正式會員頭像（資源尚未加入 res/drawable）
    cardBackgroundBasic = null,                              // TODO: 替換為 bg_member_basic（Neon 圖尚未加入）
    cardBackgroundSilver = null,                             // TODO: 替換為 bg_member_silver
    cardBackgroundGold = null,                               // TODO: 替換為 bg_member_gold
    cardBackgroundPlatinum = null,                           // TODO: 替換為 bg_member_platinum
    cardBackgroundElite = null,                              // TODO: 替換為 bg_member_elite
    cardBackgroundAspectRatio = 1074f / 816f,
    cardWatermark = R.drawable.ic_crown_black_gold,          // TODO: 替換為 Neon 版鑽石浮水印（資源尚未加入 res/drawable）
    pointsIcon = R.mipmap.ic_balance_coin,                   // TODO: 替換為 Neon 版 My Points 圖示（資源尚未加入）
    checkInIcon = R.drawable.ic_notify_gift,                 // TODO: 替換為日曆打勾圖示（資源尚未加入）
    rewardCashVoucherIcon = R.drawable.ic_cash_in,           // TODO: 替換為 Cash Voucher 圖示（資源尚未加入）
    rewardXCoinsIcon = R.mipmap.ic_balance_coin,             // TODO: 替換為 X-Coins 圖示（資源尚未加入）
    rewardVipDealsIcon = R.drawable.ic_crown_black_gold,     // TODO: 替換為 VIP Deals 圖示（資源尚未加入）
    rewardZeroFeesIcon = R.drawable.ic_notify_security,      // TODO: 替換為 Zero Fees 圖示（資源尚未加入）
    missionLinkBankIcon = R.drawable.ic_xcash_logo,          // TODO: 替換為 Link Bank Account 圖示（資源尚未加入）
    missionTransferIcon = R.drawable.ic_balance_send,        // TODO: 替換為 Transfer 圖示（資源尚未加入）
    missionCashInIcon = R.drawable.ic_cash_in,               // TODO: 替換為 Cash In 圖示（資源尚未加入）
    missionInviteIcon = R.drawable.ic_friend_male,           // TODO: 替換為 Invite Friend 圖示（資源尚未加入）
)

val BlackGoldMemberCenterAssets = MemberCenterAssets(
    memberAvatar = R.drawable.ic_friend_female_black_gold,   // TODO: 替換為正式會員頭像（資源尚未加入 res/drawable）
    cardBackgroundBasic = R.drawable.bg_member_basic_black_gold,
    cardBackgroundSilver = R.drawable.bg_member_silver_black_gold,
    cardBackgroundGold = R.drawable.bg_member_gold_black_gold,
    cardBackgroundPlatinum = R.drawable.bg_member_platinum_black_gold,
    cardBackgroundElite = R.drawable.bg_member_elite_black_gold,
    cardBackgroundAspectRatio = 1074f / 816f,
    cardWatermark = R.drawable.ic_crown_black_gold,          // 背景圖已含浮水印，Black Gold 不會用到
    pointsIcon = R.drawable.ic_balance_coin_black_gold,      // TODO: 替換為 My Points 圖示（資源尚未加入）
    checkInIcon = R.drawable.ic_notify_gift_black_gold,      // TODO: 替換為日曆打勾圖示（資源尚未加入）
    rewardCashVoucherIcon = R.drawable.ic_cash_in_black_gold, // TODO: 替換為 Cash Voucher 圖示（資源尚未加入）
    rewardXCoinsIcon = R.drawable.ic_balance_coin_black_gold, // TODO: 替換為 X-Coins 圖示（資源尚未加入）
    rewardVipDealsIcon = R.drawable.ic_crown_black_gold,     // TODO: 替換為 VIP Deals 圖示（資源尚未加入）
    rewardZeroFeesIcon = R.drawable.ic_notify_security_black_gold, // TODO: 替換為 Zero Fees 圖示（資源尚未加入）
    missionLinkBankIcon = R.drawable.ic_xcash_logo_black_gold, // TODO: 替換為 Link Bank Account 圖示（資源尚未加入）
    missionTransferIcon = R.drawable.ic_balance_send_black_gold, // TODO: 替換為 Transfer 圖示（資源尚未加入）
    missionCashInIcon = R.drawable.ic_cash_in_black_gold,    // TODO: 替換為 Cash In 圖示（資源尚未加入）
    missionInviteIcon = R.drawable.ic_friend_male_black_gold, // TODO: 替換為 Invite Friend 圖示（資源尚未加入）
)
