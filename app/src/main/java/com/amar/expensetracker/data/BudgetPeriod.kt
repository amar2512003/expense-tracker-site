package com.amar.expensetracker.data

import java.util.Calendar

enum class BudgetPeriod { WEEKLY, MONTHLY, ZERO_BASED }

/** Millis timestamp for the start of the current week/month, used to bucket transactions per period. */
fun periodStartMillis(period: BudgetPeriod): Long {
    val cal = Calendar.getInstance()
    when (period) {
        BudgetPeriod.WEEKLY -> cal.set(Calendar.DAY_OF_WEEK, cal.firstDayOfWeek)
        BudgetPeriod.MONTHLY, BudgetPeriod.ZERO_BASED -> cal.set(Calendar.DAY_OF_MONTH, 1)
    }
    cal.set(Calendar.HOUR_OF_DAY, 0)
    cal.set(Calendar.MINUTE, 0)
    cal.set(Calendar.SECOND, 0)
    cal.set(Calendar.MILLISECOND, 0)
    return cal.timeInMillis
}
