package domain.repository

import domain.entity.TransactionEntity

interface TransactionRepository {
    suspend fun findAll(): List<TransactionEntity>
    suspend fun create(transactionRepository: TransactionEntity): Boolean
}