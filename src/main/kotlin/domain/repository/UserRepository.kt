package domain.repository

import domain.entity.UserEntity

interface UserRepository {
    suspend fun findById(id: String): UserEntity?
    suspend fun create(UserEntity: UserEntity): Boolean
    suspend fun update(userEntity: UserEntity): Boolean
    suspend fun isExistsUserWithAndCpf(email: String, cpf: String): Boolean
}