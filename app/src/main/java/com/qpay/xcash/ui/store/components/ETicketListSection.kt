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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qpay.xcash.R
import com.qpay.xcash.ui.store.StoreETicket
import com.qpay.xcash.ui.theme.AppTheme
import com.qpay.xcash.ui.theme.BlackGoldAssets
import com.qpay.xcash.ui.theme.BlackGoldColors
import com.qpay.xcash.ui.theme.LocalAppAssets
import com.qpay.xcash.ui.theme.LocalAppColors
import com.qpay.xcash.ui.theme.NeonAssets
import com.qpay.xcash.ui.theme.NeonColors

// E-Tickets 分頁：單欄票券列表、隨整頁向下捲動
@Composable
fun ETicketListSection(
    tickets: List<StoreETicket>,
    modifier: Modifier = Modifier,
    onRedeemClick: (StoreETicket) -> Unit = {},
) {
    Column(modifier = modifier.fillMaxWidth()) {
        StoreSectionHeader(title = stringResource(R.string.store_section_e_tickets))
        Spacer(Modifier.height(12.dp))
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            tickets.forEach { ticket ->
                ETicketRow(ticket = ticket, onRedeemClick = { onRedeemClick(ticket) })
            }
        }
    }
}

@Composable
private fun ETicketRow(
    ticket: StoreETicket,
    onRedeemClick: () -> Unit,
) {
    val colors = LocalAppColors.current.store
    val assets = LocalAppAssets.current.store
    val shape = RoundedCornerShape(14.dp)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(colors.partnerRowBackground)
            .border(1.dp, colors.couponCardBorder, shape)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(colors.ticketIconBackground),
            contentAlignment = Alignment.Center
        ) {
            StoreIcon(assets.eTicketIcon, Icons.Outlined.Storefront, size = 24.dp)
        }
        Spacer(Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = ticket.name,
                color = colors.partnerTitleText,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(3.dp))
            Row {
                Text(
                    text = ticket.price.toString(),
                    color = colors.themePriceText,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.alignByBaseline()
                )
                Spacer(Modifier.width(3.dp))
                Text(
                    text = stringResource(R.string.store_price_unit),
                    color = colors.themePriceText,
                    fontSize = 9.sp,
                    modifier = Modifier.alignByBaseline()
                )
            }
        }
        Spacer(Modifier.width(8.dp))
        StorePrimaryButton(
            text = stringResource(R.string.store_redeem),
            onClick = onRedeemClick,
            modifier = Modifier.width(68.dp)
        )
    }
}

private val previewTickets = listOf(
    StoreETicket(1, "7-Eleven ₱150", 150),
    StoreETicket(2, "Jollibee ₱200", 200),
    StoreETicket(3, "McDonald's ₱500", 500),
)

@Preview(name = "Neon", showBackground = true, backgroundColor = 0xFF030F1B)
@Composable
private fun ETicketListSectionPreviewNeon() {
    AppTheme(colors = NeonColors, assets = NeonAssets) {
        ETicketListSection(previewTickets, Modifier.padding(16.dp))
    }
}

@Preview(name = "Black Gold", showBackground = true, backgroundColor = 0xFF050505)
@Composable
private fun ETicketListSectionPreviewBlackGold() {
    AppTheme(colors = BlackGoldColors, assets = BlackGoldAssets) {
        ETicketListSection(previewTickets, Modifier.padding(16.dp))
    }
}
