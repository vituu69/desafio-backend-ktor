package com.br.pluguin

import di.ClientHttpModule
import di.DatabaseModule
import di.RepositoryModule
import io.ktor.server.application.*
import org.koin.dsl.module
import org.koin.ktor.plugin.Koin
import org.koin.logger.slf4jLogger
import di.ServiceModule

fun Application.configureFrameworks() {
    install(Koin) {

        val module = DatabaseModule.module +
                RepositoryModule.module +
                ServiceModule.module +
                ClientHttpModule.module

        slf4jLogger()
        modules(module)
    }
}
