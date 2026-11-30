package com.investingpro.th.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.investingpro.th.model.ChartRange
import com.investingpro.th.model.StockItem
import com.investingpro.th.ui.components.*
import com.investingpro.th.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StockDetailScreen(
    stock: StockItem,
    isInWatchlist: Boolean,
    onToggleWatchlist: () -> Unit,
    onBack: () -> Unit
) {
    var selectedRange by remember { mutableStateOf(ChartRange.M1) }
    var selectedSubTab by remember { mutableIntStateOf(0) }
    val subTabs = listOf("ภาพรวม & มูลค่า", "สุขภาพ & ProTips", "งบการเงิน", "WarrenAI ไทย")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(stock.symbol, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
                        Text(
                            stock.nameTh,
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "ย้อนกลับ")
                    }
                },
                actions = {
                    IconButton(onClick = onToggleWatchlist) {
                        Icon(
                            imageVector = if (isInWatchlist) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                            contentDescription = "เฝ้าดู",
                            tint = if (isInWatchlist) ProGold else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(bottom = 32.dp)
        ) {
            item {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "${stock.currencySymbol}${formatNumber(stock.price)}",
                            fontSize = 30.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                        PriceChangeBadge(stock.changePercent)
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FairValueBadge(stock)
                        HealthScorePill(stock.healthScore)
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    val prices = stock.chartByRange[selectedRange].orEmpty()
                    InteractivePriceChart(
                        prices = prices,
                        currencySymbol = stock.currencySymbol,
                        isPositive = stock.changePercent >= 0
                    )

                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        ChartRange.entries.forEach { range ->
                            FilterChip(
                                selected = selectedRange == range,
                                onClick = { selectedRange = range },
                                label = { Text(range.labelTh, fontSize = 12.sp) }
                            )
                        }
                    }
                }
            }

            item {
                ScrollableTabRow(
                    selectedTabIndex = selectedSubTab,
                    edgePadding = 12.dp
                ) {
                    subTabs.forEachIndexed { idx, title ->
                        Tab(
                            selected = selectedSubTab == idx,
                            onClick = { selectedSubTab = idx },
                            text = { Text(title, fontWeight = FontWeight.SemiBold, fontSize = 13.sp) }
                        )
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(12.dp))
                when (selectedSubTab) {
                    0 -> OverviewAndFairValueSection(stock)
                    1 -> HealthAndProTipsSection(stock)
                    2 -> FinancialsSection(stock)
                    3 -> WarrenAiSection(stock)
                }
            }
        }
    }
}

@Composable
private fun OverviewAndFairValueSection(stock: StockItem) {
    Column(modifier = Modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // การ์ดมูลค่าเหมาะสม (Fair Value)
        ProCard(title = "การประเมินมูลค่าเหมาะสม (Fair Value)") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("มูลค่าเหมาะสมเฉลี่ย", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(
                        "${stock.currencySymbol}${formatNumber(stock.fairValue)}",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = ProGold
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text("ส่วนต่างราคา (Upside)", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    val up = stock.upsidePercent
                    Text(
                        text = "${if (up >= 0) "+" else ""}${formatNumber(up, 1)}%",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (up >= 0) ProGreen else ProRed
                    )
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            stock.fairValueModels.forEach { model ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(model.modelNameTh, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(
                        "${stock.currencySymbol}${formatNumber(model.estimatedPrice)}",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // อัตราส่วนทางการเงินสำคัญ
        ProCard(title = "อัตราส่วนทางการเงินสำคัญ") {
            MetricRow("มูลค่าตลาด (Market Cap)", stock.marketCapTh)
            MetricRow("P/E Ratio", if (stock.peRatio > 0) "${formatNumber(stock.peRatio, 1)} เท่า" else "-")
            MetricRow("P/BV Ratio", if (stock.pbRatio > 0) "${formatNumber(stock.pbRatio, 2)} เท่า" else "-")
            MetricRow("ROE (ผลตอบแทนผู้ถือหุ้น)", if (stock.roePercent > 0) "${formatNumber(stock.roePercent, 1)}%" else "-")
            MetricRow("อัตราเงินปันผล (Dividend Yield)", if (stock.dividendYieldPercent > 0) "${formatNumber(stock.dividendYieldPercent, 2)}%" else "-")
            MetricRow("หนี้สินต่อทุน (D/E)", if (stock.debtToEquity > 0) "${formatNumber(stock.debtToEquity, 2)} เท่า" else "-")
        }

        ProCard(title = "ข้อมูลธุรกิจโดยย่อ") {
            Text(
                text = "กลุ่มอุตสาหกรรม: ${stock.sectorTh}",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = ProGold
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = stock.summaryTh,
                fontSize = 13.sp,
                lineHeight = 20.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun HealthAndProTipsSection(stock: StockItem) {
    Column(modifier = Modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        ProCard(title = "คะแนนสุขภาพทางการเงิน (${formatNumber(stock.healthScore.toDouble(), 1)} / 5.0)") {
            HealthBarRow("ความสามารถในการทำกำไร", stock.healthBreakdown.profitability)
            HealthBarRow("กระแสเงินสด", stock.healthBreakdown.cashFlow)
            HealthBarRow("การเติบโตของธุรกิจ", stock.healthBreakdown.growth)
            HealthBarRow("ความมั่นคงทางการเงิน", stock.healthBreakdown.financialStability)
        }

        ProCard(title = "ProTips สรุปจุดเด่นและข้อควรระวัง") {
            stock.proTips.forEach { tip ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = if (tip.isPositive) Icons.Default.CheckCircle else Icons.Default.Warning,
                        contentDescription = null,
                        tint = if (tip.isPositive) ProGreen else ProOrange,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(tip.titleTh, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text(
                            tip.detailTh,
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = 18.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FinancialsSection(stock: StockItem) {
    Column(modifier = Modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (stock.financials.isEmpty()) {
            ProCard(title = "งบการเงิน") {
                Text(
                    "สินทรัพย์ดิจิทัลไม่มีงบการเงินแบบบริษัทจดทะเบียน กรุณาดูข้อมูลการประเมินมูลค่าและ ProTips แทน",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            return
        }

        ProCard(title = "เปรียบเทียบรายได้และกำไรสุทธิ (พันล้าน)") {
            FinancialBarChart(stock.financials)
        }

        ProCard(title = "สรุปงบการเงินย้อนหลัง (หน่วย: พันล้าน)") {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("ปี", fontWeight = FontWeight.Bold, fontSize = 12.sp, modifier = Modifier.weight(1f))
                Text("รายได้", fontWeight = FontWeight.Bold, fontSize = 12.sp, modifier = Modifier.weight(1f))
                Text("กำไรสุทธิ", fontWeight = FontWeight.Bold, fontSize = 12.sp, modifier = Modifier.weight(1f))
                Text("กระแสเงินสดอิสระ", fontWeight = FontWeight.Bold, fontSize = 12.sp, modifier = Modifier.weight(1.2f))
            }
            HorizontalDivider(modifier = Modifier.padding(vertical = 6.dp))
            stock.financials.forEach { f ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(f.year, fontSize = 12.sp, modifier = Modifier.weight(1f))
                    Text(formatNumber(f.revenueBillion, 1), fontSize = 12.sp, modifier = Modifier.weight(1f))
                    Text(formatNumber(f.netIncomeBillion, 1), fontSize = 12.sp, color = ProGreen, modifier = Modifier.weight(1f))
                    Text(formatNumber(f.freeCashFlowBillion, 1), fontSize = 12.sp, modifier = Modifier.weight(1.2f))
                }
            }
        }
    }
}

@Composable
private fun WarrenAiSection(stock: StockItem) {
    var question by remember { mutableStateOf("") }
    val messages = remember(stock.symbol) {
        mutableStateListOf(
            false to "สวัสดีครับ! ผมคือ WarrenAI ผู้ช่วยวิเคราะห์หุ้นภาษาไทย คุณสามารถถามเกี่ยวกับ ${stock.symbol} (${stock.nameTh}) ได้เลย เช่น:\n• หุ้นนี้ถูกหรือแพง?\n• ปันผลและสุขภาพการเงินเป็นอย่างไร?\n• จุดเสี่ยงที่ต้องระวังคืออะไร?"
        )
    }

    fun answerQuestion(q: String) {
        val lower = q.lowercase()
        val reply = when {
            lower.contains("ถูก") || lower.contains("แพง") || lower.contains("fair") || lower.contains("มูลค่า") ->
                "จากโมเดล Fair Value ของ ${stock.symbol} มูลค่าเหมาะสมอยู่ที่ ${stock.currencySymbol}${formatNumber(stock.fairValue)} เทียบกับราคาปัจจุบัน ${stock.currencySymbol}${formatNumber(stock.price)} (ส่วนต่าง ${formatNumber(stock.upsidePercent, 1)}%) จัดอยู่ในสถานะ \"${stock.valuationStatus.labelTh}\" ครับ"
            lower.contains("ปันผล") || lower.contains("dividend") ->
                "${stock.symbol} มีอัตราเงินปันผลอยู่ที่ ${formatNumber(stock.dividendYieldPercent, 2)}% ต่อปี และมีคะแนนสุขภาพการเงิน ${formatNumber(stock.healthScore.toDouble(), 1)}/5.0 ครับ"
            lower.contains("เสี่ยง") || lower.contains("ระวัง") ->
                stock.proTips.filter { !it.isPositive }.joinToString("\n") { "• ${it.titleTh}: ${it.detailTh}" }
                    .ifBlank { "ปัจจุบันยังไม่พบความเสี่ยงรุนแรงในงบการเงินหลัก แต่ควรติดตามภาวะตลาดโดยรวมครับ" }
            else ->
                "สรุปภาพรวม ${stock.symbol}: ราคา ${stock.currencySymbol}${formatNumber(stock.price)} | P/E ${formatNumber(stock.peRatio, 1)} เท่า | ROE ${formatNumber(stock.roePercent, 1)}% | สุขภาพการเงิน ${formatNumber(stock.healthScore.toDouble(), 1)}/5.0 โดย ${stock.summaryTh}"
        }
        messages.add(true to q)
        messages.add(false to reply)
    }

    Column(modifier = Modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        ProCard(title = "ผู้ช่วยวิเคราะห์ WarrenAI ไทย") {
            messages.forEach { (isUser, text) ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    contentAlignment = if (isUser) Alignment.CenterEnd else Alignment.CenterStart
                ) {
                    Surface(
                        color = if (isUser) ProGold.copy(alpha = 0.22f) else MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = text,
                            fontSize = 13.sp,
                            lineHeight = 19.sp,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = question,
                    onValueChange = { question = it },
                    placeholder = { Text("พิมพ์คำถามเกี่ยวกับ ${stock.symbol}...", fontSize = 13.sp) },
                    singleLine = true,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                IconButton(
                    onClick = {
                        if (question.isNotBlank()) {
                            answerQuestion(question.trim())
                            question = ""
                        }
                    }
                ) {
                    Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "ส่ง", tint = ProGold)
                }
            }
        }
    }
}

@Composable
private fun ProCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(14.dp))
            .padding(14.dp)
    ) {
        Text(text = title, fontWeight = FontWeight.Bold, fontSize = 15.sp)
        Spacer(modifier = Modifier.height(10.dp))
        content()
    }
}

@Composable
private fun MetricRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, fontSize = 13.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun HealthBarRow(label: String, score: Float) {
    val color = when {
        score >= 4.0f -> ProGreen
        score >= 3.0f -> ProGold
        else -> ProRed
    }
    Column(modifier = Modifier.padding(vertical = 5.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, fontSize = 13.sp)
            Text("${formatNumber(score.toDouble(), 1)}/5", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = color)
        }
        Spacer(modifier = Modifier.height(4.dp))
        LinearProgressIndicator(
            progress = { (score / 5f).coerceIn(0f, 1f) },
            color = color,
            trackColor = MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier
                .fillMaxWidth()
                .height(7.dp)
                .clip(RoundedCornerShape(4.dp))
        )
    }
}
