package com.app.shubhrmodh.core

import kotlinx.serialization.Serializable

@Serializable
enum class ProblemCategory(val displayName: String) {
    General("General Problem"),
    SoftwareArchitecture("Software Architecture"),
    DebuggingAndTriage("Debugging & Triage"),
    AlgorithmDesign("Algorithm Design"),
    ProductStrategy("Product Strategy"),
    SystemDesign("System Design")
}

@Serializable
enum class ReasoningStage(val label: String) {
    InputSubmitted("Problem Received"),
    FramingProblem("Framing & Analyzing Constraints..."),
    DecomposingSteps("Decomposing Sub-Problems..."),
    EvaluatingOptions("Evaluating Solutions & Trade-offs..."),
    GeneratingActionPlan("Synthesizing Action Plan..."),
    Completed("Solution Resolved"),
    Failed("Analysis Interrupted")
}

@Serializable
data class ProblemSubmission(
    val id: String,
    val prompt: String,
    val category: ProblemCategory = ProblemCategory.General,
    val contextNotes: String = "",
    val timestampMs: Long = 0L
)

@Serializable
data class ProblemFraming(
    val summary: String,
    val coreObjective: String,
    val constraints: List<String> = emptyList(),
    val assumptions: List<String> = emptyList()
)

@Serializable
data class SolutionOption(
    val optionId: String,
    val title: String,
    val approachDescription: String,
    val pros: List<String>,
    val cons: List<String>,
    val complexity: String,
    val confidenceScore: Float // Range: 0.0 to 1.0
)

@Serializable
enum class StepStatus {
    Pending,
    Analyzing,
    Resolved,
    Skipped
}

@Serializable
data class DecomposedStep(
    val stepNumber: Int,
    val title: String,
    val objective: String,
    val reasoningOptions: List<SolutionOption>,
    val selectedOptionId: String? = null,
    val status: StepStatus = StepStatus.Pending
)

@Serializable
data class ActionableItem(
    val stepIndex: Int,
    val title: String,
    val detailedInstructions: String,
    val codeSnippet: String? = null,
    val validationCheck: String? = null,
    val isCompleted: Boolean = false
)

@Serializable
data class ProblemResolutionPlan(
    val problemId: String,
    val framing: ProblemFraming,
    val steps: List<DecomposedStep>,
    val actionItems: List<ActionableItem>,
    val executiveSummary: String,
    val currentStage: ReasoningStage = ReasoningStage.Completed,
    val errorMessage: String? = null
)
