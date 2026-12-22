package com.qpay.xcash.ui.store.components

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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CardGiftcard
import androidx.compose.material.icons.outlined.ConfirmationNumber
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Paid
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qpay.xcash.R
import com.qpay.xcash.ui.membercenter.MemberTier
import com.qpay.xcash.ui.membercenter.components.labelRes
import com.qpay.xcash.ui.store.StoreReward
import com.qpay.xcash.ui.store.StoreRewardStatus
import com.qpay.xcash.ui.store.StoreRewardType
import com.qpay.xcash.ui.store.StoreTierRewards
import com.qpay.xcash.ui.theme.AppTheme
import com.qpay.xcash.ui.theme.BlackGoldAssets
import com.qpay.xcash.ui.theme.BlackGoldColors
import com.qpay.xcash.ui.theme.LocalAppAssets
import com.qpay.xcash.ui.theme.LocalAppColors
import com.qpay.xcash.ui.theme.NeonAssets
import com.qpay.xcash.ui.theme.NeonColors

// Member Rewards 區塊：四格權益卡 + Claim 按鈕
@Composable
fun StoreRewardsSection(
    rewards: List<StoreReward>,
    modifier: Modifier = Modifier,
    onClaimClick: (StoreReward) -> Unit = {},
) {
    Column(modifier = modifier.fillMaxWidth()) {
        StoreSectionHeader(title = stringResource(R.string.store_section_member_rewards))
        Spacer(Modifier.height(12.dp))
        RewardRow(rewards = rewards, onActionClick = onClaimClick)
    }
}

// Rewards 分頁：依會員等級（Basic ~ Elite）各列出一排專屬權益
@Composable
fun StoreTierRewardsSection(
    tierRewards: List<StoreTierRewards>,
    modifier: Modifier = Modifier,
    onActionClick: (StoreReward) -> Unit = {},
) {
    val colors = LocalAppColors.current.store

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        tierRewards.forEachIndexed { index, group ->
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // 區塊標題只出現在第一排左側
                    if (index == 0) {
                        StoreSectionHeader(
                            title = stringResource(R.string.store_section_vouchers),
                            modifier = Modifier.weight(1f)
                        )
                    } else {
                        Spacer(Modifier.weight(1f))
                    }
                    Text(
                        text = stringResource(
                            R.string.store_tier_exclusive,
                            stringResource(group.tier.labelRes())
                        ),
                        color = colors.tierLabelText,
                        fontSize = 12.sp
                    )
                }
                Spacer(Modifier.height(10.dp))
                RewardRow(rewards = group.rewards, onActionClick = onActionClick)
            }
        }
    }
}

@Composable
private fun RewardRow(
    rewards: List<StoreReward>,
    onActionClick: (StoreReward) -> Unit,
) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        rewards.forEach { reward ->
            RewardCard(
                reward = reward,
                onClaimClick = { onActionClick(reward) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun ClaimedButton(modifier: Modifier = Modifier) {
    val colors = LocalAppColors.current.store
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(colors.claimedButtonBackground)
            .padding(horizontal = 4.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(R.string.store_claimed),
            color = colors.claimedButtonText,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )
    }
}

@Composable
private fun RewardCard(
    reward: StoreReward,
    onClaimClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalAppColors.current.store
    val assets = LocalAppAssets.current.store
    val shape = RoundedCornerShape(14.dp)

    val (iconRes, placeholder, labelRes) = when (reward.type) {
        StoreRewardType.CASH_VOUCHER -> Triple(
            assets.rewardCashVoucherIcon, Icons.Outlined.ConfirmationNumber, R.string.store_reward_cash_voucher
        )
        StoreRewardType.X_COINS -> Triple(
            assets.rewardXCoinsIcon, Icons.Outlined.Paid, R.string.store_reward_x_coins
        )
        StoreRewardType.VIP_DEALS -> Triple(
            assets.rewardVipDealsIcon, Icons.Outlined.CardGiftcard, R.string.store_reward_vip_deals
        )
        StoreRewardType.ZERO_FEES -> Triple(
            assets.rewardZeroFeesIcon, Icons.Outlined.CreditCard, R.string.store_reward_zero_fees
        )
    }

    Column(
        modifier = modifier
            .clip(shape)
            .background(colors.rewardCardBackground)
            .border(1.dp, colors.rewardCardBorder, shape)
            .padding(horizontal = 3.dp, vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(colors.rewardIconBackground),
            contentAlignment = Alignment.Center
        ) {
            StoreIcon(iconRes, placeholder, size = 22.dp)
        }
        Spacer(Modifier.height(10.dp))
        Text(
            text = stringResource(labelRes),
            color = colors.rewardTitleText,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )
        Spacer(Modifier.height(4.dp))
        Text(text = reward.value, color = colors.rewardValueText, fontSize = 10.sp, maxLines = 1)
        Spacer(Modifier.height(8.dp))
        val buttonModifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 3.dp)
        if (reward.status == StoreRewardStatus.CLAIMED) {
            ClaimedButton(modifier = buttonModifier)
        } else {
            StorePrimaryButton(
                text = stringResource(if (reward.isViewAction) R.string.store_view else R.string.store_claim),
                enabled = reward.status == StoreRewardStatus.AVAILABLE,
                onClick = onClaimClick,
                modifier = buttonModifier
            )
        }
    }
}

private val previewRewards = listOf(
    StoreReward(StoreRewardType.CASH_VOUCHER, "₱10 x 2", StoreRewardStatus.AVAILABLE),
    StoreReward(StoreRewardType.X_COINS, "+20", StoreRewardStatus.AVAILABLE),
    StoreReward(StoreRewardType.VIP_DEALS, "-", StoreRewardStatus.LOCKED),
    StoreReward(StoreRewardType.ZERO_FEES, "-", StoreRewardStatus.LOCKED),
)

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun StoreRewardsSectionPreviewNeon() {
    AppTheme(colors = NeonColors, assets = NeonAssets) {
        StoreRewardsSection(previewRewards, Modifier.padding(16.dp))
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun StoreRewardsSectionPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        StoreRewardsSection(previewRewards, Modifier.padding(16.dp))
    }
}

private val previewTierRewards = listOf(
    StoreTierRewards(
        MemberTier.BASIC,
        listOf(
            StoreReward(StoreRewardType.CASH_VOUCHER, "₱10 x 2", StoreRewardStatus.CLAIMED),
            StoreReward(StoreRewardType.X_COINS, "+20", StoreRewardStatus.CLAIMED),
            StoreReward(StoreRewardType.VIP_DEALS, "-", StoreRewardStatus.LOCKED),
            StoreReward(StoreRewardType.ZERO_FEES, "-", StoreRewardStatus.LOCKED),
        )
    ),
    StoreTierRewards(
        MemberTier.SILVER,
        listOf(
            StoreReward(StoreRewardType.CASH_VOUCHER, "₱15 x 2", StoreRewardStatus.CLAIMED),
            StoreReward(StoreRewardType.X_COINS, "+20", StoreRewardStatus.CLAIMED),
            StoreReward(StoreRewardType.VIP_DEALS, "Partner Offers", StoreRewardStatus.AVAILABLE, isViewAction = true),
            StoreReward(StoreRewardType.ZERO_FEES, "x 2", StoreRewardStatus.AVAILABLE),
        )
    ),
)

@Preview(name = "Tiers Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun StoreTierRewardsSectionPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        StoreTierRewardsSection(previewTierRewards, Modifier.padding(16.dp))
    }
}

@Preview(name = "Tiers Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun StoreTierRewardsSectionPreviewNeon() {
    AppTheme(colors = NeonColors, assets = NeonAssets) {
        StoreTierRewardsSection(previewTierRewards, Modifier.padding(16.dp))
    }
}
