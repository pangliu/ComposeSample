package com.qpay.xcash.ui.theme

import androidx.annotation.DrawableRes
import com.qpay.xcash.R

// ui/store/ StoreScreen 專屬圖示 / 圖片
//
// 正式素材尚未出圖：
// - icon 欄位為 null 時，UI 顯示 Material 線框 icon 占位（依主題著色）
// - 圖片欄位先指向既有資源占位
// 出圖後把檔案放進 res/drawable，只改下方 NeonStoreAssets / BlackGoldStoreAssets 對應那一行即可，UI 不用改。

data class StoreAssets(
    @DrawableRes val pointsHistoryIcon: Int?,     // Points History 按鈕
    @DrawableRes val termsIcon: Int?,             // Terms & Rules 按鈕
    @DrawableRes val rewardCashVoucherIcon: Int?, // Member Rewards：Cash Voucher
    @DrawableRes val rewardXCoinsIcon: Int?,      // Member Rewards：X-Coins
    @DrawableRes val rewardVipDealsIcon: Int?,    // Member Rewards：VIP Deals
    @DrawableRes val rewardZeroFeesIcon: Int?,    // Member Rewards：Zero Fees
    @DrawableRes val partnerCouponIcon: Int?,     // Partner Coupons
    @DrawableRes val partnerTicketIcon: Int?,     // Partner E-Tickets
    @DrawableRes val couponStoreIcon: Int?,       // Coupons 分頁：店家類別
    @DrawableRes val couponTransportIcon: Int?,   // Coupons 分頁：叫車 / 外送類別
    @DrawableRes val eTicketIcon: Int?,           // E-Tickets 分頁：票券列
    @DrawableRes val themeThumbnail: Int,         // 主題商品縮圖（之後改由 API 提供）
    @DrawableRes val eventBannerImage: Int,       // 限時活動 Banner 圓形圖
)

val NeonStoreAssets = StoreAssets(
    pointsHistoryIcon = null,
    termsIcon = null,
    rewardCashVoucherIcon = null,
    rewardXCoinsIcon = null,
    rewardVipDealsIcon = null,
    rewardZeroFeesIcon = null,
    partnerCouponIcon = null,
    partnerTicketIcon = null,
    couponStoreIcon = null,
    couponTransportIcon = null,
    eTicketIcon = null,
    themeThumbnail = R.mipmap.bg_reward,          // TODO: 替換為主題縮圖
    eventBannerImage = R.mipmap.ic_balance_coin,          // TODO: 替換為 Neon 版轉盤活動圖
)

val BlackGoldStoreAssets = StoreAssets(
    pointsHistoryIcon = null,
    termsIcon = null,
    rewardCashVoucherIcon = null,
    rewardXCoinsIcon = null,
    rewardVipDealsIcon = null,
    rewardZeroFeesIcon = null,
    partnerCouponIcon = null,
    partnerTicketIcon = null,
    couponStoreIcon = null,
    couponTransportIcon = null,
    eTicketIcon = null,
    themeThumbnail = R.mipmap.bg_reward, // TODO: 替換為主題縮圖（寶箱圖）
    eventBannerImage = R.drawable.ic_balance_coin_black_gold, // TODO: 替換為轉盤活動圖
)
