package com.qpay.xcash.ui.store.pointhistory.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qpay.xcash.ui.store.pointhistory.PointRecord
import com.qpay.xcash.ui.store.pointhistory.PointRecordType
import com.qpay.xcash.ui.theme.AppTheme
import com.qpay.xcash.ui.theme.BlackGoldAssets
import com.qpay.xcash.ui.theme.BlackGoldColors
import com.qpay.xcash.ui.theme.LocalAppColors
import com.qpay.xcash.ui.theme.NeonAssets
import com.qpay.xcash.ui.theme.NeonColors
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

private val dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm", Locale.US)

// 一筆點數紀錄：標題 + 時間，右側 X 幣徽章 + 增減數量
@Composable
fun PointRecordRow(
    record: PointRecord,
    modifier: Modifier = Modifier,
) {
    val colors = LocalAppColors.current.pointHistory
    val isEarned = record.amount > 0

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(colors.recordBackground)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = record.title,
                color = colors.recordTitleText,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = record.dateTime.format(dateTimeFormatter),
                color = colors.recordDateText,
                fontSize = 10.sp,
                modifier = Modifier.padding(top = 2.dp)
            )
        }
        Spacer(Modifier.width(8.dp))
        Box(
            modifier = Modifier
                .size(18.dp)
                .clip(CircleShape)
                .background(colors.coinBadgeBackground),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = null,
                tint = if (isEarned) colors.earnedText else colors.coinBadgeTint,
                modifier = Modifier.size(11.dp)
            )
        }
        Spacer(Modifier.width(8.dp))
        Text(
            text = if (isEarned) "+${record.amount}" else record.amount.toString(),
            color = if (isEarned) colors.earnedText else colors.spentText,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.End,
            modifier = Modifier.widthIn(min = 44.dp)
        )
    }
}

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun PointRecordRowPreviewNeon() {
    AppTheme(colors = NeonColors, assets = NeonAssets) {
        PointRecordRow(
            PointRecord(1, "Daily Check-in Bonus", LocalDateTime.of(2026, 11, 26, 9, 12), 10, PointRecordType.EARNED),
            Modifier.padding(16.dp)
        )
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun PointRecordRowPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        PointRecordRow(
            PointRecord(1, "Daily Check-in Bonus", LocalDateTime.of(2026, 11, 26, 9, 12), 10, PointRecordType.EARNED),
            Modifier.padding(16.dp)
        )
    }
}
