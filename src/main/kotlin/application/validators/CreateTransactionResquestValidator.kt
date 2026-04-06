package application.validators

import application.payloads.requests.CreateTransactionRequest
import io.ktor.server.plugins.requestvalidation.RequestValidationConfig
import io.ktor.server.plugins.requestvalidation.ValidationResult

fun RequestValidationConfig.createTransactionResquestValidator() {
    validate<CreateTransactionRequest> { createTransactionResquestValidator ->

        val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")
        val errors = listOfNotNull(
            "O valor tem que ser maior do que 0".takeIf { createTransactionResquestValidator.value <= 0 },
            "O campo payer é obrigatorio".takeIf { createTransactionResquestValidator.senderId.isBlank() },
            "O campo payee é obrigatorio".takeIf { createTransactionResquestValidator.receiverId.isBlank() },
        )
        if (errors.isEmpty()) ValidationResult.Valid
        else ValidationResult.Invalid(errors)
    }

}