package application.payloads.requests

import kotlinx.serialization.Serializable

@Serializable
data class CreateTransactionRequest(
    val value: Double,
    val senderId: String,
    val receiverId: String,
)
