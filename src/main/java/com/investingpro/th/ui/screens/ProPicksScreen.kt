package com.investingpro.th.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.investingpro.th.data.MarketRepository
import com.investingpro.th.model.ProPickStrategy
import com.investingpro.th.model.StockItem
import com.investingpro.th.model.ValuationStatus
import com.investingpro.th.ui.components.formatNumber
import com.investingpro.th.ui.theme.ProGold
import com.investingpro.th.ui.theme.ProGreen

@Composable
fun ProPicksScreen(
    watchlistSymbols: Set<String>,
    onToggleWatchlist: (String) -> Unit,
    onStockClick: (StockItem) -> Unit
) {
    var selectedFilter by remember { mutableStateOf("ทั้งหมด") }
    val filters = listOf("ทั้งหมด", "ต่ำกว่ามูลค่า", "ปันผล > 3%", "สุขภาพ >= 4.2", "P/E < 25")

    val screenedStocks = remember(selectedFilter) {
        MarketRepository.stocks.filter { stock ->
            when (selectedFilter) {
                "ต่ำกว่ามูลค่า" -> stock.valuationStatus == ValuationStatus.UNDERVALUED
                "ปันผล > 3%" -> stock.dividendYieldPercent >= 3.0
                "สุขภาพ >= 4.2" -> stock.healthScore >= 4.2f
                "P/E < 25" -> stock.peRatio in 0.1..25.0
                else -> true
            }
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        item {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "ProPicks AI & คัดกรองหุ้น",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = ProGold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "กลยุทธ์คัดเลือกหุ้นด้วยโมเดล AI และตัวกรองปัจจัยพื้นฐาน",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item {
            Text(
                text = "พอร์ตแนะนำโดย AI (ProPicks)",
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
            )
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(MarketRepository.proPickStrategies) { strategy ->
                    StrategyCard(strategy = strategy, onStockClick = onStockClick)
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "ตัวกรองหุ้นอัจฉริยะ (Screener)",
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
            )
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filters) { filter ->
                    FilterChip(
                        selected = selectedFilter == filter,
                        onClick = { selectedFilter = filter },
                        label = { Text(filter) }
                    )
                }
            }
        }

        items(screenedStocks, key = { it.symbol }) { stock ->
            StockRowCard(
                stock = stock,
                isInWatchlist = watchlistSymbols.contains(stock.symbol),
                onToggleWatchlist = { onToggleWatchlist(stock.symbol) },
                onClick = { onStockClick(stock) }
            )
        }
    }
}

@Composable
private fun StrategyCard(
    strategy: ProPickStrategy,
    onStockClick: (StockItem) -> Unit
) {
    Column(
        modifier = Modifier
            .width(280.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, ProGold.copy(alpha = 0.45f), RoundedCornerShape(14.dp))
            .padding(14.dp)
    ) {
        Text(
            text = strategy.titleTh,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = ProGold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = strategy.subtitleTh,
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            lineHeight = 17.sp
        )
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("ผลตอบแทนเฉลี่ย/ปี", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(
                    "+${formatNumber(strategy.annualReturnPercent, 1)}%",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = ProGreen
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text("อัตราชนะย้อนหลัง", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(
                    "${strategy.winRatePercent}%",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            strategy.stockSymbols.forEach { sym ->
                val stock = MarketRepository.stocks.find { it.symbol == sym }
                if (stock != null) {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(6.dp),
                        modifier = Modifier.clickable { onStockClick(stock) }
                    ) {
                        Text(
                            text = sym,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}
