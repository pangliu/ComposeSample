package com.qpay.xcash.ui.theme

import androidx.annotation.DrawableRes
import com.qpay.xcash.R

// ui/store/pointhistory/ PointHistoryScreen 專屬圖示

data class PointHistoryAssets(
    @DrawableRes val coinIcon: Int,   // 餘額卡與空狀態的金幣
)

val NeonPointHistoryAssets = PointHistoryAssets(
    coinIcon = R.mipmap.ic_balance_coin,
)

val BlackGoldPointHistoryAssets = PointHistoryAssets(
    coinIcon = R.drawable.ic_balance_coin_black_gold,
)
