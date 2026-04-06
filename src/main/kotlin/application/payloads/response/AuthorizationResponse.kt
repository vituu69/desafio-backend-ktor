package application.payloads.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class AuthorizationResponse(
    @SerialName("data")
    val data: Data,
    @SerialName("status")
    val status: String
)
