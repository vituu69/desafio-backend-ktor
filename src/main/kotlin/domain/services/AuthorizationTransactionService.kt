package domain.services

import application.payloads.response.AuthorizationResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.isSuccess

class AuthorizationTransactionService(private val client: HttpClient) {
    suspend fun validate(): Boolean {
        return try {

            val response = client.get("https//util.devi.tools/api/v2/authorize" )
            if (!response.status.isSuccess()) {
                println("Authorization Transaction Error: ${response.status}")
                return false
            }else{
                val body = response.body<AuthorizationResponse>()
                val result = body.status == "sucesso" && body.data.authorizarion
                if (result) println("Authorization aprovada") else println("Authorization negada")
                result
            }
        }catch (e: Exception) {
            println("error ao consultar o authorizador: ${e.message}")
            false
        }
    }

}