package com.qpay.xcash.ui.membercenter.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qpay.xcash.R
import com.qpay.xcash.ui.membercenter.MemberTier
import com.qpay.xcash.ui.theme.AppTheme
import com.qpay.xcash.ui.theme.BlackGoldAssets
import com.qpay.xcash.ui.theme.BlackGoldColors
import com.qpay.xcash.ui.theme.LocalAppAssets
import com.qpay.xcash.ui.theme.LocalAppColors
import com.qpay.xcash.ui.theme.NeonAssets
import com.qpay.xcash.ui.theme.NeonColors

// 會員卡：頭像 / 等級名稱 / XC ID / Locked 狀態 / 等級進度 / 票券統計
@Composable
fun MemberCard(
    tier: MemberTier,
    memberId: String,
    isLocked: Boolean,
    coupons: Int,
    vouchers: Int,
    eTickets: Int,
    modifier: Modifier = Modifier,
    onXpDetailsClick: () -> Unit = {},
) {
    val colors = LocalAppColors.current.memberCenter
    val assets = LocalAppAssets.current.memberCenter
    val shape = RoundedCornerShape(20.dp)
    val backgroundRes = when (tier) {
        MemberTier.BASIC -> assets.cardBackgroundBasic
        MemberTier.SILVER -> assets.cardBackgroundSilver
        MemberTier.GOLD -> assets.cardBackgroundGold
        MemberTier.PLATINUM -> assets.cardBackgroundPlatinum
        MemberTier.ELITE -> assets.cardBackgroundElite
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .then(
                // 背景圖自帶圓角與外框，只有沒有圖時才由 Compose 繪製
                if (backgroundRes == null) {
                    Modifier
                        .clip(shape)
                        .background(colors.cardBackground)
                        .border(1.dp, colors.cardBorder, shape)
                } else Modifier
            )
    ) {
        if (backgroundRes != null) {
            // 卡片最小高度依圖片比例；內容較高時（如字體放大）卡片跟著長高
            Spacer(
                Modifier
                    .fillMaxWidth()
                    .aspectRatio(assets.cardBackgroundAspectRatio)
            )
            Image(
                painter = painterResource(backgroundRes),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.matchParentSize()
            )
        } else {
            // 右上角浮水印
            Icon(
                painter = painterResource(assets.cardWatermark),
                contentDescription = null,
                tint = colors.cardWatermarkTint,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 20.dp, y = (-10).dp)
                    .size(140.dp)
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top
            ) {
                // 頭像 + 鎖頭徽章
                Box {
                    Image(
                        painter = painterResource(assets.memberAvatar),
                        contentDescription = stringResource(R.string.member_center_avatar_desc),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape)
                            .border(1.5.dp, colors.avatarBorder, CircleShape)
                    )
                    if (isLocked) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .size(20.dp)
                                .clip(CircleShape)
                                .background(colors.lockBadgeBackground)
                                .border(1.dp, colors.avatarBorder, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = null,
                                tint = colors.lockBadgeTint,
                                modifier = Modifier.size(12.dp)
                            )
                        }
                    }
                }

                Spacer(Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(
                            R.string.member_center_member_title,
                            stringResource(tier.labelRes())
                        ),
                        color = colors.memberNameText,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = stringResource(R.string.member_center_member_id, memberId),
                        color = colors.memberIdText,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }

                if (isLocked) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(colors.lockedPillBackground)
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = null,
                            tint = colors.lockedPillText,
                            modifier = Modifier.size(12.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = stringResource(R.string.member_center_locked),
                            color = colors.lockedPillText,
                            fontSize = 11.sp
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // 等級進度區塊
            val progressShape = RoundedCornerShape(14.dp)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, colors.progressBoxBorder, progressShape)
                    .padding(horizontal = 14.dp, vertical = 12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = stringResource(R.string.member_center_tier_not_reached),
                        color = colors.progressMainText,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = stringResource(R.string.member_center_tier_progress_empty),
                        color = colors.progressMainText,
                        fontSize = 13.sp
                    )
                }

                DashedProgressBar(
                    color = colors.progressTrack,
                    modifier = Modifier
                        .padding(vertical = 10.dp)
                        .fillMaxWidth()
                        .height(4.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.member_center_preview_only),
                        color = colors.progressSubText,
                        fontSize = 12.sp
                    )
                    ArrowLink(
                        text = stringResource(R.string.member_center_xp_details),
                        color = colors.progressLinkText,
                        onClick = onXpDetailsClick
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            MemberStatsRow(
                coupons = coupons,
                vouchers = vouchers,
                eTickets = eTickets
            )
        }
    }
}

// 虛線進度條（TODO: 接上 XP 進度 API 後，依進度比例畫實線）
@Composable
private fun DashedProgressBar(
    color: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier) {
        val stroke = size.height
        drawLine(
            color = color,
            start = Offset(0f, size.height / 2),
            end = Offset(size.width, size.height / 2),
            strokeWidth = stroke,
            cap = StrokeCap.Butt,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(stroke * 3, stroke * 2))
        )
    }
}

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun MemberCardPreviewNeon() {
    AppTheme(colors = NeonColors, assets = NeonAssets) {
        MemberCard(MemberTier.BASIC, "8829031", isLocked = true, coupons = 0, vouchers = 0, eTickets = 0, modifier = Modifier.padding(16.dp))
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun MemberCardPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        MemberCard(MemberTier.BASIC, "8829031", isLocked = true, coupons = 0, vouchers = 0, eTickets = 0, modifier = Modifier.padding(16.dp))
    }
}
