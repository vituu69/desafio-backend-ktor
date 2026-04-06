package infra.repository

import com.mongodb.client.model.Sorts
import com.mongodb.kotlin.client.coroutine.MongoCollection
import domain.entity.TransactionEntity
import domain.repository.TransactionRepository
import infra.database.DatabaseConnection
import kotlinx.coroutines.flow.toList

class TransactionRepositoryImp(
    databaseConnection: DatabaseConnection
): TransactionRepository{

    private val transactionCollection: MongoCollection<TransactionEntity> = databaseConnection.database
        .getCollection<TransactionEntity>("transactions")


    override suspend fun findAll(): List<TransactionEntity> {
        return transactionCollection.find()
            .sort(Sorts.descending(TransactionEntity::createdAt.name)).toList()

    }

    override suspend fun create(TransactionEntity: TransactionEntity): Boolean {
        return transactionCollection.insertOne(TransactionEntity).wasAcknowledged()
    }
}