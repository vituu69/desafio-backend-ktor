package application.payloads.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Data(
    @SerialName("authorizarion")
    val authorizarion: Boolean,
)