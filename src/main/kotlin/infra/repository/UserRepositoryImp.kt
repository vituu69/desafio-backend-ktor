package infra.repository

import ch.qos.logback.core.filter.Filter
import com.mongodb.client.model.Filters
import com.mongodb.kotlin.client.coroutine.MongoCollection
import com.mongodb.kotlin.client.coroutine.MongoDatabase
import domain.entity.UserEntity
import domain.repository.UserRepository
import infra.database.DatabaseConnection
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.serialization.descriptors.StructureKind
import org.bson.types.ObjectId

class UserRepositoryImp(databaseConnection: DatabaseConnection): UserRepository {

    private val usersConnection: MongoCollection<UserEntity> = databaseConnection.database.getCollection<UserEntity>("users")

    override suspend fun findById(id: String): UserEntity? {
        val filter = Filters.eq("_id", ObjectId(id))
        return usersConnection.find(filter).firstOrNull()
    }

    override suspend fun create(UserEntity: UserEntity): Boolean {
        return usersConnection.insertOne(UserEntity).wasAcknowledged()
    }

    override suspend fun update(userEntity: UserEntity): Boolean {
        val filters = Filters.eq("_id", ObjectId(userEntity.id))
        val result = usersConnection.replaceOne(filters, userEntity)
        return result.wasAcknowledged()
    }

    override suspend fun isExistsUserWithAndCpf(email: String, cpf: String): Boolean {
        val filter = Filters.or(
            Filters.eq(UserEntity::email.name, email),
            Filters.eq(UserEntity::cpf.name, cpf),
            )
        val  userEntity = usersConnection.find(filter).firstOrNull()
        return userEntity != null
    }
}