package application.validators

import application.payloads.requests.CreateUserRequest
import io.ktor.server.plugins.requestvalidation.RequestValidationConfig
import io.ktor.server.plugins.requestvalidation.ValidationResult

fun RequestValidationConfig.createUserResquestValidator() {
    validate<CreateUserRequest> { createUserRequest ->
        val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")
        val errors = listOfNotNull(
            "O campo nome é obrigatorio".takeIf { createUserRequest.name.isBlank() },
            "O campo CPF é obrigatorio".takeIf { createUserRequest.cpf.isBlank() },
            "O campo email é obrigatorio".takeIf { createUserRequest.email.isBlank() },
            "O campo email é Invalido".takeIf { createUserRequest.email.isNotBlank() && createUserRequest.email.matches(emailRegex) },
            "O campo senha é obrigatorio".takeIf { createUserRequest.password.isBlank() }
        )
        if (errors.isEmpty()) ValidationResult.Valid
        else ValidationResult.Invalid(errors)

    }
}