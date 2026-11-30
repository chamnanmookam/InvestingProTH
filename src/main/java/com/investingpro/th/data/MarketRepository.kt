package com.investingpro.th.data

import com.investingpro.th.model.*

object MarketRepository {

    val marketIndices = listOf(
        MarketIndex("ดัชนี SET", "SET", "1,428.65", 0.74),
        MarketIndex("SET50", "SET50", "918.40", 0.89),
        MarketIndex("S&P 500", "SPX", "6,032.15", 0.56),
        MarketIndex("แนสแด็ก 100", "NDX", "21,145.80", 1.12),
        MarketIndex("ทองคำโลก", "XAU", "2,654.30", -0.28),
        MarketIndex("บิตคอยน์", "BTC", "96,420.00", 2.35)
    )

    val stocks: List<StockItem> = listOf(
        StockItem(
            symbol = "PTT",
            nameTh = "บมจ. ปตท.",
            sectorTh = "พลังงานและสาธารณูปโภค",
            category = MarketCategory.SET,
            currencySymbol = "฿",
            price = 33.50,
            changePercent = 1.52,
            fairValue = 39.80,
            healthScore = 4.1f,
            peRatio = 8.9,
            pbRatio = 0.85,
            roePercent = 10.4,
            dividendYieldPercent = 5.97,
            marketCapTh = "9.57 แสนล้านบาท",
            debtToEquity = 0.78,
            summaryTh = "ผู้ประกอบการพลังงานครบวงจรรายใหญ่ที่สุดของไทย มีกระแสเงินสดมั่นคงและจ่ายเงินปันผลสม่ำเสมอ",
            healthBreakdown = HealthBreakdown(4.0f, 4.4f, 3.4f, 4.5f),
            fairValueModels = listOf(
                FairValueModel("DCF (กระแสเงินสดคิดลด 5 ปี)", 41.20),
                FairValueModel("เทียบ P/E กลุ่มพลังงาน", 38.50),
                FairValueModel("P/BV เฉลี่ยย้อนหลัง", 39.70)
            ),
            proTips = listOf(
                ProTip(true, "อัตราปันผลสูงกว่าค่าเฉลี่ยตลาด", "จ่ายปันผลต่อเนื่องมากกว่า 15 ปี อัตราผลตอบแทนราว 5.97% ต่อปี"),
                ProTip(true, "ราคาซื้อขายต่ำกว่ามูลค่าทางบัญชี", "ค่า P/BV อยู่ที่ 0.85 เท่า สะท้อนระดับราคาที่ยังไม่แพง"),
                ProTip(false, "กำไรผันผวนตามราคาน้ำมันดิบ", "อัตรากำไรขั้นต้นของธุรกิจโรงกลั่นและปิโตรเคมียังมีความผันผวนตามตลาดโลก")
            ),
            financials = listOf(
                YearlyFinancial("2564", 2258.8, 108.4, 3078.0, 912.0, 295.0, 142.0),
                YearlyFinancial("2565", 3367.2, 91.2, 3415.0, 1045.0, 240.0, 98.0),
                YearlyFinancial("2566", 3144.8, 112.0, 3460.0, 985.0, 318.0, 165.0),
                YearlyFinancial("2567", 3210.5, 118.6, 3520.0, 940.0, 335.0, 184.0)
            ),
            chartByRange = mapOf(
                ChartRange.D1 to listOf(33.00, 33.10, 33.05, 33.25, 33.20, 33.40, 33.50),
                ChartRange.W1 to listOf(32.25, 32.50, 32.75, 32.60, 33.00, 33.25, 33.50),
                ChartRange.M1 to listOf(31.50, 31.80, 32.10, 32.00, 32.60, 33.10, 33.50),
                ChartRange.Y1 to listOf(31.00, 32.20, 31.40, 33.80, 32.90, 33.15, 33.50),
                ChartRange.Y5 to listOf(35.00, 38.50, 33.00, 31.80, 34.20, 32.50, 33.50)
            )
        ),
        StockItem(
            symbol = "ADVANC",
            nameTh = "บมจ. แอดวานซ์ อินโฟร์ เซอร์วิส",
            sectorTh = "เทคโนโลยีสารสนเทศและการสื่อสาร",
            category = MarketCategory.SET,
            currencySymbol = "฿",
            price = 286.00,
            changePercent = 1.06,
            fairValue = 312.00,
            healthScore = 4.4f,
            peRatio = 24.8,
            pbRatio = 8.9,
            roePercent = 36.2,
            dividendYieldPercent = 3.45,
            marketCapTh = "8.51 แสนล้านบาท",
            debtToEquity = 1.65,
            summaryTh = "ผู้นำเครือข่าย 5G และอินเทอร์เน็ตบ้านในไทย รายได้ประจำแข็งแกร่งและ ROE สูงโดดเด่น",
            healthBreakdown = HealthBreakdown(4.7f, 4.6f, 4.1f, 4.2f),
            fairValueModels = listOf(
                FairValueModel("DCF (กระแสเงินสดคิดลด)", 318.00),
                FairValueModel("EV/EBITDA กลุ่มโทรคมนาคม", 306.00)
            ),
            proTips = listOf(
                ProTip(true, "ROE สูงระดับ 36.2%", "ประสิทธิภาพการทำกำไรต่อส่วนผู้ถือหุ้นสูงกว่าค่าเฉลี่ยอุตสาหกรรมมาก"),
                ProTip(true, "กระแสเงินสดอิสระเติบโตต่อเนื่อง", "อานิสงส์จากการควบรวมตลาดและการขยายฐานลูกค้า 5G ARPU เพิ่มขึ้น"),
                ProTip(false, "ระดับ P/E สูงกว่าค่าเฉลี่ยในอดีต", "ซื้อขายที่ P/E 24.8 เท่า ต้องติดตามการเติบโตของกำไรให้ทันราคา")
            ),
            financials = listOf(
                YearlyFinancial("2564", 181.3, 26.9, 356.0, 128.0, 88.0, 41.0),
                YearlyFinancial("2565", 185.5, 26.0, 337.0, 118.0, 86.0, 44.0),
                YearlyFinancial("2566", 188.9, 29.1, 454.0, 175.0, 94.0, 50.0),
                YearlyFinancial("2567", 213.4, 34.8, 442.0, 162.0, 102.0, 58.0)
            ),
            chartByRange = mapOf(
                ChartRange.D1 to listOf(283.0, 284.0, 283.5, 285.0, 284.5, 285.5, 286.0),
                ChartRange.W1 to listOf(279.0, 280.0, 282.0, 281.0, 284.0, 285.0, 286.0),
                ChartRange.M1 to listOf(268.0, 272.0, 276.0, 274.0, 280.0, 283.0, 286.0),
                ChartRange.Y1 to listOf(215.0, 224.0, 238.0, 250.0, 268.0, 279.0, 286.0),
                ChartRange.Y5 to listOf(185.0, 175.0, 198.0, 212.0, 226.0, 265.0, 286.0)
            )
        ),
        StockItem(
            symbol = "CPALL",
            nameTh = "บมจ. ซีพี ออลล์",
            sectorTh = "พาณิชย์",
            category = MarketCategory.SET,
            currencySymbol = "฿",
            price = 62.50,
            changePercent = -0.79,
            fairValue = 74.00,
            healthScore = 3.9f,
            peRatio = 22.4,
            pbRatio = 4.5,
            roePercent = 20.8,
            dividendYieldPercent = 1.95,
            marketCapTh = "5.61 แสนล้านบาท",
            debtToEquity = 1.92,
            summaryTh = "ผู้บริหารร้านสะดวกซื้อ 7-Eleven กว่า 14,500 สาขา และถือหุ้นใหญ่ในธุรกิจค้าส่ง-ค้าปลีก",
            healthBreakdown = HealthBreakdown(4.1f, 4.0f, 4.2f, 3.3f),
            fairValueModels = listOf(
                FairValueModel("DCF (กระแสเงินสดคิดลด)", 75.50),
                FairValueModel("เทียบ P/E กลุ่มค้าปลีก", 72.50)
            ),
            proTips = listOf(
                ProTip(true, "ยอดขายสาขาเดิม (SSSG) ฟื้นตัวดี", "ได้แรงหนุนจากนักท่องเที่ยวและสินค้ากลุ่มอาหารพร้อมทานมาร์จิ้นสูง"),
                ProTip(false, "ภาระหนี้สินต่อทุนค่อนข้างสูง", "D/E อยู่ที่ 1.92 เท่า จากการขยายสาขาและเข้าซื้อกิจการในอดีต")
            ),
            financials = listOf(
                YearlyFinancial("2564", 585.7, 13.0, 931.0, 412.0, 56.0, 24.0),
                YearlyFinancial("2565", 852.6, 13.3, 924.0, 398.0, 62.0, 29.0),
                YearlyFinancial("2566", 921.2, 18.5, 926.0, 376.0, 74.0, 41.0),
                YearlyFinancial("2567", 982.4, 24.6, 940.0, 355.0, 82.0, 48.0)
            ),
            chartByRange = mapOf(
                ChartRange.D1 to listOf(63.00, 62.75, 62.75, 62.50, 62.25, 62.50, 62.50),
                ChartRange.W1 to listOf(64.00, 63.75, 63.25, 63.50, 63.00, 62.75, 62.50),
                ChartRange.M1 to listOf(60.50, 61.75, 63.50, 64.25, 63.25, 62.75, 62.50),
                ChartRange.Y1 to listOf(55.00, 57.50, 59.00, 61.50, 64.00, 63.00, 62.50),
                ChartRange.Y5 to listOf(72.00, 61.00, 64.00, 58.00, 60.00, 61.50, 62.50)
            )
        ),
        StockItem(
            symbol = "DELTA",
            nameTh = "บมจ. เดลต้า อีเลคโทรนิคส์ (ประเทศไทย)",
            sectorTh = "ชิ้นส่วนอิเล็กทรอนิกส์",
            category = MarketCategory.SET,
            currencySymbol = "฿",
            price = 148.50,
            changePercent = 3.13,
            fairValue = 112.00,
            healthScore = 4.2f,
            peRatio = 84.5,
            pbRatio = 23.1,
            roePercent = 29.5,
            dividendYieldPercent = 0.30,
            marketCapTh = "1.85 ล้านล้านบาท",
            debtToEquity = 0.35,
            summaryTh = "ผู้ผลิต Power Electronics สำหรับ Data Center และรถยนต์ไฟฟ้า เติบโตสูงตามกระแส AI",
            healthBreakdown = HealthBreakdown(4.6f, 4.0f, 4.8f, 4.4f),
            fairValueModels = listOf(
                FairValueModel("DCF (กระแสเงินสดคิดลด)", 115.00),
                FairValueModel("เทียบ P/E กลุ่มอิเล็กทรอนิกส์", 109.00)
            ),
            proTips = listOf(
                ProTip(true, "รับอานิสงส์ตรงจาก AI Data Center", "ความต้องการระบบจ่ายไฟและระบายความร้อนสำหรับเซิร์ฟเวอร์พุ่งสูง"),
                ProTip(false, "Valuation ตึงตัวมาก (P/E 84.5 เท่า)", "ราคาปัจจุบันสูงกว่ามูลค่าเหมาะสมจากโมเดลพื้นฐานราว 24%")
            ),
            financials = listOf(
                YearlyFinancial("2564", 84.3, 6.7, 73.0, 12.0, 8.5, 4.1),
                YearlyFinancial("2565", 118.6, 15.3, 94.0, 15.0, 14.2, 7.8),
                YearlyFinancial("2566", 146.4, 18.4, 108.0, 18.0, 21.0, 12.5),
                YearlyFinancial("2567", 168.9, 22.8, 124.0, 16.0, 26.4, 16.2)
            ),
            chartByRange = mapOf(
                ChartRange.D1 to listOf(144.0, 145.0, 144.5, 146.5, 147.0, 148.0, 148.5),
                ChartRange.W1 to listOf(138.0, 140.5, 142.0, 141.5, 145.0, 146.5, 148.5),
                ChartRange.M1 to listOf(124.0, 129.0, 134.0, 138.0, 142.0, 145.0, 148.5),
                ChartRange.Y1 to listOf(82.0, 76.0, 89.0, 105.0, 118.0, 136.0, 148.5),
                ChartRange.Y5 to listOf(38.0, 52.0, 78.0, 95.0, 88.0, 122.0, 148.5)
            )
        ),
        StockItem(
            symbol = "KBANK",
            nameTh = "บมจ. ธนาคารกสิกรไทย",
            sectorTh = "ธนาคารพาณิชย์",
            category = MarketCategory.SET,
            currencySymbol = "฿",
            price = 152.00,
            changePercent = 0.66,
            fairValue = 178.00,
            healthScore = 4.0f,
            peRatio = 7.6,
            pbRatio = 0.65,
            roePercent = 8.9,
            dividendYieldPercent = 5.26,
            marketCapTh = "3.60 แสนล้านบาท",
            debtToEquity = 0.0,
            summaryTh = "ธนาคารพาณิชย์ชั้นนำของไทย เด่นด้าน Digital Banking และสินเชื่อธุรกิจ มีปันผลสูง",
            healthBreakdown = HealthBreakdown(3.9f, 4.1f, 3.5f, 4.4f),
            fairValueModels = listOf(
                FairValueModel("Dividend Discount Model", 180.00),
                FairValueModel("เทียบ P/BV กลุ่มธนาคาร", 176.00)
            ),
            proTips = listOf(
                ProTip(true, "ซื้อขายที่ P/BV เพียง 0.65 เท่า", "ราคาหุ้นต่ำกว่ามูลค่าทางบัญชีมากและมี Upside ราว 17%"),
                ProTip(true, "เงินปันผลจูงใจระดับ 5.26%", "คาดการณ์เงินปันผลต่อหุ้นเติบโตตามคุณภาพสินทรัพย์ที่ดีขึ้น"),
                ProTip(false, "ต้องติดตามหนี้เสีย (NPL) กลุ่ม SME", "เศรษฐกิจในประเทศฟื้นตัวช้าอาจกดดันการตั้งสำรอง")
            ),
            financials = listOf(
                YearlyFinancial("2564", 164.0, 38.1, 4103.0, 0.0, 64.0, 64.0),
                YearlyFinancial("2565", 173.2, 35.8, 4246.0, 0.0, 58.0, 58.0),
                YearlyFinancial("2566", 192.7, 42.4, 4283.0, 0.0, 71.0, 71.0),
                YearlyFinancial("2567", 201.5, 48.2, 4340.0, 0.0, 78.0, 78.0)
            ),
            chartByRange = mapOf(
                ChartRange.D1 to listOf(151.0, 151.5, 151.0, 151.5, 152.0, 151.5, 152.0),
                ChartRange.W1 to listOf(149.5, 150.0, 150.5, 151.0, 151.0, 151.5, 152.0),
                ChartRange.M1 to listOf(146.0, 147.5, 149.0, 148.5, 150.5, 151.5, 152.0),
                ChartRange.Y1 to listOf(128.0, 132.0, 136.0, 141.0, 146.0, 149.0, 152.0),
                ChartRange.Y5 to listOf(115.0, 142.0, 148.0, 130.0, 126.0, 144.0, 152.0)
            )
        ),
        StockItem(
            symbol = "NVDA",
            nameTh = "เอ็นวิเดีย (NVIDIA Corp)",
            sectorTh = "เซมิคอนดักเตอร์และ AI",
            category = MarketCategory.US,
            currencySymbol = "$",
            price = 138.25,
            changePercent = 2.45,
            fairValue = 156.00,
            healthScore = 4.9f,
            peRatio = 52.4,
            pbRatio = 48.2,
            roePercent = 115.4,
            dividendYieldPercent = 0.03,
            marketCapTh = "3.39 ล้านล้านดอลลาร์",
            debtToEquity = 0.15,
            summaryTh = "ผู้นำชิปประมวลผล AI และ GPU ระดับโลก ครองส่วนแบ่งตลาด Data Center AI มากกว่า 80%",
            healthBreakdown = HealthBreakdown(5.0f, 5.0f, 5.0f, 4.7f),
            fairValueModels = listOf(
                FairValueModel("DCF (การเติบโต AI 5 ปี)", 160.00),
                FairValueModel("PEG Ratio เทียบกลุ่มชิป", 152.00)
            ),
            proTips = listOf(
                ProTip(true, "คะแนนสุขภาพการเงินเกือบเต็ม (4.9/5.0)", "อัตรากำไรสุทธิสูงกว่า 50% และมีเงินสดสุทธิมหาศาล"),
                ProTip(true, "การเติบโตของรายได้ระดับก้าวกระโดด", "ความต้องการชิป Blackwell และระบบนิเวศ CUDA ยังแข็งแกร่ง"),
                ProTip(false, "ความผันผวนของราคาสูง", "หากยอดสั่งซื้อ Cloud รายใหญ่ชะลอตัว ราคาหุ้นอาจปรับฐานแรง")
            ),
            financials = listOf(
                YearlyFinancial("2565", 26.9, 9.7, 44.1, 10.9, 9.1, 8.1),
                YearlyFinancial("2566", 27.0, 4.4, 41.2, 11.0, 5.6, 3.8),
                YearlyFinancial("2567", 60.9, 29.8, 65.7, 9.7, 28.1, 27.0),
                YearlyFinancial("2568*", 128.5, 68.4, 98.2, 8.5, 64.0, 61.5)
            ),
            chartByRange = mapOf(
                ChartRange.D1 to listOf(134.9, 135.8, 136.2, 137.0, 136.5, 137.9, 138.25),
                ChartRange.W1 to listOf(130.5, 132.0, 134.1, 133.5, 135.8, 137.0, 138.25),
                ChartRange.M1 to listOf(121.0, 125.5, 129.0, 131.5, 134.0, 136.2, 138.25),
                ChartRange.Y1 to listOf(48.5, 68.0, 88.0, 104.0, 118.0, 131.0, 138.25),
                ChartRange.Y5 to listOf(13.0, 22.0, 16.0, 45.0, 82.0, 120.0, 138.25)
            )
        ),
        StockItem(
            symbol = "AAPL",
            nameTh = "แอปเปิล (Apple Inc)",
            sectorTh = "เทคโนโลยีและอุปกรณ์อัจฉริยะ",
            category = MarketCategory.US,
            currencySymbol = "$",
            price = 234.50,
            changePercent = 0.85,
            fairValue = 228.00,
            healthScore = 4.6f,
            peRatio = 35.8,
            pbRatio = 54.0,
            roePercent = 148.0,
            dividendYieldPercent = 0.43,
            marketCapTh = "3.55 ล้านล้านดอลลาร์",
            debtToEquity = 1.45,
            summaryTh = "ผู้ผลิต iPhone, Mac และบริการ Apple Services ที่มีระบบนิเวศผู้ใช้ทั่วโลกแข็งแกร่งที่สุด",
            healthBreakdown = HealthBreakdown(4.9f, 4.8f, 4.0f, 4.6f),
            fairValueModels = listOf(
                FairValueModel("DCF (กระแสเงินสดคิดลด)", 225.00),
                FairValueModel("P/E เทียบ Big Tech", 231.00)
            ),
            proTips = listOf(
                ProTip(true, "รายได้จาก Services เติบโตต่อเนื่อง", "อัตรากำไรขั้นต้นของธุรกิจบริการสูงกว่าฮาร์ดแวร์อย่างชัดเจน"),
                ProTip(true, "ซื้อหุ้นคืนอย่างสม่ำเสมอ", "ช่วยหนุนกำไรต่อหุ้น (EPS) แม้ยอดขายฮาร์ดแวร์โตชะลอ"),
                ProTip(false, "ราคาซื้อขายใกล้เคียง/สูงกว่ามูลค่าเหมาะสมเล็กน้อย", "P/E 35.8 เท่า สูงกว่าค่าเฉลี่ย 5 ปีของบริษัทเอง")
            ),
            financials = listOf(
                YearlyFinancial("2564", 365.8, 94.7, 351.0, 124.7, 104.0, 93.0),
                YearlyFinancial("2565", 394.3, 99.8, 352.8, 120.1, 122.1, 111.4),
                YearlyFinancial("2566", 383.3, 97.0, 352.6, 111.1, 110.5, 99.6),
                YearlyFinancial("2567", 391.0, 101.8, 364.9, 106.6, 118.3, 108.8)
            ),
            chartByRange = mapOf(
                ChartRange.D1 to listOf(232.5, 233.0, 232.8, 233.6, 234.0, 234.2, 234.5),
                ChartRange.W1 to listOf(229.0, 230.5, 231.2, 232.0, 233.1, 233.8, 234.5),
                ChartRange.M1 to listOf(222.0, 224.5, 226.0, 228.5, 231.0, 233.0, 234.5),
                ChartRange.Y1 to listOf(188.0, 182.0, 195.0, 214.0, 222.0, 228.0, 234.5),
                ChartRange.Y5 to listOf(78.0, 128.0, 145.0, 175.0, 192.0, 218.0, 234.5)
            )
        ),
        StockItem(
            symbol = "MSFT",
            nameTh = "ไมโครซอฟท์ (Microsoft Corp)",
            sectorTh = "ซอฟต์แวร์และคลาวด์",
            category = MarketCategory.US,
            currencySymbol = "$",
            price = 422.80,
            changePercent = 1.18,
            fairValue = 478.00,
            healthScore = 4.8f,
            peRatio = 34.2,
            pbRatio = 11.4,
            roePercent = 36.8,
            dividendYieldPercent = 0.78,
            marketCapTh = "3.14 ล้านล้านดอลลาร์",
            debtToEquity = 0.28,
            summaryTh = "ผู้นำคลาวด์ Azure และซอฟต์แวร์องค์กรที่ผสาน AI (Copilot) เข้าสู่ทุกผลิตภัณฑ์",
            healthBreakdown = HealthBreakdown(4.9f, 4.9f, 4.6f, 4.8f),
            fairValueModels = listOf(
                FairValueModel("DCF (กระแสเงินสดคิดลด)", 485.00),
                FairValueModel("EV/Sales กลุ่ม Cloud", 471.00)
            ),
            proTips = listOf(
                ProTip(true, "Azure เติบโตเกิน 30% ต่อปี", "ได้แรงส่งจากบริการ AI Cloud ขององค์กรขนาดใหญ่"),
                ProTip(true, "งบดุลแข็งแกร่งมาก (AAA Rating)", "หนี้สินต่อทุนต่ำมากเพียง 0.28 เท่า")
            ),
            financials = listOf(
                YearlyFinancial("2564", 168.1, 61.3, 333.8, 58.1, 76.7, 56.1),
                YearlyFinancial("2565", 198.3, 72.7, 364.8, 49.8, 89.0, 65.1),
                YearlyFinancial("2566", 211.9, 72.4, 411.9, 47.2, 87.6, 59.5),
                YearlyFinancial("2567", 245.1, 88.1, 512.2, 44.9, 118.5, 74.1)
            ),
            chartByRange = mapOf(
                ChartRange.D1 to listOf(417.8, 419.0, 418.5, 420.2, 421.0, 422.1, 422.8),
                ChartRange.W1 to listOf(412.0, 414.5, 416.0, 415.2, 418.5, 420.8, 422.8),
                ChartRange.M1 to listOf(406.0, 410.0, 412.5, 415.0, 418.0, 420.5, 422.8),
                ChartRange.Y1 to listOf(372.0, 388.0, 405.0, 418.0, 410.0, 416.0, 422.8),
                ChartRange.Y5 to listOf(165.0, 235.0, 260.0, 335.0, 385.0, 410.0, 422.8)
            )
        ),
        StockItem(
            symbol = "BTC",
            nameTh = "บิตคอยน์ (Bitcoin)",
            sectorTh = "สินทรัพย์ดิจิทัล",
            category = MarketCategory.CRYPTO,
            currencySymbol = "$",
            price = 96420.00,
            changePercent = 2.35,
            fairValue = 108000.00,
            healthScore = 3.8f,
            peRatio = 0.0,
            pbRatio = 0.0,
            roePercent = 0.0,
            dividendYieldPercent = 0.0,
            marketCapTh = "1.91 ล้านล้านดอลลาร์",
            debtToEquity = 0.0,
            summaryTh = "คริปโตเคอร์เรนซีอันดับ 1 ของโลก มีจำนวนจำกัด 21 ล้านเหรียญ ได้แรงหนุนจาก Spot Bitcoin ETF",
            healthBreakdown = HealthBreakdown(3.5f, 4.2f, 4.5f, 3.0f),
            fairValueModels = listOf(
                FairValueModel("Stock-to-Flow & ETF Flow", 110000.00),
                FairValueModel("ต้นทุนการขุดเฉลี่ย + Premium", 106000.00)
            ),
            proTips = listOf(
                ProTip(true, "เงินทุนสถาบันไหลเข้าผ่าน Spot ETF", "ช่วยเพิ่มสภาพคล่องและความน่าเชื่อถือในฐานะทองคำดิจิทัล"),
                ProTip(false, "ความผันผวนสูงมาก", "ราคามีโอกาสปรับฐาน 15-30% ได้ตลอดเวลา ควรบริหารสัดส่วนพอร์ตให้เหมาะสม")
            ),
            financials = emptyList(),
            chartByRange = mapOf(
                ChartRange.D1 to listOf(94200.0, 94800.0, 95100.0, 94900.0, 95600.0, 96100.0, 96420.0),
                ChartRange.W1 to listOf(91500.0, 92400.0, 93800.0, 93100.0, 94900.0, 95800.0, 96420.0),
                ChartRange.M1 to listOf(72000.0, 78500.0, 84000.0, 89500.0, 91200.0, 94500.0, 96420.0),
                ChartRange.Y1 to listOf(38000.0, 46000.0, 65000.0, 62000.0, 68000.0, 88000.0, 96420.0),
                ChartRange.Y5 to listOf(9500.0, 32000.0, 48000.0, 21000.0, 42000.0, 74000.0, 96420.0)
            )
        )
    )

    val proPickStrategies = listOf(
        ProPickStrategy(
            id = "thai_dividend",
            titleTh = "หุ้นปันผลแกร่ง SET50",
            subtitleTh = "คัดหุ้นไทยพื้นฐานดี ปันผลเกิน 5% ต่อปี และราคาต่ำกว่ามูลค่าเหมาะสม",
            annualReturnPercent = 14.8,
            winRatePercent = 78,
            riskLevelTh = "ความเสี่ยงปานกลาง",
            stockSymbols = listOf("PTT", "KBANK", "ADVANC")
        ),
        ProPickStrategy(
            id = "us_ai_titans",
            titleTh = "ยักษ์ใหญ่ AI สหรัฐฯ",
            subtitleTh = "กลยุทธ์ AI คัดหุ้นเทคโนโลยีที่มีคะแนนสุขภาพการเงิน 4.5+ และเติบโตสูง",
            annualReturnPercent = 34.2,
            winRatePercent = 84,
            riskLevelTh = "ความเสี่ยงสูง",
            stockSymbols = listOf("NVDA", "MSFT", "AAPL")
        ),
        ProPickStrategy(
            id = "undervalued_gems",
            titleTh = "หุ้นคุณค่าราคาต่ำกว่ามูลค่า",
            subtitleTh = "ค้นหาหุ้นที่มี Upside จาก Fair Value มากกว่า 15% และกำไรฟื้นตัว",
            annualReturnPercent = 19.6,
            winRatePercent = 74,
            riskLevelTh = "ความเสี่ยงปานกลาง",
            stockSymbols = listOf("PTT", "CPALL", "KBANK", "MSFT")
        )
    )

    val newsArticles = listOf(
        NewsArticle(
            id = "n1",
            titleTh = "หุ้นไทยดีดตัวรับแรงซื้อกลุ่มพลังงานและธนาคาร ต่างชาติเริ่มชะลอการขาย",
            summaryTh = "ดัชนี SET ปรับตัวขึ้นทดสอบแนวต้าน 1,430 จุด นำโดย PTT และ KBANK หลังราคาน้ำมันดิบฟื้นตัวและคาดการณ์กำไรไตรมาส 4 เติบโตดี",
            sourceTh = "InvestingPro ไทย",
            timeAgoTh = "18 นาทีที่แล้ว",
            tagTh = "ตลาดหุ้นไทย",
            relatedSymbol = "PTT"
        ),
        NewsArticle(
            id = "n2",
            titleTh = "NVIDIA ส่งสัญญาณยอดสั่งซื้อชิป AI รุ่นใหม่ล้นถึงปีหน้า หนุนหุ้นเทคสหรัฐฯ พุ่ง",
            summaryTh = "ผู้บริหารยืนยันความต้องการโครงสร้างพื้นฐาน AI Data Center ยังอยู่ในระดับสูงมาก ดันอัตรากำไรขั้นต้นยืนเหนือ 73%",
            sourceTh = "ข่าวหุ้นโลก",
            timeAgoTh = "1 ชั่วโมงที่แล้ว",
            tagTh = "หุ้นสหรัฐฯ",
            relatedSymbol = "NVDA"
        ),
        NewsArticle(
            id = "n3",
            titleTh = "ADVANC ลุ้นกำไรปีนี้ทำนิวไฮ หลังรายได้ 5G และเน็ตบ้านโตเกินเป้า",
            summaryTh = "นักวิเคราะห์ปรับเพิ่มมูลค่าเหมาะสมของ ADVANC สะท้อนการแข่งขันด้านราคาที่ผ่อนคลายลงและการควบคุมต้นทุนที่มีประสิทธิภาพ",
            sourceTh = "บทวิเคราะห์ Pro",
            timeAgoTh = "3 ชั่วโมงที่แล้ว",
            tagTh = "หุ้นไทย",
            relatedSymbol = "ADVANC"
        ),
        NewsArticle(
            id = "n4",
            titleTh = "บิตคอยน์ยืนเหนือ 96,000 ดอลลาร์ เม็ดเงิน Spot ETF ไหลเข้าต่อเนื่อง",
            summaryTh = "นักลงทุนสถาบันยังคงเพิ่มสัดส่วนการถือครองสินทรัพย์ดิจิทัล ท่ามกลางความคาดหวังนโยบายการเงินที่เป็นมิตรมากขึ้น",
            sourceTh = "คริปโตอินไซต์",
            timeAgoTh = "5 ชั่วโมงที่แล้ว",
            tagTh = "คริปโต",
            relatedSymbol = "BTC"
        )
    )
}
