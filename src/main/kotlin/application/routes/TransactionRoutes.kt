package application.routes

import application.payloads.requests.CreateTransactionRequest
import application.payloads.requests.CreateUserRequest
import application.payloads.response.SimplesResponse
import domain.services.TransactionService
import domain.services.UserService
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.routing.Route
import io.ktor.server.routing.post
import io.ktor.server.routing.route
import io.ktor.server.response.respond
import jdk.internal.joptsimple.internal.Messages.message

fun Route.transactionsRoutes(transactionService: TransactionService) {
    route("/transactions") {
        create(transactionService)
    }
}


fun Route.create(transactionService: TransactionService) {
    post{
        val request = call.receive< CreateTransactionRequest>()
        if (request != null) {
           val simplesResponse = transactionService.create(request)
            if (simplesResponse.isSuccess){
                call.respond(HttpStatusCode.Created, simplesResponse)
            }else {
                call.respond(HttpStatusCode.BadRequest, simplesResponse)
            }
        }else {
            call.respond(HttpStatusCode.BadRequest, "erro na request")
        }
    }
}