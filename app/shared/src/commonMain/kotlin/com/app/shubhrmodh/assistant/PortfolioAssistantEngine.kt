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

object PortfolioAssistantEngine {
    private val repository = PortfolioRepository

    fun getInitialGreeting(): AssistantChatMessage {
        return AssistantChatMessage(
            id = "greeting",
            sender = AssistantSender.Assistant,
            text = "Hi! I'm ${repository.contact.name}'s Portfolio Assistant — an interactive guide to explore his experience, technical stack, projects, education, and contact details. What would you like to know?"
        )
    }

    fun generateResponse(userPrompt: String): AssistantChatMessage {
        val query = userPrompt.trim().lowercase()

        val (responseText, actionLabel, actionTarget) = when {
            query.contains("experience") || query.contains("job") || query.contains("work") || query.contains(
                "company"
            ) || query.contains("career") || query.contains("history") -> {
                val expSummary =
                    repository.experiences.joinToString("\n• ") { "${it.role} at ${it.company} (${it.period})" }
                Triple(
                    "${repository.contact.name} has 2+ years of hands-on experience in production mobile engineering:\n\n• $expSummary\n\n${repository.contact.summary}",
                    "View Full Experience →",
                    AssistantActionTarget.Experience
                )
            }

            query.contains("project") || query.contains("fieldsync") || query.contains("shopflow") || query.contains(
                "app"
            ) || query.contains("built") -> {
                val projectDetails = repository.projects.joinToString("\n• ") {
                    val coverageInfo =
                        if (!it.testCoverage.isNullOrBlank()) " [Test Coverage: ${it.testCoverage}]" else ""
                    "${it.name}: ${it.subtitle} (${it.category})$coverageInfo"
                }
                Triple(
                    "Featured Engineering Projects:\n\n• $projectDetails\n\nSelect a project to explore code repositories, evidence, and architecture documentation.",
                    "Explore Projects →",
                    AssistantActionTarget.Projects
                )
            }

            query.contains("skill") || query.contains("tech") || query.contains("stack") || query.contains(
                "kotlin"
            ) || query.contains("compose") || query.contains("architecture") || query.contains("language") -> {
                val categoryBreakdown = repository.skillCategories.joinToString("\n• ") {
                    "${it.title}: ${
                        it.skills.take(5).joinToString(", ")
                    }"
                }
                Triple(
                    "Primary Technical Capabilities:\n\n• $categoryBreakdown",
                    "View Skills Matrix →",
                    AssistantActionTarget.Skills
                )
            }

            query.contains("contact") || query.contains("email") || query.contains("reach") || query.contains(
                "hire"
            ) || query.contains("interview") || query.contains("recruiter") || query.contains("phone") -> {
                val c = repository.contact
                Triple(
                    "Contact & Outreach Details:\n\n• Email: ${c.email}\n• Phone: ${c.phone}\n• Location: ${c.location}\n• Portfolio: ${c.portfolioUrl}\n• GitHub: ${c.githubUrl}\n• LinkedIn: ${c.linkedinUrl}\n\nAvailable for full-time Android and Kotlin Multiplatform engineering opportunities.",
                    "Get in Touch →",
                    AssistantActionTarget.Contact
                )
            }

            query.contains("education") || query.contains("degree") || query.contains("college") || query.contains(
                "university"
            ) || query.contains("cgpa") -> {
                val edu = repository.education
                Triple(
                    "${repository.contact.name} holds a ${edu.degree} from ${edu.institution} (${edu.period}) with ${edu.cgpa}.",
                    "View About & Education →",
                    AssistantActionTarget.Contact
                )
            }

            query.contains("achievement") || query.contains("award") || query.contains("hackathon") || query.contains(
                "ssip"
            ) -> {
                val ach = repository.achievements.firstOrNull()
                val desc =
                    if (ach != null) "${ach.title} for ${ach.project} (${ach.description})" else "SSIP 2.0 Grand Finale Finalist"
                Triple(
                    "Key Achievement: $desc",
                    "View Achievements →",
                    AssistantActionTarget.Experience
                )
            }

            query.contains("who") || query.contains("about") || query.contains("shubhr") || query.contains(
                "bio"
            ) -> {
                val c = repository.contact
                Triple(
                    "${c.name} — ${c.title}\n${c.headline}\n\n${c.summary}",
                    "Explore Work →",
                    AssistantActionTarget.Projects
                )
            }

            else -> {
                val c = repository.contact
                Triple(
                    "${c.name} is an ${c.title}. Feel free to ask about his work experience, engineering projects, technical stack, or contact details!",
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
