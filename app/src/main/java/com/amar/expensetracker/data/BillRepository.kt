package com.amar.expensetracker.data

import kotlinx.coroutines.flow.Flow

class BillRepository(private val dao: BillDao) {
    val allBills: Flow<List<Bill>> = dao.getAll()
    suspend fun insert(bill: Bill) = dao.insert(bill)
    suspend fun delete(bill: Bill) = dao.delete(bill)
}
