package application.payloads.requests

import kotlinx.serialization.Serializable

@Serializable
data class CreateUserRequest(
    val name: String,
    val cpf: String,
    val email: String,
    val password: String
)
