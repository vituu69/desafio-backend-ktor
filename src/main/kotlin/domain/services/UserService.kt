package domain.services

import application.mappers.toUserEntity
import application.payloads.requests.CreateUserRequest
import application.payloads.response.SimplesResponse
import domain.repository.UserRepository

class UserService(private val userRepository: UserRepository) {
    suspend fun create(createUserRequest: CreateUserRequest): SimplesResponse{
        val existUserWithEmailOrCpf = userRepository.isExistsUserWithAndCpf(createUserRequest.email, createUserRequest.password)
        if (existUserWithEmailOrCpf) {
            return SimplesResponse(isSuccess = false, message = "Email ou cpf já cadastrados")
        }

        val userEntity = createUserRequest.toUserEntity()
        val response = userRepository.create(userEntity)

        return if (response){
            SimplesResponse(isSuccess = true, message = "cadastro de usuario")
        }else {
            SimplesResponse(isSuccess = false, message = "erro no cadastro de usuario")
        }
    }

}