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
import io.ktor.server.websocket.WebSockets
import com.app.shubhrmodh.chat.chatRoutes
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

fun main() {
    embeddedServer(
        Netty, port = 8080, host = "0.0.0.0", module = Application::module
    ).start(wait = true)
}

@Serializable
data class HealthResponse(val status: String, val timestamp: Long)

@Serializable
data class RootResponse(
    val status: String, val service: String, val version: String, val endpoints: List<String>
)

@Serializable
data class ContactResponse(val success: Boolean, val message: String, val timestamp: Long)

@Serializable
data class PortfolioPayload(
    val contact: com.app.shubhrmodh.core.ContactInfo,
    val education: com.app.shubhrmodh.core.EducationItem,
    val experiences: List<com.app.shubhrmodh.core.ExperienceItem>,
    val achievements: List<com.app.shubhrmodh.core.AchievementItem>,
    val projects: List<com.app.shubhrmodh.core.CoreProjectItem>,
    val skillCategories: List<com.app.shubhrmodh.core.SkillCategory>
)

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
    install(WebSockets)

    routing {
        chatRoutes()

        get("/") {
            call.respond(
                RootResponse(
                    status = "online",
                    service = "Shubhr Modh Portfolio Ktor API",
                    version = "1.0.0",
                    endpoints = listOf(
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
            call.respond(HealthResponse(status = "healthy", timestamp = System.currentTimeMillis()))
        }

        get("/api/portfolio") {
            call.respond(
                PortfolioPayload(
                    contact = PortfolioRepository.contact,
                    education = PortfolioRepository.education,
                    experiences = PortfolioRepository.experiences,
                    achievements = PortfolioRepository.achievements,
                    projects = PortfolioRepository.projects,
                    skillCategories = PortfolioRepository.skillCategories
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
                    ContactResponse(
                        success = true,
                        message = "Inquiry received successfully from ${inquiry.contactName} (${inquiry.companyName}).",
                        timestamp = System.currentTimeMillis()
                    )
                )
            } catch (e: Exception) {
                call.respond(
                    io.ktor.http.HttpStatusCode.BadRequest, ContactResponse(
                        success = false,
                        message = e.message ?: "Invalid request payload",
                        timestamp = System.currentTimeMillis()
                    )
                )
            }
        }
    }
}
