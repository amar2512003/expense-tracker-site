package com.amar.expensetracker

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val AppPurple = Color(0xFF6141C8)
val AppPurpleDark = Color(0xFF3F258F)
val AppLavender = Color(0xFFF1EDFF)
val AppBackground = Color(0xFFFFFBFF)
val AppSurface = Color(0xFFFFFFFF)
val AppInk = Color(0xFF1C1B20)
val AppMuted = Color(0xFF706D78)
val AppDanger = Color(0xFFE84242)
val AppSuccess = Color(0xFF198754)
val AppLine = Color(0xFFE8E2EC)

private val ExpenseColors = lightColorScheme(
    primary = AppPurple,
    onPrimary = Color.White,
    primaryContainer = AppLavender,
    onPrimaryContainer = AppPurpleDark,
    secondary = Color(0xFF8B6BE8),
    background = AppBackground,
    onBackground = AppInk,
    surface = AppSurface,
    onSurface = AppInk,
    surfaceVariant = Color(0xFFF6F1F8),
    onSurfaceVariant = AppMuted,
    outline = AppLine,
    error = AppDanger
)

private val ExpenseTypography = Typography(
    headlineSmall = TextStyle(fontWeight = FontWeight.Bold, fontSize = 25.sp, letterSpacing = (-0.5).sp),
    titleLarge = TextStyle(fontWeight = FontWeight.Bold, fontSize = 21.sp, letterSpacing = (-0.3).sp),
    titleMedium = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 16.sp),
    bodyLarge = TextStyle(fontSize = 16.sp),
    bodyMedium = TextStyle(fontSize = 14.sp),
    labelLarge = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
)

@Composable
fun ExpenseTrackerTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ExpenseColors,
        typography = ExpenseTypography,
        content = content
    )
}

fun categoryColor(category: String): Color = when (category.lowercase()) {
    "food", "dining" -> Color(0xFFFFEEE8)
    "transport", "travel", "train" -> Color(0xFFE8F3FF)
    "shopping" -> Color(0xFFFFEAF4)
    "bills", "electricity", "utilities" -> Color(0xFFFFF5D9)
    "health" -> Color(0xFFE4F7EC)
    else -> AppLavender
}
