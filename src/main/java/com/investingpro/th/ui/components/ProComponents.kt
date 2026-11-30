package com.investingpro.th.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.investingpro.th.model.StockItem
import com.investingpro.th.model.ValuationStatus
import com.investingpro.th.model.YearlyFinancial
import com.investingpro.th.ui.theme.*
import java.util.Locale
import kotlin.math.roundToInt

fun formatNumber(value: Double, decimals: Int = 2): String {
    return String.format(Locale.US, "%,.${decimals}f", value)
}

@Composable
fun PriceChangeBadge(changePercent: Double, modifier: Modifier = Modifier) {
    val isPositive = changePercent >= 0
    val textColor = if (isPositive) ProGreen else ProRed
    val bgColor = if (isPositive) ProGreenBg else ProRedBg
    val prefix = if (isPositive) "+" else ""

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(6.dp))
            .background(bgColor)
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = "$prefix${formatNumber(changePercent)}%",
            color = textColor,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun FairValueBadge(stock: StockItem, modifier: Modifier = Modifier) {
    val (bg, fg) = when (stock.valuationStatus) {
        ValuationStatus.UNDERVALUED -> ProGreenBg to ProGreen
        ValuationStatus.FAIR -> Color(0x22F5B800) to ProGold
        ValuationStatus.OVERVALUED -> ProRedBg to ProRed
    }
    val upsideText = if (stock.upsidePercent >= 0) {
        "+${formatNumber(stock.upsidePercent, 1)}%"
    } else {
        "${formatNumber(stock.upsidePercent, 1)}%"
    }

    Row(
        modifier = modifier
            .clip(RoundedCornerShape(6.dp))
            .background(bg)
            .padding(horizontal = 8.dp, vertical = 3.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "${stock.valuationStatus.labelTh} ($upsideText)",
            color = fg,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun HealthScorePill(score: Float, modifier: Modifier = Modifier) {
    val color = when {
        score >= 4.0f -> ProGreen
        score >= 3.0f -> ProGold
        else -> ProRed
    }
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(6.dp))
            .border(1.dp, color.copy(alpha = 0.5f), RoundedCornerShape(6.dp))
            .padding(horizontal = 7.dp, vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "สุขภาพ ${formatNumber(score.toDouble(), 1)}/5",
            color = color,
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun InteractivePriceChart(
    prices: List<Double>,
    currencySymbol: String,
    isPositive: Boolean,
    modifier: Modifier = Modifier
) {
    if (prices.isEmpty()) return

    var selectedIndex by remember(prices) { mutableStateOf<Int?>(null) }
    val lineColor = if (isPositive) ProGreen else ProRed

    Column(modifier = modifier) {
        val activePrice = selectedIndex?.let { prices.getOrNull(it) } ?: prices.last()
        val minPrice = prices.minOrNull() ?: 0.0
        val maxPrice = prices.maxOrNull() ?: 0.0

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (selectedIndex != null) {
                    "ราคาที่จุดเลือก: $currencySymbol${formatNumber(activePrice)}"
                } else {
                    "แตะหรือลากบนกราฟเพื่อดูราคา"
                },
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 12.sp
            )
            Text(
                text = "ต่ำสุด $currencySymbol${formatNumber(minPrice)} • สูงสุด $currencySymbol${formatNumber(maxPrice)}",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 11.sp
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .pointerInput(prices) {
                    detectTapGestures { offset ->
                        val ratio = (offset.x / size.width).coerceIn(0f, 1f)
                        selectedIndex = (ratio * (prices.size - 1)).roundToInt()
                    }
                }
                .pointerInput(prices) {
                    detectHorizontalDragGestures(
                        onDragEnd = { selectedIndex = null },
                        onDragCancel = { selectedIndex = null }
                    ) { change, _ ->
                        val ratio = (change.position.x / size.width).coerceIn(0f, 1f)
                        selectedIndex = (ratio * (prices.size - 1)).roundToInt()
                    }
                }
        ) {
            val w = size.width
            val h = size.height
            val range = (maxPrice - minPrice).takeIf { it > 0.0 } ?: 1.0

            val points = prices.mapIndexed { idx, value ->
                val x = if (prices.size == 1) w / 2f else (idx.toFloat() / (prices.size - 1)) * w
                val y = h - (((value - minPrice) / range).toFloat() * (h * 0.84f) + h * 0.08f)
                Offset(x, y)
            }

            val linePath = Path().apply {
                points.forEachIndexed { index, pt ->
                    if (index == 0) moveTo(pt.x, pt.y) else lineTo(pt.x, pt.y)
                }
            }

            val fillPath = Path().apply {
                addPath(linePath)
                lineTo(points.last().x, h)
                lineTo(points.first().x, h)
                close()
            }

            drawPath(
                path = fillPath,
                brush = Brush.verticalGradient(
                    colors = listOf(lineColor.copy(alpha = 0.28f), Color.Transparent)
                )
            )

            drawPath(
                path = linePath,
                color = lineColor,
                style = Stroke(width = 5f, cap = StrokeCap.Round)
            )

            selectedIndex?.let { idx ->
                val pt = points.getOrNull(idx)
                if (pt != null) {
                    drawLine(
                        color = ProGold.copy(alpha = 0.7f),
                        start = Offset(pt.x, 0f),
                        end = Offset(pt.x, h),
                        strokeWidth = 2f
                    )
                    drawCircle(
                        color = ProGold,
                        radius = 10f,
                        center = pt
                    )
                }
            }
        }
    }
}

@Composable
fun FinancialBarChart(
    financials: List<YearlyFinancial>,
    modifier: Modifier = Modifier
) {
    if (financials.isEmpty()) return
    val maxVal = financials.maxOf { maxOf(it.revenueBillion, it.netIncomeBillion) }.coerceAtLeast(1.0)

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            LegendDot(color = ProBlue, label = "รายได้รวม")
            LegendDot(color = ProGreen, label = "กำไรสุทธิ")
        }
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.Bottom
        ) {
            financials.forEach { item ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Bottom,
                    modifier = Modifier.fillMaxHeight()
                ) {
                    Row(
                        verticalAlignment = Alignment.Bottom,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        val revRatio = (item.revenueBillion / maxVal).toFloat().coerceIn(0.05f, 1f)
                        val netRatio = (item.netIncomeBillion / maxVal).toFloat().coerceIn(0.05f, 1f)
                        Box(
                            modifier = Modifier
                                .width(16.dp)
                                .fillMaxHeight(revRatio)
                                .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                                .background(ProBlue)
                        )
                        Box(
                            modifier = Modifier
                                .width(16.dp)
                                .fillMaxHeight(netRatio)
                                .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                                .background(ProGreen)
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = item.year,
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun LegendDot(color: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(color)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = label,
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
