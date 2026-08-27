package com.amar.expensetracker.data;

/**
 * Persists user settings that aren't transactions: income, savings goal %,
 * budget period/amount, and rollover bookkeeping.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u0000 \"2\u00020\u0001:\u0001\"B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\tJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\tJ\u000e\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u000bJ\u000e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\tJ\u000e\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u000eJ\u000e\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\tJ\u000e\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0013J\u000e\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u0011R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"}, d2 = {"Lcom/amar/expensetracker/data/UserPrefs;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getBudgetAmount", "", "getBudgetPeriod", "Lcom/amar/expensetracker/data/BudgetPeriod;", "getIncome", "getPeriodAnchor", "", "getRolloverBalance", "getSavingsGoalPercent", "", "hasIncome", "", "isRolloverEnabled", "setBudgetAmount", "", "amount", "setBudgetPeriod", "period", "setIncome", "setPeriodAnchor", "millis", "setRolloverBalance", "setRolloverEnabled", "enabled", "setSavingsGoalPercent", "percent", "Companion", "app_debug"})
public final class UserPrefs {
    private final android.content.SharedPreferences prefs = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_INCOME = "monthly_income";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_SAVINGS_PERCENT = "savings_goal_percent";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_BUDGET_PERIOD = "budget_period";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_BUDGET_AMOUNT = "budget_amount";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_ROLLOVER_ENABLED = "rollover_enabled";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_ROLLOVER_BALANCE = "rollover_balance";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_PERIOD_ANCHOR = "period_anchor";
    @org.jetbrains.annotations.NotNull()
    public static final com.amar.expensetracker.data.UserPrefs.Companion Companion = null;
    
    public UserPrefs(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    public final boolean hasIncome() {
        return false;
    }
    
    public final double getIncome() {
        return 0.0;
    }
    
    public final void setIncome(double amount) {
    }
    
    public final float getSavingsGoalPercent() {
        return 0.0F;
    }
    
    public final void setSavingsGoalPercent(float percent) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.amar.expensetracker.data.BudgetPeriod getBudgetPeriod() {
        return null;
    }
    
    public final void setBudgetPeriod(@org.jetbrains.annotations.NotNull()
    com.amar.expensetracker.data.BudgetPeriod period) {
    }
    
    public final double getBudgetAmount() {
        return 0.0;
    }
    
    public final void setBudgetAmount(double amount) {
    }
    
    public final boolean isRolloverEnabled() {
        return false;
    }
    
    public final void setRolloverEnabled(boolean enabled) {
    }
    
    public final double getRolloverBalance() {
        return 0.0;
    }
    
    public final void setRolloverBalance(double amount) {
    }
    
    public final long getPeriodAnchor() {
        return 0L;
    }
    
    public final void setPeriodAnchor(long millis) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/amar/expensetracker/data/UserPrefs$Companion;", "", "()V", "KEY_BUDGET_AMOUNT", "", "KEY_BUDGET_PERIOD", "KEY_INCOME", "KEY_PERIOD_ANCHOR", "KEY_ROLLOVER_BALANCE", "KEY_ROLLOVER_ENABLED", "KEY_SAVINGS_PERCENT", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}