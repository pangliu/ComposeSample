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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qpay.xcash.R
import com.qpay.xcash.ui.membercenter.MemberMission
import com.qpay.xcash.ui.membercenter.MemberMissionStatus
import com.qpay.xcash.ui.membercenter.MemberMissionType
import com.qpay.xcash.ui.membercenter.MemberTier
import com.qpay.xcash.ui.theme.AppTheme
import com.qpay.xcash.ui.theme.BlackGoldAssets
import com.qpay.xcash.ui.theme.BlackGoldColors
import com.qpay.xcash.ui.theme.LocalAppAssets
import com.qpay.xcash.ui.theme.LocalAppColors
import com.qpay.xcash.ui.theme.NeonAssets
import com.qpay.xcash.ui.theme.NeonColors

// 「Upgrade Mission」升級任務區塊：標題 + 完成度膠囊 + 任務列
@Composable
fun UpgradeMissionSection(
    targetTier: MemberTier,
    missions: List<MemberMission>,
    modifier: Modifier = Modifier,
) {
    val colors = LocalAppColors.current.memberCenter
    val completedCount = missions.count { it.status == MemberMissionStatus.COMPLETED }

    Column(modifier = modifier.fillMaxWidth()) {
        MemberSectionHeader(
            title = stringResource(R.string.member_center_upgrade_mission),
            subtitle = stringResource(
                R.string.member_center_upgrade_mission_subtitle,
                stringResource(targetTier.labelRes())
            ),
            trailing = {
                val pillShape = RoundedCornerShape(50)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(pillShape)
                        .background(colors.completedPillBackground)
                        .border(1.dp, colors.completedPillBorder, pillShape)
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = colors.completedPillText,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = stringResource(
                            R.string.member_center_missions_completed,
                            completedCount,
                            missions.size
                        ),
                        color = colors.completedPillText,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        )
        Spacer(Modifier.height(12.dp))
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            missions.forEach { mission -> MissionRow(mission) }
        }
    }
}

@Composable
private fun MissionRow(mission: MemberMission, modifier: Modifier = Modifier) {
    val colors = LocalAppColors.current.memberCenter
    val assets = LocalAppAssets.current.memberCenter
    val shape = RoundedCornerShape(14.dp)

    val (iconRes, titleRes) = when (mission.type) {
        MemberMissionType.LINK_BANK -> assets.missionLinkBankIcon to R.string.member_center_mission_link_bank
        MemberMissionType.FIRST_TRANSFER -> assets.missionTransferIcon to R.string.member_center_mission_first_transfer
        MemberMissionType.FIRST_CASH_IN -> assets.missionCashInIcon to R.string.member_center_mission_first_cash_in
        MemberMissionType.INVITE_FRIEND -> assets.missionInviteIcon to R.string.member_center_mission_invite_friend
    }
    val statusRes = when (mission.status) {
        MemberMissionStatus.NOT_STARTED -> R.string.member_center_mission_not_started
        MemberMissionStatus.IN_PROGRESS -> R.string.member_center_mission_in_progress
        MemberMissionStatus.COMPLETED -> R.string.member_center_mission_done
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(colors.missionCardBackground)
            .border(1.dp, colors.missionCardBorder, shape)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(colors.missionIconBackground),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(iconRes),
                contentDescription = null,
                modifier = Modifier.size(28.dp)
            )
        }

        Spacer(Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = stringResource(titleRes),
                color = colors.missionTitleText,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp))
            // 進度條
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(colors.missionProgressTrack)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(mission.progress.coerceIn(0f, 1f))
                        .height(4.dp)
                        .background(colors.missionProgressFill)
                )
            }
            Text(
                text = stringResource(statusRes),
                color = colors.missionStatusText,
                fontSize = 11.sp,
                modifier = Modifier.padding(top = 6.dp)
            )
        }

        if (mission.isLocked) {
            Spacer(Modifier.width(12.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .background(colors.missionLockedBackground)
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = null,
                    tint = colors.missionLockedText,
                    modifier = Modifier.size(12.dp)
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    text = stringResource(R.string.member_center_locked),
                    color = colors.missionLockedText,
                    fontSize = 11.sp
                )
            }
        }
    }
}

private val previewMissions = MemberMissionType.entries.map {
    MemberMission(it, MemberMissionStatus.NOT_STARTED, 0f, isLocked = true)
}

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun UpgradeMissionSectionPreviewNeon() {
    AppTheme(colors = NeonColors, assets = NeonAssets) {
        UpgradeMissionSection(MemberTier.SILVER, previewMissions, Modifier.padding(16.dp))
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun UpgradeMissionSectionPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        UpgradeMissionSection(MemberTier.SILVER, previewMissions, Modifier.padding(16.dp))
    }
}
