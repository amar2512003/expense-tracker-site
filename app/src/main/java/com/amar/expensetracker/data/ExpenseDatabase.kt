package com.amar.expensetracker.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [Expense::class, Category::class, Bill::class],
    version = 2,
    exportSchema = false
)
abstract class ExpenseDatabase : RoomDatabase() {

    abstract fun expenseDao(): ExpenseDao
    abstract fun categoryDao(): CategoryDao
    abstract fun billDao(): BillDao

    companion object {
        @Volatile private var INSTANCE: ExpenseDatabase? = null

        private val defaultCategories = listOf(
            "Food" to "🍔",
            "Travel" to "✈️",
            "Electricity" to "💡",
            "Grocery" to "🛒",
            "Subscription" to "📱",
            "Rent and Maintenance" to "🏠",
            "Healthcare" to "💊",
            "Fuel" to "⛽"
        )

        fun getDatabase(context: Context): ExpenseDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ExpenseDatabase::class.java,
                    "expense_database"
                )
                    // Schema changed (new tables) — safe to reset local data at this early dev stage.
                    .fallbackToDestructiveMigration()
                    .addCallback(object : RoomDatabase.Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            CoroutineScope(Dispatchers.IO).launch {
                                defaultCategories.forEach { (name, icon) ->
                                    db.execSQL(
                                        "INSERT INTO categories (name, icon) VALUES (?, ?)",
                                        arrayOf(name, icon)
                                    )
                                }
                            }
                        }
                    })
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
