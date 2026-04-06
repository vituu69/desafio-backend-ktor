package com.br.pluguin

import application.routes.transactionsRoutes
import application.routes.userRoutes
import domain.services.TransactionService
import domain.services.UserService
import io.ktor.server.application.*
import io.ktor.server.routing.routing
import org.koin.ktor.ext.inject


fun Application.configureRouting() {
    val userService by inject<UserService>()
    val transactionService by inject<TransactionService>()

    routing {
        userRoutes(userService)
        transactionsRoutes(transactionService)
    }

}
