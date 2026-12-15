package com.qpay.xcash.ui.membercenter.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qpay.xcash.R
import com.qpay.xcash.ui.membercenter.MemberReward
import com.qpay.xcash.ui.membercenter.MemberRewardType
import com.qpay.xcash.ui.membercenter.MemberTier
import com.qpay.xcash.ui.theme.AppTheme
import com.qpay.xcash.ui.theme.BlackGoldAssets
import com.qpay.xcash.ui.theme.BlackGoldColors
import com.qpay.xcash.ui.theme.LocalAppAssets
import com.qpay.xcash.ui.theme.LocalAppColors
import com.qpay.xcash.ui.theme.NeonAssets
import com.qpay.xcash.ui.theme.NeonColors

// 「Basic rewards」等級權益區塊：標題 + More > + 權益卡列
@Composable
fun TierRewardsSection(
    tier: MemberTier,
    rewards: List<MemberReward>,
    modifier: Modifier = Modifier,
    onMoreClick: () -> Unit = {},
) {
    val colors = LocalAppColors.current.memberCenter

    Column(modifier = modifier.fillMaxWidth()) {
        MemberSectionHeader(
            title = stringResource(R.string.member_center_rewards_title, stringResource(tier.labelRes())),
            trailing = {
                ArrowLink(
                    text = stringResource(R.string.member_center_more),
                    color = colors.sectionMoreText,
                    onClick = onMoreClick
                )
            }
        )
        Spacer(Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            rewards.forEach { reward ->
                RewardCard(reward = reward, modifier = Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun RewardCard(reward: MemberReward, modifier: Modifier = Modifier) {
    val colors = LocalAppColors.current.memberCenter
    val assets = LocalAppAssets.current.memberCenter
    val shape = RoundedCornerShape(14.dp)

    val (iconRes, labelRes) = when (reward.type) {
        MemberRewardType.CASH_VOUCHER -> assets.rewardCashVoucherIcon to R.string.member_center_reward_cash_voucher
        MemberRewardType.X_COINS -> assets.rewardXCoinsIcon to R.string.member_center_reward_x_coins
        MemberRewardType.VIP_DEALS -> assets.rewardVipDealsIcon to R.string.member_center_reward_vip_deals
        MemberRewardType.ZERO_FEES -> assets.rewardZeroFeesIcon to R.string.member_center_reward_zero_fees
    }

    Column(
        modifier = modifier
            .clip(shape)
            .background(colors.rewardCardBackground)
            .border(1.dp, colors.rewardCardBorder, shape)
            .padding(horizontal = 4.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(colors.rewardIconBackground)
                .border(1.dp, colors.rewardIconBorder, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(iconRes),
                contentDescription = null,
                modifier = Modifier.size(26.dp)
            )
        }
        Spacer(Modifier.height(8.dp))
        Text(
            text = stringResource(labelRes),
            color = colors.rewardTitleText,
            fontSize = 11.sp,
            textAlign = TextAlign.Center,
            maxLines = 2,
            minLines = 2
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = reward.value,
            color = colors.rewardValueText,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            maxLines = 1
        )
    }
}

private val previewRewards = listOf(
    MemberReward(MemberRewardType.CASH_VOUCHER, "P10 x 2"),
    MemberReward(MemberRewardType.X_COINS, "+20"),
    MemberReward(MemberRewardType.VIP_DEALS, "-"),
    MemberReward(MemberRewardType.ZERO_FEES, "-"),
)

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun TierRewardsSectionPreviewNeon() {
    AppTheme(colors = NeonColors, assets = NeonAssets) {
        TierRewardsSection(MemberTier.BASIC, previewRewards, Modifier.padding(16.dp))
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun TierRewardsSectionPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        TierRewardsSection(MemberTier.BASIC, previewRewards, Modifier.padding(16.dp))
    }
}
