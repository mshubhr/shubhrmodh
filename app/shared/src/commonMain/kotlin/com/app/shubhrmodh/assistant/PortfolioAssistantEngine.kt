package com.app.shubhrmodh.assistant

import com.app.shubhrmodh.data.PortfolioRepository

data class AssistantChatMessage(
    val id: String,
    val sender: AssistantSender,
    val text: String,
    val timestampMs: Long = 0,
    val actionLabel: String? = null,
    val actionTarget: AssistantActionTarget? = null
)

enum class AssistantSender {
    User, Assistant
}

enum class AssistantActionTarget {
    Projects, Experience, Skills, Contact
}

/**
 * Interactive rule-based assistant engine for querying portfolio information locally.
 */
object PortfolioAssistantEngine {
    private val contact = PortfolioRepository.contact
    private val projects = PortfolioRepository.projects
    private val experiences = PortfolioRepository.experiences
    private val skillCategories = PortfolioRepository.skillCategories

    fun getInitialGreeting(): AssistantChatMessage {
        return AssistantChatMessage(
            id = "greeting",
            sender = AssistantSender.Assistant,
            text = "Hi! I'm Shubhr's Portfolio Assistant — an interactive rule-based guide to help you explore his experience, technical stack, projects, education, and contact details. What would you like to know?"
        )
    }

    fun generateResponse(userPrompt: String): AssistantChatMessage {
        val query = userPrompt.trim().lowercase()

        val (responseText, actionLabel, actionTarget) = when {
            query.contains("experience") || query.contains("job") || query.contains("work") || query.contains("company") || query.contains("career") || query.contains("history") -> {
                val expSummary = experiences.joinToString("\n• ") { "${it.role} at ${it.company} (${it.period})" }
                Triple(
                    "Shubhr has 2+ years of hands-on Android and Kotlin development experience:\n\n• $expSummary\n\nHe specializes in building high-performance mobile apps using Jetpack Compose, Kotlin Multiplatform, and Clean Architecture.",
                    "View Full Experience →",
                    AssistantActionTarget.Experience
                )
            }

            query.contains("project") || query.contains("fieldsync") || query.contains("shopflow") || query.contains("app") || query.contains("built") -> {
                val projectNames = projects.joinToString(", ") { it.name }
                Triple(
                    "Shubhr has developed several featured mobile and backend projects including: $projectNames.\n\nKey highlights:\n• FieldSync: Offline-first Kotlin Multiplatform field ops suite with shared KMP data layer and Ktor synchronization engine.\n• ShopFlow: Modern e-commerce reference application powered by Jetpack Compose, Navigation 3, Room DB offline caching, and Ktor REST backend.",
                    "Explore Projects →",
                    AssistantActionTarget.Projects
                )
            }

            query.contains("skill") || query.contains("tech") || query.contains("stack") || query.contains("kotlin") || query.contains("compose") || query.contains("architecture") || query.contains("language") -> {
                val topSkills = skillCategories.flatMap { it.skills }.take(8).joinToString(", ")
                Triple(
                    "Shubhr's core technical stack includes:\n\n• Top Skills: $topSkills\n• Languages & Core: Kotlin, Java, Coroutines, Flow, SQL\n• UI Frameworks: Jetpack Compose, Compose Multiplatform, Material 3\n• Architecture & DB: MVVM, Clean Architecture, Navigation 3, Room DB, SQLDelight\n• Networking & Server: Ktor Client/Server, RESTful APIs, Retrofit\n• Specialized: ExoPlayer Media3, LiteRT/ML Kit, Performance Profiling",
                    "View Skills Matrix →",
                    AssistantActionTarget.Skills
                )
            }

            query.contains("contact") || query.contains("email") || query.contains("reach") || query.contains("hire") || query.contains("interview") || query.contains("recruiter") || query.contains("phone") -> {
                Triple(
                    "You can reach Shubhr directly via:\n\n• Email: ${contact.email}\n• Location: ${contact.location}\n• Status: ${contact.headline}\n\nHe is available for full-time Android and Kotlin Multiplatform engineering roles.",
                    "Get in Touch →",
                    AssistantActionTarget.Contact
                )
            }

            query.contains("education") || query.contains("degree") || query.contains("college") || query.contains("university") || query.contains("cgpa") -> {
                val edu = PortfolioRepository.education
                Triple(
                    "Shubhr holds a ${edu.degree} from ${edu.institution} (${edu.period}) with a CGPA of ${edu.cgpa}.",
                    "View About & Education →",
                    AssistantActionTarget.Contact
                )
            }

            query.contains("achievement") || query.contains("award") || query.contains("hackathon") || query.contains("ssip") -> {
                val ach = PortfolioRepository.achievements.firstOrNull()
                val desc = ach?.title ?: "SSIP 2.0 Grand Finale Finalist"
                Triple(
                    "One of Shubhr's key achievements is being an $desc — placing in the top teams out of 2000+ participating engineering teams nationwide.",
                    "View Achievements →",
                    AssistantActionTarget.Experience
                )
            }

            query.contains("who") || query.contains("about") || query.contains("shubhr") || query.contains("bio") -> {
                Triple(
                    "Shubhr Modh is an Android & Kotlin Multiplatform Developer focused on building fast, scalable mobile applications with thoughtful user experiences and solid engineering foundations.",
                    "Explore Work →",
                    AssistantActionTarget.Projects
                )
            }

            else -> {
                Triple(
                    "Shubhr Modh is an Android & KMP Developer skilled in Kotlin, Jetpack Compose, Navigation 3, and Clean Architecture. Feel free to ask about his experience, skills, projects, or contact details!",
                    "Explore Portfolio →",
                    AssistantActionTarget.Projects
                )
            }
        }

        return AssistantChatMessage(
            id = "msg_${userPrompt.hashCode()}",
            sender = AssistantSender.Assistant,
            text = responseText,
            timestampMs = 0L,
            actionLabel = actionLabel,
            actionTarget = actionTarget
        )
    }
}
