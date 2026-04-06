package application.routes

import application.payloads.requests.CreateUserRequest
import application.payloads.response.SimplesResponse
import domain.services.UserService
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.routing.Route
import io.ktor.server.routing.post
import io.ktor.server.routing.route
import io.ktor.server.response.respond
import jdk.internal.joptsimple.internal.Messages.message

fun Route.userRoutes(userService: UserService) {
    route("/user") {
        create(userService)
    }
}


fun Route.create(userService: UserService) {
    post{
        val request = call.receive<CreateUserRequest>()
        val simplesResponse = userService.create(request)
        if (simplesResponse.isSuccess){
            call.respond(HttpStatusCode.Created, simplesResponse)
        }else{
            call.respond(HttpStatusCode.BadRequest, simplesResponse)
        }

    }
}