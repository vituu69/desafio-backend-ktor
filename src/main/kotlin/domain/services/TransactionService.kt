package domain.services

import application.mappers.toTransactionEntity
import application.payloads.requests.CreateTransactionRequest
import application.payloads.requests.NotificationRequest
import application.payloads.response.SimplesResponse
import domain.entity.UserType
import domain.repository.TransactionRepository
import domain.repository.UserRepository
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch

class TransactionService(
    private val transactionRepository: TransactionRepository,
    private val userRepository: UserRepository,
    private val notificationSerivce: NotificationSerivce,
    private val authorizationTransactionService: AuthorizationTransactionService
) {
    suspend fun create(createTransactionRequest: CreateTransactionRequest): SimplesResponse {

        val sender = userRepository.findById(createTransactionRequest.senderId)
            ?: return SimplesResponse(isSuccess = false, message = "Pagador não encontrado")


        val recever = userRepository.findById(createTransactionRequest.receiverId)
            ?: return SimplesResponse(isSuccess = false, message = "beneficiario não encontrado")

        //todo - verifica se é vendedor
        if (sender.userType == UserType.MERCHANT){
            return SimplesResponse(isSuccess = false, message = "Você não pode realizar essa transação")

        }
        //todo - verifica se ele tem saldo em conta
        if (sender.balance < createTransactionRequest.value){
            return SimplesResponse(isSuccess = false, message = "saldo insuficiente para realizar a tranzação")
        }
        //todo - consultar servicos externos
        val authorized = authorizationTransactionService.validate()
        if (!authorized){
            return SimplesResponse(isSuccess = false, message = "Transação não authorizada pelo servidor externo")
        }

        val transactionEntity = createTransactionRequest.toTransactionEntity(
            senderId = sender.id,
            receiverId = recever.id
        )

        val newSender = sender.copy(balance = sender.balance - createTransactionRequest.value)
        val newReceiver = recever.copy(balance = recever.balance + createTransactionRequest.value)

        val saved = transactionRepository.create(transactionEntity)
        if (!saved) return SimplesResponse(isSuccess = false, message = "erro ao salvar a transação")

        val updateSender = userRepository.update(newSender)
        val updateReceiver = userRepository.update(newReceiver)

        if (!updateSender && updateReceiver) {
            return SimplesResponse(isSuccess = false, message = "erro ao atualizar os dados")
        }

        coroutineScope {
            launch { notificationSerivce.sent(email = sender.email, message = "seu pagamento foi enviado") }
            launch { notificationSerivce.sent(email = recever.email, message = "você recebeu um pagamneto") }
        }

        return SimplesResponse(isSuccess = true, message = "transação realizada com sucesso")

    }

}