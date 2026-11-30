package com.investingpro.th.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// โทนสีหลักสไตล์ InvestingPro
val ProGold = Color(0xFFF5B800)
val ProGoldSoft = Color(0xFFFFD54F)
val ProGreen = Color(0xFF00C853)
val ProGreenBg = Color(0x1F00C853)
val ProRed = Color(0xFFFF4D4F)
val ProRedBg = Color(0x1FFF4D4F)
val ProOrange = Color(0xFFFF9800)
val ProBlue = Color(0xFF2979FF)

// โหมดมืด (ค่าเริ่มต้นแบบ InvestingPro)
val DarkBg = Color(0xFF0B111B)
val DarkSurface = Color(0xFF131C2B)
val DarkSurfaceVariant = Color(0xFF1B273A)
val DarkBorder = Color(0xFF27354D)
val DarkTextPrimary = Color(0xFFF1F5F9)
val DarkTextSecondary = Color(0xFF94A3B8)

// โหมดสว่าง
val LightBg = Color(0xFFF5F7FA)
val LightSurface = Color(0xFFFFFFFF)
val LightSurfaceVariant = Color(0xFFEAF0F6)
val LightTextPrimary = Color(0xFF0F172A)
val LightTextSecondary = Color(0xFF475569)

private val DarkColorScheme = darkColorScheme(
    primary = ProGold,
    onPrimary = Color(0xFF1A1400),
    secondary = ProBlue,
    onSecondary = Color.White,
    background = DarkBg,
    onBackground = DarkTextPrimary,
    surface = DarkSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkTextSecondary,
    outline = DarkBorder,
    error = ProRed
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFFD49B00),
    onPrimary = Color.White,
    secondary = ProBlue,
    onSecondary = Color.White,
    background = LightBg,
    onBackground = LightTextPrimary,
    surface = LightSurface,
    onSurface = LightTextPrimary,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightTextSecondary,
    outline = Color(0xFFCBD5E1),
    error = ProRed
)

@Composable
fun InvestingProTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
