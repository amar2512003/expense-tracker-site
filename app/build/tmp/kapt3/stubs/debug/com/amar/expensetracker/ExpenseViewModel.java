package com.amar.expensetracker;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J&\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00072\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020=J\u0016\u0010B\u001a\u00020;2\u0006\u0010C\u001a\u00020=2\u0006\u0010D\u001a\u00020=J\u001e\u0010E\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00072\u0006\u0010A\u001a\u00020=J\b\u0010F\u001a\u00020;H\u0002J\u000e\u0010G\u001a\u00020;2\u0006\u0010H\u001a\u00020\u001dJ\u000e\u0010I\u001a\u00020;2\u0006\u0010A\u001a\u00020$J\u000e\u0010J\u001a\u00020;2\u0006\u0010K\u001a\u00020\u0015J\u0006\u0010L\u001a\u00020\u000fJ\u001e\u0010M\u001a\u00020;2\u0006\u0010A\u001a\u00020$2\u0006\u0010N\u001a\u00020=2\u0006\u0010O\u001a\u00020=J\u001e\u0010P\u001a\u00020;2\u0006\u0010Q\u001a\u00020\t2\u0006\u0010>\u001a\u00020\u00072\u0006\u0010R\u001a\u00020\u000fJ\u000e\u0010S\u001a\u00020;2\u0006\u0010>\u001a\u00020\u0007J\u000e\u0010T\u001a\u00020;2\u0006\u0010U\u001a\u00020\u0011R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00140\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u001d\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u00140\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u000e\u0010&\u001a\u00020\'X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0017R\u000e\u0010*\u001a\u00020+X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0017R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0017R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0017R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0017R\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0017R\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0017R\u000e\u00108\u001a\u000209X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006V"}, d2 = {"Lcom/amar/expensetracker/ExpenseViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "_budgetAmount", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_budgetPeriod", "Lcom/amar/expensetracker/data/BudgetPeriod;", "_monthlyIncome", "_periodAnchor", "", "_rolloverBalance", "_rolloverEnabled", "", "_savingsGoalPercent", "", "allExpenses", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/amar/expensetracker/data/Expense;", "getAllExpenses", "()Lkotlinx/coroutines/flow/StateFlow;", "baseBudget", "getBaseBudget", "billRepo", "Lcom/amar/expensetracker/data/BillRepository;", "bills", "Lcom/amar/expensetracker/data/Bill;", "getBills", "budgetAmount", "getBudgetAmount", "budgetPeriod", "getBudgetPeriod", "categories", "Lcom/amar/expensetracker/data/Category;", "getCategories", "categoryRepo", "Lcom/amar/expensetracker/data/CategoryRepository;", "effectiveBudget", "getEffectiveBudget", "expenseRepo", "Lcom/amar/expensetracker/data/ExpenseRepository;", "monthlyIncome", "getMonthlyIncome", "periodSpent", "getPeriodSpent", "rolloverBalance", "getRolloverBalance", "rolloverEnabled", "getRolloverEnabled", "savingsGoalPercent", "getSavingsGoalPercent", "totalSpent", "getTotalSpent", "userPrefs", "Lcom/amar/expensetracker/data/UserPrefs;", "addBill", "", "title", "", "amount", "dueDay", "", "category", "addCategory", "name", "icon", "addExpense", "checkAndRollPeriod", "deleteBill", "bill", "deleteCategory", "deleteExpense", "expense", "hasIncomeSet", "renameCategory", "newName", "newIcon", "saveBudgetSettings", "period", "rollover", "saveIncome", "saveSavingsGoalPercent", "percent", "app_debug"})
public final class ExpenseViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.amar.expensetracker.data.ExpenseRepository expenseRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final com.amar.expensetracker.data.CategoryRepository categoryRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final com.amar.expensetracker.data.BillRepository billRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final com.amar.expensetracker.data.UserPrefs userPrefs = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.amar.expensetracker.data.Expense>> allExpenses = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Double> totalSpent = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.amar.expensetracker.data.Category>> categories = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.amar.expensetracker.data.Bill>> bills = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Double> _monthlyIncome = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Double> monthlyIncome = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Float> _savingsGoalPercent = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Float> savingsGoalPercent = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.amar.expensetracker.data.BudgetPeriod> _budgetPeriod = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.amar.expensetracker.data.BudgetPeriod> budgetPeriod = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Double> _budgetAmount = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Double> budgetAmount = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _rolloverEnabled = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> rolloverEnabled = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Double> _rolloverBalance = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Double> rolloverBalance = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Long> _periodAnchor = null;
    
    /**
     * Base budget for the current period, before rollover: custom amount if set, else income.
     */
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Double> baseBudget = null;
    
    /**
     * Amount spent since the current period started.
     */
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Double> periodSpent = null;
    
    /**
     * What's actually available this period: baseBudget (+ rollover, if enabled).
     */
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Double> effectiveBudget = null;
    
    public ExpenseViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application application) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.amar.expensetracker.data.Expense>> getAllExpenses() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Double> getTotalSpent() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.amar.expensetracker.data.Category>> getCategories() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.amar.expensetracker.data.Bill>> getBills() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Double> getMonthlyIncome() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Float> getSavingsGoalPercent() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.amar.expensetracker.data.BudgetPeriod> getBudgetPeriod() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Double> getBudgetAmount() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getRolloverEnabled() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Double> getRolloverBalance() {
        return null;
    }
    
    /**
     * Base budget for the current period, before rollover: custom amount if set, else income.
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Double> getBaseBudget() {
        return null;
    }
    
    /**
     * Amount spent since the current period started.
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Double> getPeriodSpent() {
        return null;
    }
    
    /**
     * What's actually available this period: baseBudget (+ rollover, if enabled).
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Double> getEffectiveBudget() {
        return null;
    }
    
    /**
     * Runs once per launch: if a new week/month has started since last open, carries leftover budget forward.
     */
    private final void checkAndRollPeriod() {
    }
    
    public final boolean hasIncomeSet() {
        return false;
    }
    
    public final void saveIncome(double amount) {
    }
    
    public final void saveSavingsGoalPercent(float percent) {
    }
    
    public final void saveBudgetSettings(@org.jetbrains.annotations.NotNull()
    com.amar.expensetracker.data.BudgetPeriod period, double amount, boolean rollover) {
    }
    
    public final void addExpense(@org.jetbrains.annotations.NotNull()
    java.lang.String title, double amount, @org.jetbrains.annotations.NotNull()
    java.lang.String category) {
    }
    
    public final void deleteExpense(@org.jetbrains.annotations.NotNull()
    com.amar.expensetracker.data.Expense expense) {
    }
    
    public final void addCategory(@org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.NotNull()
    java.lang.String icon) {
    }
    
    public final void renameCategory(@org.jetbrains.annotations.NotNull()
    com.amar.expensetracker.data.Category category, @org.jetbrains.annotations.NotNull()
    java.lang.String newName, @org.jetbrains.annotations.NotNull()
    java.lang.String newIcon) {
    }
    
    public final void deleteCategory(@org.jetbrains.annotations.NotNull()
    com.amar.expensetracker.data.Category category) {
    }
    
    public final void addBill(@org.jetbrains.annotations.NotNull()
    java.lang.String title, double amount, int dueDay, @org.jetbrains.annotations.NotNull()
    java.lang.String category) {
    }
    
    public final void deleteBill(@org.jetbrains.annotations.NotNull()
    com.amar.expensetracker.data.Bill bill) {
    }
}