package com.app.shubhrmodh.components.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.shubhrmodh.assistant.ProblemSolverEngine
import com.app.shubhrmodh.components.CustomIcons
import com.app.shubhrmodh.components.motion.MotionCollapsingHeader
import com.app.shubhrmodh.core.*
import com.app.shubhrmodh.theme.*
import kotlinx.coroutines.launch

@Composable
fun ProblemSolverScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    val scope = rememberCoroutineScope()

    var promptInput by remember { mutableStateOf("") }
    var contextInput by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(ProblemCategory.General) }

    var currentPlan by remember { mutableStateOf<ProblemResolutionPlan?>(null) }
    var isAnalyzing by remember { mutableStateOf(false) }
    var expandedStepNumber by remember { mutableStateOf<Int?>(1) }

    val samplePresets = remember {
        listOf(
            "Fix dropped frames & memory leaks in LazyColumn list",
            "Design offline-first state sync with Room & Ktor",
            "Decompose legacy Android XML View into Jetpack Compose",
            "Optimize database queries for high-concurrency mobile apps"
        )
    }

    fun startAnalysis(inputPrompt: String) {
        if (inputPrompt.isBlank()) return
        isAnalyzing = true
        currentPlan = null
        scope.launch {
            val timestamp = (100000..999999).random().toLong()
            val submission = ProblemSubmission(
                id = "prob_$timestamp",
                prompt = inputPrompt,
                category = selectedCategory,
                contextNotes = contextInput,
                timestampMs = timestamp
            )
            ProblemSolverEngine.analyzeProblem(submission).collect { plan ->
                currentPlan = plan
                if (plan.currentStage == ReasoningStage.Completed || plan.currentStage == ReasoningStage.Failed) {
                    isAnalyzing = false
                }
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(AndroidDarkBg)
    ) {
        MotionCollapsingHeader(
            title = "AI Problem Solver",
            subtitle = "Deconstruct • Reason • Resolve",
            icon = CustomIcons.Brain,
            scrollOffsetProvider = { scrollState.value },
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Category Chips Row
            Text(
                text = "PROBLEM DOMAIN CATEGORY",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = AndroidSoftGrey,
                    letterSpacing = 1.sp
                )
            )

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(ProblemCategory.entries) { cat ->
                    val isSelected = cat == selectedCategory
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(if (isSelected) AndroidGreenDarkContainer else AndroidCardDark)
                            .border(
                                width = 1.dp,
                                color = if (isSelected) AndroidGreenAccent else AndroidBorderDark,
                                shape = RoundedCornerShape(20.dp)
                            )
                            .clickable { selectedCategory = cat }
                            .padding(horizontal = 14.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = cat.displayName,
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = if (isSelected) AndroidGreenAccent else AndroidTextWhite,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                            )
                        )
                    }
                }
            }

            // Input Card
            Card(
                colors = CardDefaults.cardColors(containerColor = AndroidCardDark),
                border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(AndroidBorderDark)),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Describe your challenge",
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = AndroidTextWhite,
                            fontWeight = FontWeight.Bold
                        )
                    )

                    OutlinedTextField(
                        value = promptInput,
                        onValueChange = { promptInput = it },
                        placeholder = {
                            Text(
                                "e.g., How to decouple domain repository from UI state in Kotlin Multiplatform...",
                                color = AndroidSoftGrey
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 100.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = AndroidGreenAccent,
                            unfocusedBorderColor = AndroidBorderDark,
                            focusedTextColor = AndroidTextWhite,
                            unfocusedTextColor = AndroidTextWhite,
                            focusedContainerColor = AndroidCardInner,
                            unfocusedContainerColor = AndroidCardInner
                        ),
                        shape = RoundedCornerShape(12.dp)
                    )

                    OutlinedTextField(
                        value = contextInput,
                        onValueChange = { contextInput = it },
                        placeholder = {
                            Text(
                                "Optional constraints or context notes...",
                                color = AndroidSoftGrey
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = AndroidGreenAccent,
                            unfocusedBorderColor = AndroidBorderDark,
                            focusedTextColor = AndroidTextWhite,
                            unfocusedTextColor = AndroidTextWhite,
                            focusedContainerColor = AndroidCardInner,
                            unfocusedContainerColor = AndroidCardInner
                        ),
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true
                    )

                    // Quick Presets
                    Text(
                        text = "Quick Presets:",
                        style = MaterialTheme.typography.labelSmall.copy(color = AndroidSoftGrey)
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        samplePresets.take(2).forEach { preset ->
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(AndroidCardInner)
                                    .border(1.dp, AndroidBorderDark, RoundedCornerShape(8.dp))
                                    .clickable {
                                        promptInput = preset
                                    }
                                    .padding(8.dp)
                            ) {
                                Text(
                                    text = preset,
                                    maxLines = 2,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontSize = 11.sp,
                                        color = AndroidSoftGrey
                                    )
                                )
                            }
                        }
                    }

                    Button(
                        onClick = { startAnalysis(promptInput) },
                        enabled = promptInput.isNotBlank() && !isAnalyzing,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = AndroidGreenAccent,
                            contentColor = Color.Black,
                            disabledContainerColor = AndroidBorderDark,
                            disabledContentColor = AndroidSoftGrey
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        if (isAnalyzing) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                color = Color.Black,
                                strokeWidth = 2.dp
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Analyzing Problem...", fontWeight = FontWeight.Bold)
                        } else {
                            Text("Deconstruct & Resolve", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // Reasoning Progress Stage Indicator
            currentPlan?.let { plan ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = AndroidCardDark),
                    border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(AndroidBorderDark)),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "REASONING PIPELINE STAGE",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = AndroidGreenAccent,
                                    letterSpacing = 1.sp
                                )
                            )

                            Box(
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(if (plan.currentStage == ReasoningStage.Completed) AndroidGreenDarkContainer else AndroidCardInner)
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = plan.currentStage.label,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontSize = 11.sp,
                                        color = if (plan.currentStage == ReasoningStage.Completed) AndroidGreenAccent else AndroidSoftGrey,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                            }
                        }

                        Text(
                            text = plan.executiveSummary,
                            style = MaterialTheme.typography.bodyMedium.copy(color = AndroidTextWhite)
                        )

                        // Problem Framing Summary
                        if (plan.framing.summary.isNotBlank()) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(AndroidCardInner)
                                    .padding(12.dp)
                            ) {
                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(
                                        text = "Core Objective:",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = AndroidGreenAccent,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                    Text(
                                        text = plan.framing.coreObjective,
                                        style = MaterialTheme.typography.bodySmall.copy(color = AndroidTextWhite)
                                    )

                                    if (plan.framing.constraints.isNotEmpty()) {
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = "Key Constraints:",
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                color = AndroidSoftGrey,
                                                fontWeight = FontWeight.Bold
                                            )
                                        )
                                        plan.framing.constraints.forEach { constraint ->
                                            Text(
                                                text = "• $constraint",
                                                style = MaterialTheme.typography.bodySmall.copy(
                                                    fontSize = 11.sp,
                                                    color = AndroidSoftGrey
                                                )
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Decomposed Steps & Solution Options Accordion
                if (plan.steps.isNotEmpty()) {
                    Text(
                        text = "DECOMPOSED SUB-PROBLEMS & REASONING",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = AndroidSoftGrey,
                            letterSpacing = 1.sp
                        )
                    )

                    plan.steps.forEach { step ->
                        val isExpanded = expandedStepNumber == step.stepNumber
                        Card(
                            colors = CardDefaults.cardColors(containerColor = AndroidCardDark),
                            border = CardDefaults.outlinedCardBorder().copy(
                                brush = androidx.compose.ui.graphics.SolidColor(
                                    if (isExpanded) AndroidGreenAccent else AndroidBorderDark
                                )
                            ),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .animateContentSize()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            expandedStepNumber = if (isExpanded) null else step.stepNumber
                                        }
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = Modifier
                                                .size(28.dp)
                                                .clip(CircleShape)
                                                .background(AndroidGreenDarkContainer)
                                                .border(1.dp, AndroidGreenAccent, CircleShape)
                                        ) {
                                            Text(
                                                text = "${step.stepNumber}",
                                                style = MaterialTheme.typography.bodySmall.copy(
                                                    color = AndroidGreenAccent,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            )
                                        }

                                        Column {
                                            Text(
                                                text = step.title,
                                                style = MaterialTheme.typography.titleSmall.copy(
                                                    color = AndroidTextWhite,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            )
                                            Text(
                                                text = step.objective,
                                                style = MaterialTheme.typography.bodySmall.copy(
                                                    fontSize = 11.sp,
                                                    color = AndroidSoftGrey
                                                )
                                            )
                                        }
                                    }

                                    Text(
                                        text = if (isExpanded) "▲" else "▼",
                                        color = AndroidSoftGrey,
                                        fontSize = 12.sp
                                    )
                                }

                                if (isExpanded) {
                                    HorizontalDivider(color = AndroidBorderDark, thickness = 1.dp)

                                    Text(
                                        text = "Evaluated Approach Options:",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = AndroidGreenAccent,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )

                                    step.reasoningOptions.forEach { option ->
                                        val isSelected = option.optionId == step.selectedOptionId
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clip(RoundedCornerShape(10.dp))
                                                .background(if (isSelected) AndroidGreenDarkContainer else AndroidCardInner)
                                                .border(
                                                    width = 1.dp,
                                                    color = if (isSelected) AndroidGreenAccent else AndroidBorderDark,
                                                    shape = RoundedCornerShape(10.dp)
                                                )
                                                .clickable {
                                                    currentPlan = ProblemSolverEngine.updateSelectedOption(
                                                        currentPlan = plan,
                                                        stepNumber = step.stepNumber,
                                                        newOptionId = option.optionId
                                                    )
                                                }
                                                .padding(12.dp)
                                        ) {
                                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                                Row(
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.SpaceBetween,
                                                    modifier = Modifier.fillMaxWidth()
                                                ) {
                                                    Text(
                                                        text = option.title,
                                                        style = MaterialTheme.typography.bodyMedium.copy(
                                                            color = if (isSelected) AndroidGreenAccent else AndroidTextWhite,
                                                            fontWeight = FontWeight.Bold
                                                        )
                                                    )
                                                    Text(
                                                        text = "${(option.confidenceScore * 100).toInt()}% Confidence",
                                                        style = MaterialTheme.typography.labelSmall.copy(
                                                            fontSize = 10.sp,
                                                            color = AndroidGreenAccent
                                                        )
                                                    )
                                                }

                                                Text(
                                                    text = option.approachDescription,
                                                    style = MaterialTheme.typography.bodySmall.copy(
                                                        fontSize = 12.sp,
                                                        color = AndroidTextWhite
                                                    )
                                                )

                                                Row(
                                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                                    modifier = Modifier.fillMaxWidth()
                                                ) {
                                                    Column(modifier = Modifier.weight(1f)) {
                                                        Text(
                                                            text = "Pros:",
                                                            style = MaterialTheme.typography.labelSmall.copy(
                                                                fontSize = 10.sp,
                                                                color = AndroidGreenAccent
                                                            )
                                                        )
                                                        option.pros.forEach { pro ->
                                                            Text(
                                                                text = "✓ $pro",
                                                                style = MaterialTheme.typography.bodySmall.copy(
                                                                    fontSize = 10.sp,
                                                                    color = AndroidSoftGrey
                                                                )
                                                            )
                                                        }
                                                    }
                                                    Column(modifier = Modifier.weight(1f)) {
                                                        Text(
                                                            text = "Trade-offs:",
                                                            style = MaterialTheme.typography.labelSmall.copy(
                                                                fontSize = 10.sp,
                                                                color = AndroidSoftGrey
                                                            )
                                                        )
                                                        option.cons.forEach { con ->
                                                            Text(
                                                                text = "• $con",
                                                                style = MaterialTheme.typography.bodySmall.copy(
                                                                    fontSize = 10.sp,
                                                                    color = AndroidSoftGrey
                                                                )
                                                            )
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Actionable Resolution Plan Checklist
                if (plan.actionItems.isNotEmpty()) {
                    Text(
                        text = "ACTIONABLE RESOLUTION CHECKLIST",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = AndroidGreenAccent,
                            letterSpacing = 1.sp
                        )
                    )

                    Card(
                        colors = CardDefaults.cardColors(containerColor = AndroidCardDark),
                        border = CardDefaults.outlinedCardBorder().copy(
                            brush = androidx.compose.ui.graphics.SolidColor(AndroidGreenAccent)
                        ),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            plan.actionItems.forEachIndexed { idx, item ->
                                var itemChecked by remember(item) { mutableStateOf(item.isCompleted) }

                                Column(
                                    verticalArrangement = Arrangement.spacedBy(6.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Checkbox(
                                            checked = itemChecked,
                                            onCheckedChange = { itemChecked = it },
                                            colors = CheckboxDefaults.colors(
                                                checkedColor = AndroidGreenAccent,
                                                checkmarkColor = Color.Black,
                                                uncheckedColor = AndroidSoftGrey
                                            )
                                        )

                                        Text(
                                            text = item.title,
                                            style = MaterialTheme.typography.bodyMedium.copy(
                                                color = if (itemChecked) AndroidSoftGrey else AndroidTextWhite,
                                                fontWeight = FontWeight.Bold
                                            )
                                        )
                                    }

                                    Text(
                                        text = item.detailedInstructions,
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            fontSize = 12.sp,
                                            color = AndroidSoftGrey
                                        ),
                                        modifier = Modifier.padding(start = 36.dp)
                                    )

                                    item.codeSnippet?.let { snippet ->
                                        Box(
                                            modifier = Modifier
                                                .padding(start = 36.dp)
                                                .fillMaxWidth()
                                                .clip(RoundedCornerShape(8.dp))
                                                .background(AndroidCardInner)
                                                .border(1.dp, AndroidBorderDark, RoundedCornerShape(8.dp))
                                                .padding(10.dp)
                                        ) {
                                            Text(
                                                text = snippet,
                                                fontFamily = FontFamily.Monospace,
                                                fontSize = 11.sp,
                                                color = AndroidGreenAccent
                                            )
                                        }
                                    }

                                    item.validationCheck?.let { valCheck ->
                                        Text(
                                            text = "Verification: $valCheck",
                                            style = MaterialTheme.typography.bodySmall.copy(
                                                fontSize = 11.sp,
                                                color = AndroidGreenAccent,
                                                fontWeight = FontWeight.Medium
                                            ),
                                            modifier = Modifier.padding(start = 36.dp)
                                        )
                                    }

                                    if (idx < plan.actionItems.size - 1) {
                                        HorizontalDivider(
                                            color = AndroidBorderDark,
                                            thickness = 1.dp,
                                            modifier = Modifier.padding(top = 8.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
