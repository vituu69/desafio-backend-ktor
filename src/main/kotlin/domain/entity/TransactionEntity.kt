package domain.entity


import kotlinx.datetime.Clock
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import org.bson.BsonType
import org.bson.codecs.pojo.annotations.BsonId
import org.bson.codecs.pojo.annotations.BsonRepresentation
import org.bson.types.ObjectId


data class TransactionEntity(
    @BsonId
    @BsonRepresentation(BsonType.OBJECT_ID)
    val id: String = ObjectId().toString(),
    val amount: Double,
    val senderId: String,
    val receiverId: String,
    val createdAt: LocalDateTime = Clock.System.now().toLocalDateTime(TimeZone.of("America/Sao_Paulo")),
    )

