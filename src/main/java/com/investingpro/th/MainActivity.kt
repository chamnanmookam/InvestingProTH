package com.investingpro.th

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.investingpro.th.model.StockItem
import com.investingpro.th.ui.screens.*
import com.investingpro.th.ui.theme.InvestingProTheme

private enum class MainTab(val labelTh: String, val icon: ImageVector) {
    MARKET("ตลาดหุ้น", Icons.Default.ShowChart),
    WATCHLIST("เฝ้าดู", Icons.Default.Bookmark),
    PROPICKS("ProPicks", Icons.Default.AutoAwesome),
    NEWS("ข่าวสาร", Icons.Default.Newspaper),
    SETTINGS("ตั้งค่า", Icons.Default.Settings)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var isDarkTheme by remember { mutableStateOf(true) }
            var currentTab by remember { mutableStateOf(MainTab.MARKET) }
            var selectedStock by remember { mutableStateOf<StockItem?>(null) }
            var watchlistSymbols by remember {
                mutableStateOf(setOf("PTT", "ADVANC", "NVDA", "MSFT"))
            }

            fun toggleWatchlist(symbol: String) {
                watchlistSymbols = if (watchlistSymbols.contains(symbol)) {
                    watchlistSymbols - symbol
                } else {
                    watchlistSymbols + symbol
                }
            }

            InvestingProTheme(darkTheme = isDarkTheme) {
                val stock = selectedStock
                if (stock != null) {
                    StockDetailScreen(
                        stock = stock,
                        isInWatchlist = watchlistSymbols.contains(stock.symbol),
                        onToggleWatchlist = { toggleWatchlist(stock.symbol) },
                        onBack = { selectedStock = null }
                    )
                } else {
                    Scaffold(
                        bottomBar = {
                            NavigationBar {
                                MainTab.entries.forEach { tab ->
                                    NavigationBarItem(
                                        selected = currentTab == tab,
                                        onClick = { currentTab = tab },
                                        icon = { Icon(tab.icon, contentDescription = tab.labelTh) },
                                        label = { Text(tab.labelTh) }
                                    )
                                }
                            }
                        }
                    ) { innerPadding ->
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                        ) {
                            when (currentTab) {
                                MainTab.MARKET -> MarketScreen(
                                    watchlistSymbols = watchlistSymbols,
                                    onToggleWatchlist = ::toggleWatchlist,
                                    onStockClick = { selectedStock = it }
                                )
                                MainTab.WATCHLIST -> WatchlistScreen(
                                    watchlistSymbols = watchlistSymbols,
                                    onToggleWatchlist = ::toggleWatchlist,
                                    onStockClick = { selectedStock = it }
                                )
                                MainTab.PROPICKS -> ProPicksScreen(
                                    watchlistSymbols = watchlistSymbols,
                                    onToggleWatchlist = ::toggleWatchlist,
                                    onStockClick = { selectedStock = it }
                                )
                                MainTab.NEWS -> NewsScreen(
                                    onStockClick = { selectedStock = it }
                                )
                                MainTab.SETTINGS -> SettingsScreen(
                                    isDarkTheme = isDarkTheme,
                                    onToggleTheme = { isDarkTheme = it }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
