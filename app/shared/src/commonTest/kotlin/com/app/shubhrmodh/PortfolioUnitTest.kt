package com.app.shubhrmodh

import com.app.shubhrmodh.assistant.PortfolioAssistantEngine
import com.app.shubhrmodh.assistant.AssistantSender
import com.app.shubhrmodh.data.PortfolioRepository
import com.app.shubhrmodh.navigation.Nav3BackStack
import com.app.shubhrmodh.navigation.NavKey
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class PortfolioUnitTest {

    @Test
    fun testPortfolioRepositoryData() {
        val contact = PortfolioRepository.contact
        assertEquals("Shubhr Modh", contact.name)
        assertEquals("modhshubhr53@gmail.com", contact.email)
        assertNotNull(PortfolioRepository.education)

        val projects = PortfolioRepository.projects
        assertTrue(projects.isNotEmpty(), "Projects should not be empty")
        assertEquals(4, projects.size)
        assertTrue(projects.any { it.name == "ShopFlow" })
        assertTrue(projects.any { it.name == "FieldSync" })
        assertTrue(projects.any { it.name == "VideoApp" })
        assertTrue(projects.any { it.name == "Clink" })

        val experiences = PortfolioRepository.experiences
        assertTrue(experiences.isNotEmpty(), "Experiences should not be empty")

        val skillCategories = PortfolioRepository.skillCategories
        assertTrue(skillCategories.isNotEmpty(), "Skill categories should not be empty")
    }

    @Test
    fun testPortfolioReactiveFlows() {
        val projectsFlow = PortfolioRepository.observeProjects()
        assertNotNull(projectsFlow)
        val contactFlow = PortfolioRepository.observeContact()
        assertNotNull(contactFlow)
        val expFlow = PortfolioRepository.observeExperiences()
        assertNotNull(expFlow)
    }

    @Test
    fun testPortfolioAssistantEngineResponses() {
        val greeting = PortfolioAssistantEngine.getInitialGreeting()
        assertEquals(AssistantSender.Assistant, greeting.sender)
        assertTrue(greeting.text.contains("Portfolio Assistant"))

        val expResponse = PortfolioAssistantEngine.generateResponse("experience")
        assertEquals(AssistantSender.Assistant, expResponse.sender)
        assertTrue(expResponse.text.contains("experience"))

        val projResponse = PortfolioAssistantEngine.generateResponse("project")
        assertEquals(AssistantSender.Assistant, projResponse.sender)
        assertTrue(projResponse.text.contains("ShopFlow"))

        val skillResponse = PortfolioAssistantEngine.generateResponse("skills")
        assertEquals(AssistantSender.Assistant, skillResponse.sender)
        assertTrue(skillResponse.text.contains("Kotlin"))

        val contactResponse = PortfolioAssistantEngine.generateResponse("contact")
        assertEquals(AssistantSender.Assistant, contactResponse.sender)
        assertTrue(contactResponse.text.contains("modhshubhr53@gmail.com"))

        val eduResponse = PortfolioAssistantEngine.generateResponse("education")
        assertEquals(AssistantSender.Assistant, eduResponse.sender)

        val hireResponse = PortfolioAssistantEngine.generateResponse("hire")
        assertEquals(AssistantSender.Assistant, hireResponse.sender)
    }

    @Test
    fun testNav3BackStack() {
        val backStack = Nav3BackStack(NavKey.WebPortfolio)
        assertEquals(NavKey.WebPortfolio, backStack.current)
        assertEquals(false, backStack.canGoBack)

        backStack.navigateTo(NavKey.Home)
        assertEquals(NavKey.Home, backStack.current)
        assertEquals(true, backStack.canGoBack)

        backStack.pop()
        assertEquals(NavKey.WebPortfolio, backStack.current)
    }

    @Test
    fun testPortfolioRepositoryItems() {
        assertTrue(PortfolioRepository.projects.isNotEmpty())
        assertTrue(PortfolioRepository.experiences.isNotEmpty())
        assertTrue(PortfolioRepository.skillCategories.isNotEmpty())
        assertTrue(PortfolioRepository.achievements.isNotEmpty())
    }

    @Test
    fun testProblemSolverDomainAndEngine() {
        val submission = com.app.shubhrmodh.core.ProblemSubmission(
            id = "test_prob_1",
            prompt = "Optimize database queries for high concurrency",
            category = com.app.shubhrmodh.core.ProblemCategory.SoftwareArchitecture,
            contextNotes = "High read throughput required",
            timestampMs = 12345L
        )

        assertEquals("test_prob_1", submission.id)
        assertEquals(com.app.shubhrmodh.core.ProblemCategory.SoftwareArchitecture, submission.category)

        val optionA = com.app.shubhrmodh.core.SolutionOption(
            optionId = "opt_a",
            title = "Strict Data Contracts",
            approachDescription = "Use sealed classes",
            pros = listOf("Safety"),
            cons = listOf("Overhead"),
            complexity = "O(1)",
            confidenceScore = 0.95f
        )
        val optionB = com.app.shubhrmodh.core.SolutionOption(
            optionId = "opt_b",
            title = "Dynamic Schema",
            approachDescription = "Use maps",
            pros = listOf("Flexibility"),
            cons = listOf("No safety"),
            complexity = "O(N)",
            confidenceScore = 0.70f
        )

        val step1 = com.app.shubhrmodh.core.DecomposedStep(
            stepNumber = 1,
            title = "Domain Boundaries",
            objective = "Define contracts",
            reasoningOptions = listOf(optionA, optionB),
            selectedOptionId = "opt_a",
            status = com.app.shubhrmodh.core.StepStatus.Resolved
        )

        val initialPlan = com.app.shubhrmodh.core.ProblemResolutionPlan(
            problemId = submission.id,
            framing = com.app.shubhrmodh.core.ProblemFraming(
                summary = "Framing test",
                coreObjective = "Objective test"
            ),
            steps = listOf(step1),
            actionItems = emptyList(),
            executiveSummary = "Initial test summary",
            currentStage = com.app.shubhrmodh.core.ReasoningStage.Completed
        )

        val updatedPlan = com.app.shubhrmodh.assistant.ProblemSolverEngine.updateSelectedOption(
            currentPlan = initialPlan,
            stepNumber = 1,
            newOptionId = "opt_b"
        )

        val updatedStep = updatedPlan.steps.find { it.stepNumber == 1 }
        assertEquals("opt_b", updatedStep?.selectedOptionId)
        assertTrue(updatedPlan.actionItems.isNotEmpty(), "Updated plan should recalculate action items")
    }
}
