package di

import infra.database.DatabaseConnection
import org.koin.dsl.module

object DatabaseModule {
    val module = module {
        single<DatabaseConnection> { DatabaseConnection() }
    }
}