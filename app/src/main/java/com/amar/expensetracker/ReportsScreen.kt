package com.amar.expensetracker

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlin.math.max

private val chartColors = listOf(
    AppPurple, Color(0xFFFF5C55), Color(0xFF45AFF2), Color(0xFF35B779),
    Color(0xFFF6A21A), Color(0xFFCD70E8), Color(0xFF26B9C9), Color(0xFF987561)
)

private enum class InsightRange(val label: String) { WEEK("Week"), MONTH("Month"), ALL("All") }

@Composable
fun ReportsScreen(viewModel: ExpenseViewModel) {
    val expenses by viewModel.allExpenses.collectAsState()
    var range by remember { mutableStateOf(InsightRange.MONTH) }
    val now = System.currentTimeMillis()
    val cutoff = when (range) {
        InsightRange.WEEK -> now - 7L * 24 * 60 * 60 * 1000
        InsightRange.MONTH -> now - 30L * 24 * 60 * 60 * 1000
        InsightRange.ALL -> 0L
    }
    val byCategory = remember(expenses, cutoff) {
        expenses.asSequence()
            .filter { it.date >= cutoff }
            .groupBy { it.category }
            .mapValues { (_, list) -> list.sumOf { it.amount } }
            .entries
            .sortedByDescending { it.value }
    }
    val total = byCategory.sumOf { it.value }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Your spending, clearly", style = MaterialTheme.typography.bodyMedium, color = AppMuted)
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    InsightRange.values().forEachIndexed { index, option ->
                        SegmentedButton(
                            selected = range == option,
                            onClick = { range = option },
                            shape = SegmentedButtonDefaults.itemShape(index = index, count = InsightRange.values().size),
                            label = { Text(option.label) },
                            colors = SegmentedButtonDefaults.colors(
                                activeContainerColor = AppPurple,
                                activeContentColor = Color.White,
                                inactiveContainerColor = AppSurface,
                                inactiveContentColor = AppMuted
                            )
                        )
                    }
                }
            }
        }

        if (byCategory.isEmpty()) {
            item { InsightsEmptyState(range) }
        } else {
            item { SpendingDonut(total, byCategory.map { it.value }) }
            item {
                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    SectionHeading("Category breakdown")
                    Text("Where your money went", color = AppMuted, style = MaterialTheme.typography.bodySmall)
                }
            }
            itemsIndexed(byCategory) { index, entry ->
                CategorySpendRow(
                    name = entry.key,
                    amount = entry.value,
                    total = total,
                    color = chartColors[index % chartColors.size]
                )
            }
        }
    }
}

@Composable
private fun SpendingDonut(total: Double, amounts: List<Double>) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = AppSurface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Total spent", style = MaterialTheme.typography.labelLarge, color = AppMuted)
            Spacer(Modifier.height(4.dp))
            Text(formatMoney(total), style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(12.dp))
            Box(modifier = Modifier.size(205.dp), contentAlignment = Alignment.Center) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val stroke = 30.dp.toPx()
                    drawCircle(color = AppLine, style = Stroke(width = stroke))
                    var startAngle = -90f
                    amounts.forEachIndexed { index, amount ->
                        val sweep = max(0f, (amount / total * 360).toFloat() - 2.5f)
                        drawArc(
                            color = chartColors[index % chartColors.size],
                            startAngle = startAngle + 1.25f,
                            sweepAngle = sweep,
                            useCenter = false,
                            style = Stroke(width = stroke, cap = StrokeCap.Butt)
                        )
                        startAngle += (amount / total * 360).toFloat()
                    }
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("${amounts.size}", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
                    Text("categories", color = AppMuted, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
private fun CategorySpendRow(name: String, amount: Double, total: Double, color: Color) {
    val percentage = if (total > 0) (amount / total).toFloat() else 0f
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = AppSurface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Box(modifier = Modifier.size(10.dp).background(color, CircleShape))
                Spacer(Modifier.width(9.dp))
                Text(name, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                Text(formatMoney(amount), fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.width(8.dp))
                Text("${(percentage * 100).toInt()}%", color = AppMuted, style = MaterialTheme.typography.bodySmall)
            }
            LinearProgressIndicator(
                progress = { percentage },
                modifier = Modifier.fillMaxWidth().height(6.dp),
                color = color,
                trackColor = AppLine,
                strokeCap = StrokeCap.Round
            )
        }
    }
}

@Composable
private fun InsightsEmptyState(range: InsightRange) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = AppSurface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(28.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("📊", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(10.dp))
            Text("No spending data yet", fontWeight = FontWeight.SemiBold)
            Text(
                "Expenses from this ${range.label.lowercase()} will appear here.",
                style = MaterialTheme.typography.bodySmall,
                color = AppMuted
            )
        }
    }
}
