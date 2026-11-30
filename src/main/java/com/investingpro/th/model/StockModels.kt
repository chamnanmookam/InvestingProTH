package com.investingpro.th.model

enum class MarketCategory(val labelTh: String) {
    ALL("ทั้งหมด"),
    SET("หุ้นไทย (SET)"),
    US("หุ้นสหรัฐฯ (US)"),
    CRYPTO("คริปโต")
}

enum class ValuationStatus(val labelTh: String) {
    UNDERVALUED("ต่ำกว่ามูลค่า"),
    FAIR("ราคาเหมาะสม"),
    OVERVALUED("สูงกว่ามูลค่า")
}

enum class ChartRange(val labelTh: String) {
    D1("1วัน"),
    W1("1สัปดาห์"),
    M1("1เดือน"),
    Y1("1ปี"),
    Y5("5ปี")
}

data class MarketIndex(
    val nameTh: String,
    val symbol: String,
    val value: String,
    val changePercent: Double
)

data class ProTip(
    val isPositive: Boolean,
    val titleTh: String,
    val detailTh: String
)

data class YearlyFinancial(
    val year: String,
    val revenueBillion: Double,
    val netIncomeBillion: Double,
    val totalAssetsBillion: Double,
    val totalDebtBillion: Double,
    val operatingCashFlowBillion: Double,
    val freeCashFlowBillion: Double
)

data class HealthBreakdown(
    val profitability: Float,   // เต็ม 5.0
    val cashFlow: Float,        // เต็ม 5.0
    val growth: Float,          // เต็ม 5.0
    val financialStability: Float // เต็ม 5.0
)

data class FairValueModel(
    val modelNameTh: String,
    val estimatedPrice: Double
)

data class StockItem(
    val symbol: String,
    val nameTh: String,
    val sectorTh: String,
    val category: MarketCategory,
    val currencySymbol: String,
    val price: Double,
    val changePercent: Double,
    val fairValue: Double,
    val healthScore: Float, // เต็ม 5.0
    val peRatio: Double,
    val pbRatio: Double,
    val roePercent: Double,
    val dividendYieldPercent: Double,
    val marketCapTh: String,
    val debtToEquity: Double,
    val summaryTh: String,
    val healthBreakdown: HealthBreakdown,
    val fairValueModels: List<FairValueModel>,
    val proTips: List<ProTip>,
    val financials: List<YearlyFinancial>,
    val chartByRange: Map<ChartRange, List<Double>>
) {
    val upsidePercent: Double
        get() = ((fairValue - price) / price) * 100.0

    val valuationStatus: ValuationStatus
        get() = when {
            upsidePercent >= 10.0 -> ValuationStatus.UNDERVALUED
            upsidePercent <= -10.0 -> ValuationStatus.OVERVALUED
            else -> ValuationStatus.FAIR
        }
}

data class ProPickStrategy(
    val id: String,
    val titleTh: String,
    val subtitleTh: String,
    val annualReturnPercent: Double,
    val winRatePercent: Int,
    val riskLevelTh: String,
    val stockSymbols: List<String>
)

data class NewsArticle(
    val id: String,
    val titleTh: String,
    val summaryTh: String,
    val sourceTh: String,
    val timeAgoTh: String,
    val tagTh: String,
    val relatedSymbol: String? = null
)
