package com.qpay.xcash.ui.rewards.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qpay.xcash.R
import com.qpay.xcash.ui.membercenter.MemberTier
import com.qpay.xcash.ui.membercenter.components.labelRes
import com.qpay.xcash.ui.theme.AppTheme
import com.qpay.xcash.ui.theme.BlackGoldAssets
import com.qpay.xcash.ui.theme.BlackGoldColors
import com.qpay.xcash.ui.theme.LocalAppAssets
import com.qpay.xcash.ui.theme.LocalAppColors
import com.qpay.xcash.ui.theme.NeonAssets
import com.qpay.xcash.ui.theme.NeonColors
import com.qpay.xcash.ui.theme.cardBackgroundFor

// 目前等級會員卡：頭像、會員編號、Current 膠囊、票券數量、View History
@Composable
fun RewardsMemberCard(
    tier: MemberTier,
    memberId: String,
    coupons: Int,
    vouchers: Int,
    eTickets: Int,
    modifier: Modifier = Modifier,
    onViewHistoryClick: () -> Unit = {},
) {
    val colors = LocalAppColors.current.rewards
    val assets = LocalAppAssets.current.rewards
    // 背景圖與浮水印沿用 Member Center 的會員卡素材
    val memberAssets = LocalAppAssets.current.memberCenter
    val backgroundRes = memberAssets.cardBackgroundFor(tier)
    val shape = RoundedCornerShape(18.dp)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .then(
                if (backgroundRes == null) {
                    Modifier
                        .background(colors.cardBackground)
                        .border(1.dp, colors.cardBorder, shape)
                } else Modifier
            )
    ) {
        if (backgroundRes != null) {
            // 這張卡比原圖扁，用 Crop 靠右上裁切，避免鑽石浮水印變形
            Image(
                painter = painterResource(backgroundRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                alignment = Alignment.TopEnd,
                modifier = Modifier.matchParentSize()
            )
        } else {
            Icon(
                painter = painterResource(memberAssets.cardWatermark),
                contentDescription = null,
                tint = colors.cardWatermarkTint,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 16.dp, y = (-10).dp)
                    .size(120.dp)
            )
        }

        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // 頭像 + 獎盃徽章
                Box {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(CircleShape)
                            .background(colors.avatarBackground),
                        contentAlignment = Alignment.Center
                    ) {
                        RewardsIcon(assets.avatarIcon, Icons.Outlined.Person, 26.dp, colors.avatarIconTint)
                    }
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .size(20.dp)
                            .clip(CircleShape)
                            .background(colors.badgeBackground),
                        contentAlignment = Alignment.Center
                    ) {
                        RewardsIcon(assets.avatarBadgeIcon, Icons.Default.EmojiEvents, 12.dp, colors.badgeIconTint)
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

                Text(
                    text = stringResource(R.string.rewards_current),
                    color = colors.currentPillText,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(colors.currentPillBackground)
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                )
            }

            Spacer(Modifier.height(20.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatBox(coupons, stringResource(R.string.member_center_stat_coupons), Modifier.weight(1f))
                StatBox(vouchers, stringResource(R.string.member_center_stat_vouchers), Modifier.weight(1f))
                StatBox(eTickets, stringResource(R.string.member_center_stat_e_tickets), Modifier.weight(1f))
            }

            Spacer(Modifier.height(12.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .align(Alignment.End)
                    .clickable(
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() },
                        onClick = onViewHistoryClick
                    )
            ) {
                Text(
                    text = stringResource(R.string.rewards_view_history),
                    color = colors.historyText,
                    fontSize = 12.sp
                )
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = null,
                    tint = colors.historyText,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
private fun StatBox(value: Int, label: String, modifier: Modifier = Modifier) {
    val colors = LocalAppColors.current.rewards
    val shape = RoundedCornerShape(10.dp)
    Column(
        modifier = modifier
            .clip(shape)
            .background(colors.statBackground)
            .border(1.dp, colors.statBorder, shape)
            .padding(vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value.toString(),
            color = colors.statValueText,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
        Text(text = label, color = colors.statLabelText, fontSize = 12.sp)
    }
}

// 有正式圖檔就顯示原色圖檔，否則顯示 Material 占位 icon
@Composable
private fun RewardsIcon(
    @DrawableRes iconRes: Int?,
    placeholder: ImageVector,
    size: Dp,
    placeholderTint: Color,
) {
    if (iconRes != null) {
        Icon(
            painter = painterResource(iconRes),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = Modifier.size(size)
        )
    } else {
        Icon(
            imageVector = placeholder,
            contentDescription = null,
            tint = placeholderTint,
            modifier = Modifier.size(size)
        )
    }
}

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun RewardsMemberCardPreviewNeon() {
    AppTheme(colors = NeonColors, assets = NeonAssets) {
        RewardsMemberCard(MemberTier.BASIC, "8829031", 2, 1, 0, Modifier.padding(16.dp))
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun RewardsMemberCardPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        RewardsMemberCard(MemberTier.BASIC, "8829031", 2, 1, 0, Modifier.padding(16.dp))
    }
}
