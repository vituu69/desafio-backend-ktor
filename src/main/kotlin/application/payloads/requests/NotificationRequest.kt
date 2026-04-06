package application.payloads.requests

import kotlinx.serialization.Serializable

@Serializable
data class NotificationRequest(
    val email: String,
    val message: String,
)