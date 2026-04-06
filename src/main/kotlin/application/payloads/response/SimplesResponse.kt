package application.payloads.response

import kotlinx.serialization.Serializable
import org.koin.core.logger.MESSAGE

@Serializable
data class SimplesResponse(
    val isSuccess: Boolean,
    val message: String,
)


