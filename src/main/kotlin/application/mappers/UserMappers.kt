package application.mappers

import application.payloads.requests.CreateUserRequest
import domain.entity.UserEntity

fun CreateUserRequest.toUserEntity(): UserEntity {
    return UserEntity(
        name = name,
        email = email,
        cpf = cpf,
        password = password,
    )
}