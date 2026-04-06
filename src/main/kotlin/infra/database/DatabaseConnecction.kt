package infra.database

import com.mongodb.kotlin.client.coroutine.MongoClient

class DatabaseConnection {

    private val connectionString= "mongodb+srv://victor_lucas:Vitu999@desafio-backend.qxd8bzl.mongodb.net/?appName=desafio-backend"
    private val mongoClient = MongoClient.create(connectionString)
    val database = mongoClient.getDatabase("desafio-backend")


}