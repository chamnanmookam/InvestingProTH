package com.investingpro.th.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.investingpro.th.data.MarketRepository
import com.investingpro.th.model.NewsArticle
import com.investingpro.th.model.StockItem
import com.investingpro.th.ui.theme.ProGold

@Composable
fun NewsScreen(onStockClick: (StockItem) -> Unit) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "ข่าวสารและบทวิเคราะห์",
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "อัปเดตข่าวหุ้นไทย หุ้นต่างประเทศ และสินทรัพย์ดิจิทัลภาษาไทย",
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        items(MarketRepository.newsArticles, key = { it.id }) { article ->
            NewsCard(
                article = article,
                onClick = {
                    val related = article.relatedSymbol?.let { sym ->
                        MarketRepository.stocks.find { it.symbol == sym }
                    }
                    if (related != null) onStockClick(related)
                }
            )
        }
    }
}

@Composable
private fun NewsCard(article: NewsArticle, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(14.dp))
            .clickable { onClick() }
            .padding(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = article.tagTh,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = ProGold,
                modifier = Modifier
                    .clip(RoundedCornerShape(4.dp))
                    .background(ProGold.copy(alpha = 0.14f))
                    .padding(horizontal = 8.dp, vertical = 2.dp)
            )
            Text(
                text = "${article.sourceTh} • ${article.timeAgoTh}",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = article.titleTh,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 21.sp
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = article.summaryTh,
            fontSize = 13.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            lineHeight = 19.sp
        )
        article.relatedSymbol?.let { sym ->
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "ดูข้อมูลหุ้น $sym →",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = ProGold
            )
        }
    }
}

@Composable
fun SettingsScreen(
    isDarkTheme: Boolean,
    onToggleTheme: (Boolean) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "ตั้งค่าแอปพลิเคชัน",
            fontSize = 22.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(MaterialTheme.colorScheme.surface)
                .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(14.dp))
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("โหมดมืด (InvestingPro Dark)", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Text(
                    "สลับระหว่างธีมมืดและธีมสว่าง",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Switch(checked = isDarkTheme, onCheckedChange = onToggleTheme)
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(MaterialTheme.colorScheme.surface)
                .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(14.dp))
                .padding(16.dp)
        ) {
            Text("เกี่ยวกับ InvestingPro ไทย", fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "เวอร์ชัน 1.0.0\nแอปวิเคราะห์หุ้นและประเมินมูลค่าเหมาะสมภาษาไทย 100% พร้อมโมเดล Fair Value, คะแนนสุขภาพการเงิน, ProTips, งบการเงิน และผู้ช่วย WarrenAI ไทย\n\nหมายเหตุ: ข้อมูลในเวอร์ชันนี้เป็นข้อมูลตัวอย่างเพื่อการศึกษาและสาธิตการใช้งาน ไม่ใช่คำแนะนำในการลงทุน",
                fontSize = 13.sp,
                lineHeight = 19.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
