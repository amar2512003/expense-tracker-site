package com.amar.expensetracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.amar.expensetracker.data.BudgetPeriod
import com.amar.expensetracker.data.Category
import com.amar.expensetracker.data.Expense
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import kotlin.math.min

class MainActivity : ComponentActivity() {
    private val viewModel: ExpenseViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ExpenseTrackerTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = AppBackground) {
                    RootScreen(viewModel)
                }
            }
        }
    }
}

@Composable
fun RootScreen(viewModel: ExpenseViewModel) {
    var editingIncome by remember { mutableStateOf(!viewModel.hasIncomeSet()) }
    val monthlyIncome by viewModel.monthlyIncome.collectAsState()

    if (editingIncome) {
        IncomeSetupScreen(
            currentIncome = monthlyIncome.takeIf { it > 0 },
            onSave = { amount ->
                viewModel.saveIncome(amount)
                editingIncome = false
            }
        )
    } else {
        MainScreen(viewModel = viewModel, onEditIncome = { editingIncome = true })
    }
}

enum class AppTab(val label: String, val icon: ImageVector) {
    HOME("Home", Icons.Default.Home),
    BILLS("Bills", Icons.Default.ReceiptLong),
    REPORTS("Insights", Icons.Default.PieChart),
    SETTINGS("Settings", Icons.Default.Settings)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: ExpenseViewModel, onEditIncome: () -> Unit) {
    var currentTab by remember { mutableStateOf(AppTab.HOME) }
    var showAddExpense by remember { mutableStateOf(false) }
    val categories by viewModel.categories.collectAsState()

    Scaffold(
        containerColor = AppBackground,
        topBar = {
            if (currentTab == AppTab.HOME) HomeTopBar()
            else ScreenTopBar(currentTab.label)
        },
        bottomBar = {
            NavigationBar(containerColor = AppSurface, tonalElevation = 0.dp) {
                AppTab.values().forEach { tab ->
                    NavigationBarItem(
                        selected = tab == currentTab,
                        onClick = { currentTab = tab },
                        icon = { Icon(tab.icon, contentDescription = tab.label) },
                        label = { Text(tab.label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = AppPurple,
                            selectedTextColor = AppPurple,
                            indicatorColor = AppLavender,
                            unselectedIconColor = AppMuted,
                            unselectedTextColor = AppMuted
                        )
                    )
                }
            }
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            when (currentTab) {
                AppTab.HOME -> HomeTab(viewModel, onAddExpense = { showAddExpense = true })
                AppTab.BILLS -> BillsScreen(viewModel)
                AppTab.REPORTS -> ReportsScreen(viewModel)
                AppTab.SETTINGS -> SettingsScreen(viewModel, onEditIncome = onEditIncome)
            }
        }
    }

    if (showAddExpense) {
        AddExpenseSheet(
            categories = categories,
            onDismiss = { showAddExpense = false },
            onAdd = { title, amount, category ->
                viewModel.addExpense(title, amount, category)
                showAddExpense = false
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeTopBar() {
    val hour = remember { Calendar.getInstance().get(Calendar.HOUR_OF_DAY) }
    val greeting = when (hour) {
        in 5..11 -> "Good morning"
        in 12..17 -> "Good afternoon"
        else -> "Good evening"
    }
    TopAppBar(
        title = {
            Column {
                Text(greeting + " 👋", style = MaterialTheme.typography.titleLarge)
                Text("Here’s your money snapshot", style = MaterialTheme.typography.bodySmall, color = AppMuted)
            }
        },
        actions = {
            IconButton(onClick = {}) {
                Icon(Icons.Default.NotificationsNone, contentDescription = "Notifications")
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = AppBackground)
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ScreenTopBar(title: String) {
    TopAppBar(
        title = { Text(title, style = MaterialTheme.typography.titleLarge) },
        actions = {
            IconButton(onClick = {}) {
                Icon(Icons.Default.NotificationsNone, contentDescription = "Notifications")
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = AppBackground)
    )
}

@Composable
fun HomeTab(viewModel: ExpenseViewModel, onAddExpense: () -> Unit) {
    val expenses by viewModel.allExpenses.collectAsState()
    val categories by viewModel.categories.collectAsState()
    val effectiveBudget by viewModel.effectiveBudget.collectAsState()
    val periodSpent by viewModel.periodSpent.collectAsState()
    val budgetPeriod by viewModel.budgetPeriod.collectAsState()
    val savingsGoalPercent by viewModel.savingsGoalPercent.collectAsState()
    val rolloverEnabled by viewModel.rolloverEnabled.collectAsState()
    val rolloverBalance by viewModel.rolloverBalance.collectAsState()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            BudgetSummaryCard(
                budget = effectiveBudget,
                spent = periodSpent,
                period = budgetPeriod,
                savingsGoalPercent = savingsGoalPercent,
                rolloverEnabled = rolloverEnabled,
                rolloverBalance = rolloverBalance
            )
        }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                SectionHeading("Quick actions")
                QuickAddCard(onClick = onAddExpense)
            }
        }
        item {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                SectionHeading("Recent transactions", modifier = Modifier.weight(1f))
                Text("Latest activity", style = MaterialTheme.typography.labelMedium, color = AppPurple)
            }
        }
        if (expenses.isEmpty()) {
            item { EmptyTransactions(onAddExpense) }
        } else {
            items(expenses.take(20), key = { it.id }) { item ->
                val category = categories.firstOrNull { it.name == item.category }
                ExpenseRow(item = item, icon = category?.icon ?: "🏷️", onDelete = { viewModel.deleteExpense(item) })
            }
        }
    }
}

@Composable
fun BudgetSummaryCard(
    budget: Double,
    spent: Double,
    period: BudgetPeriod,
    savingsGoalPercent: Float,
    rolloverEnabled: Boolean,
    rolloverBalance: Double
) {
    val remaining = budget - spent
    val progressFraction = if (budget > 0) min((spent / budget).toFloat(), 1f) else 0f
    val periodLabel = when (period) {
        BudgetPeriod.WEEKLY -> "Weekly budget"
        BudgetPeriod.MONTHLY -> "Monthly budget"
        BudgetPeriod.ZERO_BASED -> "Zero-based budget"
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.linearGradient(listOf(AppPurple, Color(0xFF8A65E8), AppPurpleDark)))
                .padding(20.dp)
        ) {
            Column(modifier = Modifier.padding(end = 105.dp)) {
                Text(periodLabel.replaceFirstChar { it.uppercase() }, color = Color.White.copy(alpha = .8f), style = MaterialTheme.typography.bodySmall)
                Spacer(Modifier.height(6.dp))
                Text(formatMoney(budget), color = Color.White, style = MaterialTheme.typography.headlineSmall)
                if (rolloverEnabled && rolloverBalance != 0.0) {
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = if (rolloverBalance > 0) "+${formatMoney(rolloverBalance)} rolled over" else "${formatMoney(rolloverBalance)} carried over",
                        color = Color.White.copy(alpha = .8f),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                Spacer(Modifier.height(24.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    BudgetAmountLabel("Spent", formatMoney(spent))
                    BudgetAmountLabel("Left", formatMoney(remaining), Alignment.End)
                }
            }
            Column(
                modifier = Modifier.align(Alignment.TopEnd),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.size(86.dp)) {
                    CircularProgressIndicator(
                        progress = { progressFraction },
                        modifier = Modifier.fillMaxSize(),
                        color = Color.White,
                        trackColor = Color.White.copy(alpha = .22f),
                        strokeWidth = 8.dp
                    )
                    Text(
                        "${(progressFraction * 100).toInt()}%",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(Modifier.height(8.dp))
                Text("${savingsGoalPercent.toInt()}% goal", color = Color.White.copy(alpha = .8f), style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
private fun BudgetAmountLabel(label: String, amount: String, alignment: Alignment.Horizontal = Alignment.Start) {
    Column(horizontalAlignment = alignment) {
        Text(label, color = Color.White.copy(alpha = .72f), style = MaterialTheme.typography.bodySmall)
        Text(amount, color = Color.White, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun QuickAddCard(onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = AppLavender),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 15.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Add, contentDescription = null, tint = AppPurple)
            Spacer(Modifier.width(8.dp))
            Text("Add expense", color = AppPurple, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun EmptyTransactions(onAddExpense: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = AppSurface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("✨", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(8.dp))
            Text("Nothing to show yet", fontWeight = FontWeight.SemiBold)
            Text("Your latest spending will appear here.", color = AppMuted, style = MaterialTheme.typography.bodySmall)
            Spacer(Modifier.height(12.dp))
            Button(onClick = onAddExpense, shape = RoundedCornerShape(12.dp)) { Text("Add your first expense") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddExpenseSheet(
    categories: List<Category>,
    onDismiss: () -> Unit,
    onAdd: (String, Double, String) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf<Category?>(null) }
    val focusManager = LocalFocusManager.current

    LaunchedEffect(categories) {
        if (selectedCategory == null && categories.isNotEmpty()) selectedCategory = categories.first()
    }
    val canAdd = title.isNotBlank() && (amount.toDoubleOrNull() ?: 0.0) > 0 && selectedCategory != null

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = AppBackground,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().imePadding().padding(horizontal = 20.dp).padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text("Add expense", style = MaterialTheme.typography.titleLarge)
            Column {
                Text("Amount", style = MaterialTheme.typography.labelLarge, color = AppMuted)
                OutlinedTextField(
                    value = amount,
                    onValueChange = { amount = it.filter { character -> character.isDigit() || character == '.' } },
                    prefix = { Text("₹", style = MaterialTheme.typography.headlineSmall) },
                    placeholder = { Text("0") },
                    textStyle = MaterialTheme.typography.headlineSmall,
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal, imeAction = ImeAction.Next),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Category", style = MaterialTheme.typography.labelLarge, color = AppMuted)
                if (categories.isEmpty()) {
                    Text("Add a category from Settings first.", color = AppDanger, style = MaterialTheme.typography.bodySmall)
                } else {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(categories, key = { it.id }) { category ->
                            FilterChip(
                                selected = category == selectedCategory,
                                onClick = { selectedCategory = category },
                                label = { Text("${category.icon} ${category.name}") },
                                shape = RoundedCornerShape(12.dp),
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = AppLavender,
                                    selectedLabelColor = AppPurple
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = category == selectedCategory,
                                    borderColor = AppLine,
                                    selectedBorderColor = AppPurple
                                )
                            )
                        }
                    }
                }
            }
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Note") },
                placeholder = { Text("What was this expense for?") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = {
                    if (canAdd) {
                        onAdd(title.trim(), amount.toDouble(), selectedCategory!!.name)
                        focusManager.clearFocus()
                    }
                }),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            )
            Text("Saved with today’s date", style = MaterialTheme.typography.bodySmall, color = AppMuted)
            Button(
                onClick = { onAdd(title.trim(), amount.toDouble(), selectedCategory!!.name) },
                enabled = canAdd,
                modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AppPurple)
            ) { Text("Add expense") }
        }
    }
}

@Composable
fun ExpenseRow(item: Expense, icon: String, onDelete: () -> Unit) {
    val dateStr = remember(item.date) {
        SimpleDateFormat("dd MMM · hh:mm a", Locale.getDefault()).format(Date(item.date))
    }
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = AppSurface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 12.dp, end = 6.dp, top = 10.dp, bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(43.dp).clip(CircleShape).background(categoryColor(item.category)),
                contentAlignment = Alignment.Center
            ) { Text(icon) }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(item.title, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text("${item.category} · $dateStr", style = MaterialTheme.typography.bodySmall, color = AppMuted, maxLines = 1)
            }
            Text("−${formatMoney(item.amount)}", color = AppDanger, fontWeight = FontWeight.Bold)
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.DeleteOutline, contentDescription = "Delete ${item.title}", tint = AppMuted)
            }
        }
    }
}

@Composable
fun SectionHeading(text: String, modifier: Modifier = Modifier) {
    Text(text, modifier = modifier, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
}

fun formatMoney(amount: Double): String {
    val prefix = if (amount < 0) "−₹" else "₹"
    return prefix + String.format(Locale("en", "IN"), "%,.0f", kotlin.math.abs(amount))
}
