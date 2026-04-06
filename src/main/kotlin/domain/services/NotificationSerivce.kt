package domain.services

import io.ktor.client.HttpClient
import application.payloads.requests.NotificationRequest
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.http.isSuccess

class NotificationSerivce(
    private val client: HttpClient
) {
    suspend fun sent(email: String, message: String) {
        try {
            val request = NotificationRequest(email, message)

            val response = client.post("https://util.devi.tools/api/v1/notify") {
                contentType(ContentType.Application.Json)
                setBody(request)
            }
            if(response.status.isSuccess()){
                println("Notification enviada com sucesso para: $email")
            }else{
                println("Falha ao enviar notificação para: $email")
            }
        }catch (e: Exception){
            println("Erro ao enviar notificação: ${e.message}")
        }
    }
}