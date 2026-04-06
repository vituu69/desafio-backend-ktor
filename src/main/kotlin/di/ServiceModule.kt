package di

import domain.services.AuthorizationTransactionService
import domain.services.NotificationSerivce
import domain.services.TransactionService
import domain.services.UserService
import infra.database.DatabaseConnection
import org.koin.dsl.module

object ServiceModule {
    val module = module {
        single<UserService> { UserService(get()) }
        single<TransactionService> { TransactionService(get(), get(), get(), get()) }
        single<NotificationSerivce> { NotificationSerivce(get()) }
        single<AuthorizationTransactionService> { AuthorizationTransactionService(get())  }
    }
}