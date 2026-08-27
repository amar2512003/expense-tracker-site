package com.amar.expensetracker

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
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.amar.expensetracker.data.Bill
import androidx.compose.ui.graphics.Color
import java.util.Calendar

/** Recurring bills, ordered by the closest due date. */
@Composable
fun BillsScreen(viewModel: ExpenseViewModel) {
    val bills by viewModel.bills.collectAsState()
    var showAddBill by remember { mutableStateOf(false) }
    val today = remember { Calendar.getInstance().get(Calendar.DAY_OF_MONTH) }
    fun daysUntil(due: Int): Int = if (due >= today) due - today else due + 30 - today
    val sortedBills = remember(bills, today) { bills.sortedBy { daysUntil(it.dueDay) } }
    val dueThisMonth = bills.sumOf { it.amount }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text("Stay ahead of every due date", style = MaterialTheme.typography.bodyMedium, color = AppMuted)
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                BillSummaryCard(
                    value = bills.size.toString(),
                    label = "Active bills",
                    tint = AppLavender,
                    modifier = Modifier.weight(1f)
                )
                BillSummaryCard(
                    value = formatMoney(dueThisMonth),
                    label = "Due each month",
                    tint = Color(0xFFE7F7EE),
                    modifier = Modifier.weight(1f)
                )
            }
        }
        item {
            Button(
                onClick = { showAddBill = true },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AppPurple)
            ) {
                Icon(Icons.Default.Add, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text("Add a bill")
            }
        }
        item { SectionHeading(if (bills.isEmpty()) "Your bills" else "Upcoming bills") }
        if (sortedBills.isEmpty()) {
            item { BillsEmptyState(onAdd = { showAddBill = true }) }
        } else {
            items(sortedBills, key = { it.id }) { bill ->
                BillRow(bill = bill, daysUntil = daysUntil(bill.dueDay), onDelete = { viewModel.deleteBill(bill) })
            }
        }
    }

    if (showAddBill) {
        AddBillSheet(
            onDismiss = { showAddBill = false },
            onAdd = { title, amount, day ->
                viewModel.addBill(title, amount, day, "Bills")
                showAddBill = false
            }
        )
    }
}

@Composable
private fun BillSummaryCard(value: String, label: String, tint: androidx.compose.ui.graphics.Color, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = tint),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(value, style = MaterialTheme.typography.titleLarge, color = if (tint == AppLavender) AppPurple else AppSuccess)
            Spacer(Modifier.height(3.dp))
            Text(label, style = MaterialTheme.typography.bodySmall, color = AppMuted)
        }
    }
}

@Composable
private fun BillRow(bill: Bill, daysUntil: Int, onDelete: () -> Unit) {
    val urgent = daysUntil <= 3
    val dueText = when (daysUntil) {
        0 -> "Due today"
        1 -> "Due tomorrow"
        else -> "Due in $daysUntil days"
    }
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = AppSurface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 12.dp, end = 6.dp, top = 11.dp, bottom = 11.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(44.dp).clip(CircleShape).background(billColor(bill.title)),
                contentAlignment = Alignment.Center
            ) { Text(billEmoji(bill.title)) }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(bill.title, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text("Due on the ${bill.dueDay}${ordinalSuffix(bill.dueDay)}", color = AppMuted, style = MaterialTheme.typography.bodySmall)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(formatMoney(bill.amount), fontWeight = FontWeight.Bold)
                Text(dueText, color = if (urgent) AppDanger else AppPurple, style = MaterialTheme.typography.bodySmall)
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.DeleteOutline, contentDescription = "Delete ${bill.title}", tint = AppMuted)
            }
        }
    }
}

@Composable
private fun BillsEmptyState(onAdd: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = AppSurface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(28.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("🗓️", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(8.dp))
            Text("No recurring bills yet", fontWeight = FontWeight.SemiBold)
            Text("Add rent, subscriptions, and utilities so you never miss a date.", color = AppMuted, style = MaterialTheme.typography.bodySmall)
            Spacer(Modifier.height(14.dp))
            Button(onClick = onAdd, shape = RoundedCornerShape(12.dp)) { Text("Add a bill") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddBillSheet(onDismiss: () -> Unit, onAdd: (String, Double, Int) -> Unit) {
    var title by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var dueDay by remember { mutableStateOf("") }
    val day = dueDay.toIntOrNull()
    val valid = title.isNotBlank() && (amount.toDoubleOrNull() ?: 0.0) > 0 && day in 1..31

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = AppBackground,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().imePadding().padding(horizontal = 20.dp).padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text("Add a recurring bill", style = MaterialTheme.typography.titleLarge)
            Text("We’ll keep it at the top as its due date gets closer.", color = AppMuted, style = MaterialTheme.typography.bodySmall)
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Bill name") },
                placeholder = { Text("e.g. Internet, Netflix, Rent") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            )
            OutlinedTextField(
                value = amount,
                onValueChange = { amount = it.filter { char -> char.isDigit() || char == '.' } },
                label = { Text("Monthly amount") },
                prefix = { Text("₹") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal, imeAction = ImeAction.Next),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            )
            OutlinedTextField(
                value = dueDay,
                onValueChange = { dueDay = it.filter(Char::isDigit).take(2) },
                label = { Text("Day of the month") },
                placeholder = { Text("1–31") },
                supportingText = { Text("The bill repeats on this date each month.") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = { if (valid) onAdd(title.trim(), amount.toDouble(), day!!) }),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            )
            Button(
                onClick = { onAdd(title.trim(), amount.toDouble(), day!!) },
                enabled = valid,
                modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(16.dp)
            ) { Text("Save bill") }
        }
    }
}

private fun billEmoji(title: String): String = when {
    title.contains("netflix", true) -> "🎬"
    title.contains("internet", true) || title.contains("wifi", true) -> "📶"
    title.contains("electric", true) || title.contains("power", true) -> "💡"
    title.contains("rent", true) || title.contains("home", true) -> "🏠"
    title.contains("phone", true) || title.contains("mobile", true) -> "📱"
    else -> "🧾"
}

private fun billColor(title: String): androidx.compose.ui.graphics.Color = when (billEmoji(title)) {
    "🎬" -> Color(0xFFFFE7EA)
    "📶" -> Color(0xFFE8F2FF)
    "💡" -> Color(0xFFFFF5D9)
    "🏠" -> Color(0xFFE9F7EC)
    else -> AppLavender
}

private fun ordinalSuffix(day: Int): String = when {
    day % 100 in 11..13 -> "th"
    day % 10 == 1 -> "st"
    day % 10 == 2 -> "nd"
    day % 10 == 3 -> "rd"
    else -> "th"
}
