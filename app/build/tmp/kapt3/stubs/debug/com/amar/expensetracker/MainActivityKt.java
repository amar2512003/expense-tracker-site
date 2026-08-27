package com.amar.expensetracker;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000\\\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aD\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\u001e\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH\u0007\u001a\"\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0003\u001a8\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\nH\u0007\u001a\u0016\u0010\u001a\u001a\u00020\u00012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0003\u001a&\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\t2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0007\u001a\u001e\u0010!\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0007\u001a\b\u0010$\u001a\u00020\u0001H\u0003\u001a\u001e\u0010%\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0007\u001a\u0016\u0010\'\u001a\u00020\u00012\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0003\u001a\u0010\u0010)\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#H\u0007\u001a\u0010\u0010*\u001a\u00020\u00012\u0006\u0010+\u001a\u00020\tH\u0003\u001a\u001a\u0010,\u001a\u00020\u00012\u0006\u0010-\u001a\u00020\t2\b\b\u0002\u0010.\u001a\u00020/H\u0007\u001a\u000e\u00100\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\n\u00a8\u00061"}, d2 = {"AddExpenseSheet", "", "categories", "", "Lcom/amar/expensetracker/data/Category;", "onDismiss", "Lkotlin/Function0;", "onAdd", "Lkotlin/Function3;", "", "", "BudgetAmountLabel", "label", "amount", "alignment", "Landroidx/compose/ui/Alignment$Horizontal;", "BudgetSummaryCard", "budget", "spent", "period", "Lcom/amar/expensetracker/data/BudgetPeriod;", "savingsGoalPercent", "", "rolloverEnabled", "", "rolloverBalance", "EmptyTransactions", "onAddExpense", "ExpenseRow", "item", "Lcom/amar/expensetracker/data/Expense;", "icon", "onDelete", "HomeTab", "viewModel", "Lcom/amar/expensetracker/ExpenseViewModel;", "HomeTopBar", "MainScreen", "onEditIncome", "QuickAddCard", "onClick", "RootScreen", "ScreenTopBar", "title", "SectionHeading", "text", "modifier", "Landroidx/compose/ui/Modifier;", "formatMoney", "app_debug"})
public final class MainActivityKt {
    
    @androidx.compose.runtime.Composable()
    public static final void RootScreen(@org.jetbrains.annotations.NotNull()
    com.amar.expensetracker.ExpenseViewModel viewModel) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void MainScreen(@org.jetbrains.annotations.NotNull()
    com.amar.expensetracker.ExpenseViewModel viewModel, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onEditIncome) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void HomeTopBar() {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void ScreenTopBar(java.lang.String title) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void HomeTab(@org.jetbrains.annotations.NotNull()
    com.amar.expensetracker.ExpenseViewModel viewModel, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onAddExpense) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void BudgetSummaryCard(double budget, double spent, @org.jetbrains.annotations.NotNull()
    com.amar.expensetracker.data.BudgetPeriod period, float savingsGoalPercent, boolean rolloverEnabled, double rolloverBalance) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void BudgetAmountLabel(java.lang.String label, java.lang.String amount, androidx.compose.ui.Alignment.Horizontal alignment) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void QuickAddCard(kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void EmptyTransactions(kotlin.jvm.functions.Function0<kotlin.Unit> onAddExpense) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void AddExpenseSheet(@org.jetbrains.annotations.NotNull()
    java.util.List<com.amar.expensetracker.data.Category> categories, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDismiss, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.lang.Double, ? super java.lang.String, kotlin.Unit> onAdd) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void ExpenseRow(@org.jetbrains.annotations.NotNull()
    com.amar.expensetracker.data.Expense item, @org.jetbrains.annotations.NotNull()
    java.lang.String icon, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDelete) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void SectionHeading(@org.jetbrains.annotations.NotNull()
    java.lang.String text, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String formatMoney(double amount) {
        return null;
    }
}