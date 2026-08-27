package com.amar.expensetracker

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.amar.expensetracker.data.Bill
import com.amar.expensetracker.data.BillRepository
import com.amar.expensetracker.data.BudgetPeriod
import com.amar.expensetracker.data.Category
import com.amar.expensetracker.data.CategoryRepository
import com.amar.expensetracker.data.Expense
import com.amar.expensetracker.data.ExpenseDatabase
import com.amar.expensetracker.data.ExpenseRepository
import com.amar.expensetracker.data.UserPrefs
import com.amar.expensetracker.data.periodStartMillis
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ExpenseViewModel(application: Application) : AndroidViewModel(application) {

    private val expenseRepo: ExpenseRepository
    private val categoryRepo: CategoryRepository
    private val billRepo: BillRepository
    private val userPrefs = UserPrefs(application)

    val allExpenses: StateFlow<List<Expense>>
    val totalSpent: StateFlow<Double>
    val categories: StateFlow<List<Category>>
    val bills: StateFlow<List<Bill>>

    private val _monthlyIncome = MutableStateFlow(userPrefs.getIncome())
    val monthlyIncome: StateFlow<Double> = _monthlyIncome

    private val _savingsGoalPercent = MutableStateFlow(userPrefs.getSavingsGoalPercent())
    val savingsGoalPercent: StateFlow<Float> = _savingsGoalPercent

    private val _budgetPeriod = MutableStateFlow(userPrefs.getBudgetPeriod())
    val budgetPeriod: StateFlow<BudgetPeriod> = _budgetPeriod

    private val _budgetAmount = MutableStateFlow(userPrefs.getBudgetAmount())
    val budgetAmount: StateFlow<Double> = _budgetAmount

    private val _rolloverEnabled = MutableStateFlow(userPrefs.isRolloverEnabled())
    val rolloverEnabled: StateFlow<Boolean> = _rolloverEnabled

    private val _rolloverBalance = MutableStateFlow(userPrefs.getRolloverBalance())
    val rolloverBalance: StateFlow<Double> = _rolloverBalance

    private val _periodAnchor = MutableStateFlow(userPrefs.getPeriodAnchor())

    /** Base budget for the current period, before rollover: custom amount if set, else income. */
    val baseBudget: StateFlow<Double>
    /** Amount spent since the current period started. */
    val periodSpent: StateFlow<Double>
    /** What's actually available this period: baseBudget (+ rollover, if enabled). */
    val effectiveBudget: StateFlow<Double>

    init {
        val db = ExpenseDatabase.getDatabase(application)
        expenseRepo = ExpenseRepository(db.expenseDao())
        categoryRepo = CategoryRepository(db.categoryDao())
        billRepo = BillRepository(db.billDao())

        allExpenses = expenseRepo.allExpenses.stateIn(
            viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
        )
        totalSpent = allExpenses.map { list -> list.sumOf { it.amount } }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

        categories = categoryRepo.allCategories.stateIn(
            viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
        )
        bills = billRepo.allBills.stateIn(
            viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
        )

        baseBudget = combine(_budgetAmount, _monthlyIncome) { amount, income ->
            if (amount > 0) amount else income
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

        periodSpent = combine(allExpenses, _periodAnchor) { list, anchor ->
            list.filter { it.date >= anchor }.sumOf { it.amount }
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

        effectiveBudget = combine(baseBudget, _rolloverBalance, _rolloverEnabled) { base, rollover, enabled ->
            if (enabled) base + rollover else base
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

        checkAndRollPeriod()
    }

    /** Runs once per launch: if a new week/month has started since last open, carries leftover budget forward. */
    private fun checkAndRollPeriod() {
        viewModelScope.launch {
            val period = userPrefs.getBudgetPeriod()
            val newAnchor = periodStartMillis(period)
            val storedAnchor = userPrefs.getPeriodAnchor()

            if (storedAnchor == 0L) {
                userPrefs.setPeriodAnchor(newAnchor)
                _periodAnchor.value = newAnchor
                return@launch
            }
            if (newAnchor > storedAnchor) {
                if (userPrefs.isRolloverEnabled()) {
                    val list = expenseRepo.allExpenses.first()
                    val oldSpent = list.filter { it.date in storedAnchor until newAnchor }.sumOf { it.amount }
                    val oldBudget = if (userPrefs.getBudgetAmount() > 0) userPrefs.getBudgetAmount() else userPrefs.getIncome()
                    val leftover = oldBudget - oldSpent
                    val newBalance = userPrefs.getRolloverBalance() + leftover
                    userPrefs.setRolloverBalance(newBalance)
                    _rolloverBalance.value = newBalance
                }
                userPrefs.setPeriodAnchor(newAnchor)
                _periodAnchor.value = newAnchor
            }
        }
    }

    fun hasIncomeSet(): Boolean = userPrefs.hasIncome()

    fun saveIncome(amount: Double) {
        userPrefs.setIncome(amount)
        _monthlyIncome.value = amount
    }

    fun saveSavingsGoalPercent(percent: Float) {
        userPrefs.setSavingsGoalPercent(percent)
        _savingsGoalPercent.value = percent
    }

    fun saveBudgetSettings(period: BudgetPeriod, amount: Double, rollover: Boolean) {
        userPrefs.setBudgetPeriod(period)
        userPrefs.setBudgetAmount(amount)
        userPrefs.setRolloverEnabled(rollover)
        // Reset anchor/rollover on a settings change so nothing stale carries across a redefinition.
        val newAnchor = periodStartMillis(period)
        userPrefs.setPeriodAnchor(newAnchor)
        userPrefs.setRolloverBalance(0.0)

        _budgetPeriod.value = period
        _budgetAmount.value = amount
        _rolloverEnabled.value = rollover
        _periodAnchor.value = newAnchor
        _rolloverBalance.value = 0.0
    }

    fun addExpense(title: String, amount: Double, category: String) {
        viewModelScope.launch {
            expenseRepo.insert(Expense(title = title, amount = amount, category = category, isIncome = false))
        }
    }

    fun deleteExpense(expense: Expense) {
        viewModelScope.launch { expenseRepo.delete(expense) }
    }

    fun addCategory(name: String, icon: String) {
        viewModelScope.launch { categoryRepo.insert(Category(name = name, icon = icon)) }
    }

    fun renameCategory(category: Category, newName: String, newIcon: String) {
        viewModelScope.launch { categoryRepo.update(category.copy(name = newName, icon = newIcon)) }
    }

    fun deleteCategory(category: Category) {
        viewModelScope.launch { categoryRepo.delete(category) }
    }

    fun addBill(title: String, amount: Double, dueDay: Int, category: String) {
        viewModelScope.launch { billRepo.insert(Bill(title = title, amount = amount, dueDay = dueDay, category = category)) }
    }

    fun deleteBill(bill: Bill) {
        viewModelScope.launch { billRepo.delete(bill) }
    }
}
