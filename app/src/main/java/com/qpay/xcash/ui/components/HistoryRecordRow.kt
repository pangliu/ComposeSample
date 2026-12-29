package com.qpay.xcash.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qpay.xcash.ui.theme.AppTheme
import com.qpay.xcash.ui.theme.BlackGoldColors
import com.qpay.xcash.ui.theme.LocalAppColors
import com.qpay.xcash.ui.theme.NeonColors
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

private val dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm", Locale.US)

// 一筆歷史紀錄：標題 + 時間，右側內容由呼叫端決定
@Composable
fun HistoryRecordRow(
    title: String,
    dateTime: LocalDateTime,
    modifier: Modifier = Modifier,
    trailing: @Composable RowScope.() -> Unit = {},
) {
    val colors = LocalAppColors.current.history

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
                text = title,
                color = colors.recordTitleText,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = dateTime.format(dateTimeFormatter),
                color = colors.recordDateText,
                fontSize = 10.sp,
                modifier = Modifier.padding(top = 2.dp)
            )
        }
        trailing()
    }
}

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun HistoryRecordRowPreviewNeon() {
    AppTheme(colors = NeonColors) {
        HistoryRecordRow("Cash Voucher", LocalDateTime.of(2026, 11, 26, 9, 12), Modifier.padding(16.dp))
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun HistoryRecordRowPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors) {
        HistoryRecordRow("Cash Voucher", LocalDateTime.of(2026, 11, 26, 9, 12), Modifier.padding(16.dp))
    }
}
