package domain.entity

import org.bson.BsonType
import org.bson.codecs.pojo.annotations.BsonId
import org.bson.codecs.pojo.annotations.BsonRepresentation
import org.bson.types.ObjectId

data class UserEntity(
    @BsonId
    @BsonRepresentation(BsonType.OBJECT_ID)
    val id: String = ObjectId().toString(),
    val name: String,
    val cpf: String,
    val email: String,
    val password: String,
    val balance: Double = 110.0,
    val userType: UserType = UserType.COMMON,
)