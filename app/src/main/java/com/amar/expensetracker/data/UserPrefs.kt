package com.amar.expensetracker.data

import android.content.Context

/**
 * Persists user settings that aren't transactions: income, savings goal %,
 * budget period/amount, and rollover bookkeeping.
 */
class UserPrefs(context: Context) {
    private val prefs = context.getSharedPreferences("expense_tracker_prefs", Context.MODE_PRIVATE)

    fun hasIncome(): Boolean = prefs.contains(KEY_INCOME)
    fun getIncome(): Double = prefs.getFloat(KEY_INCOME, 0f).toDouble()
    fun setIncome(amount: Double) { prefs.edit().putFloat(KEY_INCOME, amount.toFloat()).apply() }

    fun getSavingsGoalPercent(): Float = prefs.getFloat(KEY_SAVINGS_PERCENT, 10f)
    fun setSavingsGoalPercent(percent: Float) { prefs.edit().putFloat(KEY_SAVINGS_PERCENT, percent).apply() }

    fun getBudgetPeriod(): BudgetPeriod =
        BudgetPeriod.valueOf(prefs.getString(KEY_BUDGET_PERIOD, BudgetPeriod.MONTHLY.name) ?: BudgetPeriod.MONTHLY.name)
    fun setBudgetPeriod(period: BudgetPeriod) { prefs.edit().putString(KEY_BUDGET_PERIOD, period.name).apply() }

    // -1 means "not set" -> falls back to income as the budget amount
    fun getBudgetAmount(): Double = prefs.getFloat(KEY_BUDGET_AMOUNT, -1f).toDouble()
    fun setBudgetAmount(amount: Double) { prefs.edit().putFloat(KEY_BUDGET_AMOUNT, amount.toFloat()).apply() }

    fun isRolloverEnabled(): Boolean = prefs.getBoolean(KEY_ROLLOVER_ENABLED, false)
    fun setRolloverEnabled(enabled: Boolean) { prefs.edit().putBoolean(KEY_ROLLOVER_ENABLED, enabled).apply() }

    fun getRolloverBalance(): Double = prefs.getFloat(KEY_ROLLOVER_BALANCE, 0f).toDouble()
    fun setRolloverBalance(amount: Double) { prefs.edit().putFloat(KEY_ROLLOVER_BALANCE, amount.toFloat()).apply() }

    fun getPeriodAnchor(): Long = prefs.getLong(KEY_PERIOD_ANCHOR, 0L)
    fun setPeriodAnchor(millis: Long) { prefs.edit().putLong(KEY_PERIOD_ANCHOR, millis).apply() }

    companion object {
        private const val KEY_INCOME = "monthly_income"
        private const val KEY_SAVINGS_PERCENT = "savings_goal_percent"
        private const val KEY_BUDGET_PERIOD = "budget_period"
        private const val KEY_BUDGET_AMOUNT = "budget_amount"
        private const val KEY_ROLLOVER_ENABLED = "rollover_enabled"
        private const val KEY_ROLLOVER_BALANCE = "rollover_balance"
        private const val KEY_PERIOD_ANCHOR = "period_anchor"
    }
}
