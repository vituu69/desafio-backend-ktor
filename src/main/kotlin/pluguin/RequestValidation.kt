package com.br.pluguin

import application.validators.createTransactionResquestValidator
import application.validators.createUserResquestValidator
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.plugins.requestvalidation.RequestValidation
import io.ktor.server.plugins.requestvalidation.ValidationResult

fun Application.configureRequestValidation() {
    install(RequestValidation) {
        createUserResquestValidator()
        createTransactionResquestValidator()

    }
}