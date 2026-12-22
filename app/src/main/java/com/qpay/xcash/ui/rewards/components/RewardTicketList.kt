package com.qpay.xcash.ui.rewards.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qpay.xcash.R
import com.qpay.xcash.ui.rewards.RewardTicket
import com.qpay.xcash.ui.rewards.RewardTicketCategory
import com.qpay.xcash.ui.theme.AppTheme
import com.qpay.xcash.ui.theme.BlackGoldColors
import com.qpay.xcash.ui.theme.LocalAppColors
import com.qpay.xcash.ui.theme.NeonColors

@Composable
fun RewardTicketList(
    tickets: List<RewardTicket>,
    modifier: Modifier = Modifier,
    onUseClick: (RewardTicket) -> Unit = {},
) {
    val colors = LocalAppColors.current.rewards

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (tickets.isEmpty()) {
            Text(
                text = stringResource(R.string.rewards_empty),
                color = colors.ticketSubText,
                fontSize = 13.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 32.dp)
            )
        }
        tickets.forEach { ticket ->
            TicketRow(ticket = ticket, onUseClick = { onUseClick(ticket) })
        }
    }
}

@Composable
private fun TicketRow(ticket: RewardTicket, onUseClick: () -> Unit) {
    val colors = LocalAppColors.current.rewards
    val shape = RoundedCornerShape(10.dp)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(colors.ticketBackground)
            .border(1.dp, colors.ticketBorder, shape)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = ticket.name,
                color = colors.ticketTitleText,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = stringResource(R.string.rewards_ticket_info, ticket.expireDate, ticket.benefit),
                color = colors.ticketSubText,
                fontSize = 11.sp,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
        Spacer(Modifier.width(12.dp))
        Text(
            text = stringResource(R.string.rewards_use),
            color = colors.useButtonText,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .width(56.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(colors.useButtonFill)
                .clickable(
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() },
                    onClick = onUseClick
                )
                .padding(vertical = 4.dp)
        )
    }
}

private val previewTickets = listOf(
    RewardTicket(1, "Partner Discount Coupon", RewardTicketCategory.COUPON, "Dec 30", "10% OFF"),
    RewardTicket(2, "Cash Voucher", RewardTicketCategory.VOUCHER, "Dec 30", "₱30 Discount"),
)

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun RewardTicketListPreviewNeon() {
    AppTheme(colors = NeonColors) {
        RewardTicketList(previewTickets, Modifier.padding(16.dp))
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun RewardTicketListPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors) {
        RewardTicketList(previewTickets, Modifier.padding(16.dp))
    }
}
