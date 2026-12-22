package com.qpay.xcash.ui.theme

import androidx.annotation.DrawableRes

// ui/rewards/ RewardsScreen 專屬圖示
//
// 正式 icon 尚未出圖，null = 使用 Material 占位 icon。
// 出圖後把圖放進 res/drawable，只改下方對應那一行即可。
// 會員卡背景圖 / 浮水印沿用 MemberCenterAssets。

data class RewardsAssets(
    @DrawableRes val avatarIcon: Int?,       // 頭像圓框內的人像
    @DrawableRes val avatarBadgeIcon: Int?,  // 頭像右下角獎盃徽章
)

val NeonRewardsAssets = RewardsAssets(
    avatarIcon = null,
    avatarBadgeIcon = null,
)

val BlackGoldRewardsAssets = RewardsAssets(
    avatarIcon = null,
    avatarBadgeIcon = null,
)
