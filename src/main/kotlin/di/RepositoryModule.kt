package di

import domain.repository.TransactionRepository
import domain.repository.UserRepository
import infra.database.DatabaseConnection
import infra.repository.TransactionRepositoryImp
import infra.repository.UserRepositoryImp
import org.koin.core.scope.get
import org.koin.dsl.module

object RepositoryModule {
    val module = module {
        single<UserRepository> { UserRepositoryImp(get()) }
        single<TransactionRepository> { TransactionRepositoryImp(get()) }
    }
}