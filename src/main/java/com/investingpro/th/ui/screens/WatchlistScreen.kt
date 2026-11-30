package com.investingpro.th.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.investingpro.th.data.MarketRepository
import com.investingpro.th.model.StockItem
import com.investingpro.th.model.ValuationStatus
import com.investingpro.th.ui.theme.ProGold
import com.investingpro.th.ui.theme.ProGreen

@Composable
fun WatchlistScreen(
    watchlistSymbols: Set<String>,
    onToggleWatchlist: (String) -> Unit,
    onStockClick: (StockItem) -> Unit
) {
    val watchedStocks = remember(watchlistSymbols) {
        MarketRepository.stocks.filter { watchlistSymbols.contains(it.symbol) }
    }
    val undervaluedCount = watchedStocks.count { it.valuationStatus == ValuationStatus.UNDERVALUED }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        item {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "รายการเฝ้าดู (Watchlist)",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "ติดตามหุ้นที่คุณสนใจพร้อมสถานะมูลค่าเหมาะสมแบบเรียลไทม์",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    SummaryBox(
                        title = "หุ้นที่ติดตาม",
                        value = "${watchedStocks.size} ตัว",
                        accent = ProGold,
                        modifier = Modifier.weight(1f)
                    )
                    SummaryBox(
                        title = "ต่ำกว่ามูลค่าเหมาะสม",
                        value = "$undervaluedCount ตัว",
                        accent = ProGreen,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        if (watchedStocks.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp)
                ) {
                    Text(
                        text = "ยังไม่มีหุ้นในรายการเฝ้าดู\nกดไอคอนบุ๊กมาร์กที่หน้าตลาดเพื่อเพิ่มหุ้นที่ต้องการติดตาม",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 14.sp
                    )
                }
            }
        } else {
            items(watchedStocks, key = { it.symbol }) { stock ->
                StockRowCard(
                    stock = stock,
                    isInWatchlist = true,
                    onToggleWatchlist = { onToggleWatchlist(stock.symbol) },
                    onClick = { onStockClick(stock) }
                )
            }
        }
    }
}

@Composable
private fun SummaryBox(
    title: String,
    value: String,
    accent: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(12.dp))
            .padding(14.dp)
    ) {
        Text(text = title, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = value, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = accent)
    }
}
