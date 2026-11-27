package com.app.shubhrmodh

import com.app.shubhrmodh.core.ContactInquiry
import com.app.shubhrmodh.core.PortfolioRepository
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.calllogging.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.plugins.cors.routing.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.json.Json

fun main() {
    embeddedServer(Netty, port = 8080, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module() {
    install(ContentNegotiation) {
        json(Json {
            prettyPrint = true
            isLenient = true
            ignoreUnknownKeys = true
        })
    }

    install(CORS) {
        anyHost()
        allowHeader("Content-Type")
        allowHeader("Authorization")
        allowMethod(io.ktor.http.HttpMethod.Get)
        allowMethod(io.ktor.http.HttpMethod.Post)
        allowMethod(io.ktor.http.HttpMethod.Put)
        allowMethod(io.ktor.http.HttpMethod.Delete)
    }

    install(CallLogging)

    routing {
        get("/") {
            call.respond(
                mapOf(
                    "status" to "online",
                    "service" to "Shubhr Modh Portfolio Ktor API",
                    "version" to "1.0.0",
                    "endpoints" to listOf(
                        "/api/health",
                        "/api/portfolio",
                        "/api/projects",
                        "/api/experience",
                        "/api/skills",
                        "/api/contact"
                    )
                )
            )
        }

        get("/api/health") {
            call.respond(
                mapOf(
                    "status" to "healthy",
                    "timestamp" to System.currentTimeMillis()
                )
            )
        }

        get("/api/portfolio") {
            call.respond(
                mapOf(
                    "contact" to PortfolioRepository.contact,
                    "education" to PortfolioRepository.education,
                    "experiences" to PortfolioRepository.experiences,
                    "achievements" to PortfolioRepository.achievements,
                    "projects" to PortfolioRepository.projects,
                    "skillCategories" to PortfolioRepository.skillCategories
                )
            )
        }

        get("/api/projects") {
            call.respond(PortfolioRepository.projects)
        }

        get("/api/experience") {
            call.respond(PortfolioRepository.experiences)
        }

        get("/api/skills") {
            call.respond(PortfolioRepository.skillCategories)
        }

        post("/api/contact") {
            try {
                val inquiry = call.receive<ContactInquiry>()
                call.respond(
                    mapOf(
                        "success" to true,
                        "message" to "Inquiry received successfully from ${inquiry.contactName} (${inquiry.companyName}).",
                        "timestamp" to System.currentTimeMillis()
                    )
                )
            } catch (e: Exception) {
                call.respond(
                    io.ktor.http.HttpStatusCode.BadRequest,
                    mapOf("success" to false, "error" to (e.message ?: "Invalid request payload"))
                )
            }
        }
    }
}
