package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material.icons.outlined.Replay
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.local.QuizAttemptEntity
import com.example.data.model.AnatomyRegion
import com.example.ui.ActiveQuizState
import com.example.ui.AnatomyUiState
import com.example.ui.components.CopyrightCornerBadge
import com.example.ui.components.TopScreenHeaderWithCopyright
import com.example.ui.theme.LocalSemanticColors
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun QuizScreen(
    state: AnatomyUiState,
    onSelectRegion: (AnatomyRegion?) -> Unit,
    onSelectLength: (Int) -> Unit,
    onStartQuiz: () -> Unit,
    onStartMissedQuiz: () -> Unit,
    onAnswerOption: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onRetryWrong: () -> Unit,
    onExitQuiz: () -> Unit,
    onCopyrightClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activeQuiz = state.activeQuiz
    if (activeQuiz != null) {
        if (activeQuiz.isFinished) {
            QuizResultsView(
                quiz = activeQuiz,
                onRetryWrong = onRetryWrong,
                onDone = onExitQuiz,
                onCopyrightClick = onCopyrightClick,
                modifier = modifier
            )
        } else {
            ActiveQuizView(
                quiz = activeQuiz,
                onSelectOption = onAnswerOption,
                onNext = onNextQuestion,
                onExit = onExitQuiz,
                onCopyrightClick = onCopyrightClick,
                modifier = modifier
            )
        }
        return
    }

    val availableCount = if (state.quizRegionFilter == null) {
        state.allQuestions.size
    } else {
        state.allQuestions.count { it.region == state.quizRegionFilter }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            TopScreenHeaderWithCopyright(
                eyebrow = "Exam & Viva Practice",
                title = "MCQ Practice",
                onCopyrightClick = onCopyrightClick
            )
        }

        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = "Configure Quiz",
                        style = MaterialTheme.typography.headlineSmall
                    )

                    Text(
                        text = "Region",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = state.quizRegionFilter == null,
                                onClick = { onSelectRegion(null) },
                                label = { Text("All (${state.allQuestions.size})") }
                            )
                        }
                        items(AnatomyRegion.entries) { region ->
                            FilterChip(
                                selected = state.quizRegionFilter == region,
                                onClick = { onSelectRegion(region) },
                                label = { Text(region.shortTitle) }
                            )
                        }
                    }

                    Text(
                        text = "Questions",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(5, 10, 15, availableCount).distinct().forEach { len ->
                            val label = if (len == availableCount && len > 15) "All ($len)" else "$len"
                            FilterChip(
                                selected = state.quizLength == len || (state.quizLength > availableCount && len == availableCount),
                                onClick = { onSelectLength(len) },
                                label = { Text(label) }
                            )
                        }
                    }

                    Button(
                        onClick = onStartQuiz,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("start_quiz_button")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Start Practice Session")
                    }

                    if (state.missedQuestionIds.isNotEmpty()) {
                        OutlinedButton(
                            onClick = onStartMissedQuiz,
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("practice_missed_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Replay,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Retry Missed Questions (${state.missedQuestionIds.size})",
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                }
            }
        }

        if (state.quizAttempts.isNotEmpty()) {
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.History,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = "Recent Attempts",
                        style = MaterialTheme.typography.headlineSmall
                    )
                }
            }

            items(state.quizAttempts.take(8), key = { it.id }) { attempt ->
                QuizAttemptCard(attempt)
            }
        } else {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatMiniCard(
                        label = "Total MCQs",
                        value = "${state.allQuestions.size}",
                        modifier = Modifier.weight(1f)
                    )
                    StatMiniCard(
                        label = "Best Score",
                        value = "${state.bestQuizPercent}%",
                        modifier = Modifier.weight(1f)
                    )
                    StatMiniCard(
                        label = "Accuracy",
                        value = "${state.overallAccuracyPercent}%",
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun StatMiniCard(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.primary)
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun QuizAttemptCard(attempt: QuizAttemptEntity) {
    val pct = if (attempt.totalQuestions == 0) 0 else (attempt.correctAnswers * 100) / attempt.totalQuestions
    val semantic = LocalSemanticColors.current
    val dateStr = SimpleDateFormat("dd MMM · hh:mm a", Locale.getDefault()).format(Date(attempt.timestamp))
    val scoreColor = when {
        pct >= 75 -> semantic.success
        pct >= 50 -> MaterialTheme.colorScheme.tertiary
        else -> MaterialTheme.colorScheme.secondary
    }

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(attempt.regionFilter, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = dateStr,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "$pct%",
                    style = MaterialTheme.typography.titleLarge,
                    color = scoreColor
                )
                Text(
                    text = "${attempt.correctAnswers}/${attempt.totalQuestions} correct",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun ActiveQuizView(
    quiz: ActiveQuizState,
    onSelectOption: (Int) -> Unit,
    onNext: () -> Unit,
    onExit: () -> Unit,
    onCopyrightClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onExit)
    val q = quiz.currentQuestion ?: return
    val selected = quiz.selectedAnswers[q.id]
    val answered = selected != null
    val semantic = LocalSemanticColors.current
    val optionLetters = listOf("A", "B", "C", "D")
    val progress = (quiz.currentIndex + 1).toFloat() / quiz.questions.size.toFloat()

    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = onExit,
                    modifier = Modifier.testTag("quiz_exit_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = "Exit quiz"
                    )
                }
                Text(
                    text = "${quiz.currentIndex + 1} / ${quiz.questions.size}",
                    style = MaterialTheme.typography.titleMedium
                )
            }
            CopyrightCornerBadge(onClick = onCopyrightClick)
        }

        LinearProgressIndicator(
            progress = { progress },
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            strokeCap = StrokeCap.Round,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(6.dp)
                .clip(RoundedCornerShape(999.dp))
        )

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Text(
                            text = q.region.shortTitle,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerHigh
                    ) {
                        Text(
                            text = q.difficulty,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = q.prompt,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            items(q.options.size) { index ->
                val isCorrect = index == q.correctIndex
                val isPicked = index == selected
                val bgColor = when {
                    !answered -> MaterialTheme.colorScheme.surface
                    isCorrect -> semantic.successContainer
                    isPicked && !isCorrect -> MaterialTheme.colorScheme.secondaryContainer
                    else -> MaterialTheme.colorScheme.surfaceContainerLow
                }
                val borderColor = when {
                    !answered -> MaterialTheme.colorScheme.outlineVariant
                    isCorrect -> semantic.success
                    isPicked && !isCorrect -> MaterialTheme.colorScheme.secondary
                    else -> MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                }

                Card(
                    onClick = { if (!answered) onSelectOption(index) },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = bgColor),
                    border = BorderStroke(if (answered && (isCorrect || isPicked)) 1.6.dp else 1.dp, borderColor),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("quiz_option_$index")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(30.dp)
                                .clip(CircleShape)
                                .background(
                                    when {
                                        answered && isCorrect -> semantic.success
                                        answered && isPicked -> MaterialTheme.colorScheme.secondary
                                        else -> MaterialTheme.colorScheme.surfaceContainerHigh
                                    }
                                )
                        ) {
                            Text(
                                text = optionLetters[index],
                                style = MaterialTheme.typography.labelLarge,
                                color = if (answered && (isCorrect || isPicked)) MaterialTheme.colorScheme.onPrimary
                                else MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Text(
                            text = q.options[index],
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                        if (answered && isCorrect) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = "Correct answer",
                                tint = semantic.success
                            )
                        } else if (answered && isPicked && !isCorrect) {
                            Icon(
                                imageVector = Icons.Filled.Cancel,
                                contentDescription = "Incorrect answer",
                                tint = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                }
            }

            item {
                AnimatedVisibility(visible = answered) {
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = if (selected == q.correctIndex) "Correct! Explanation" else "Explanation",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                            Text(
                                text = q.explanation,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }
                    }
                }
            }
        }

        Surface(
            tonalElevation = 2.dp,
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
                Button(
                    onClick = onNext,
                    enabled = answered,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("quiz_next_button")
                ) {
                    val isLast = quiz.currentIndex + 1 == quiz.questions.size
                    Text(if (isLast) "Finish & View Score" else "Next Question")
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun QuizResultsView(
    quiz: ActiveQuizState,
    onRetryWrong: () -> Unit,
    onDone: () -> Unit,
    onCopyrightClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onDone)
    val total = quiz.questions.size
    val correct = quiz.correctCount
    val pct = if (total == 0) 0 else (correct * 100) / total
    val semantic = LocalSemanticColors.current
    val ringColor = when {
        pct >= 75 -> semantic.success
        pct >= 50 -> MaterialTheme.colorScheme.tertiary
        else -> MaterialTheme.colorScheme.secondary
    }
    val trackColor = MaterialTheme.colorScheme.surfaceContainerHigh

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            CopyrightCornerBadge(onClick = onCopyrightClick)
        }

        Spacer(modifier = Modifier.weight(1f))

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.size(164.dp)
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawArc(
                    color = trackColor,
                    startAngle = -90f,
                    sweepAngle = 360f,
                    useCenter = false,
                    style = Stroke(width = 16.dp.toPx(), cap = StrokeCap.Round)
                )
                drawArc(
                    color = ringColor,
                    startAngle = -90f,
                    sweepAngle = 360f * (pct / 100f),
                    useCenter = false,
                    style = Stroke(width = 16.dp.toPx(), cap = StrokeCap.Round)
                )
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "$pct%",
                    style = MaterialTheme.typography.displaySmall,
                    color = ringColor
                )
                Text(
                    text = "$correct / $total",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(22.dp))
        Text(
            text = when {
                pct >= 80 -> "Exam Ready Performance!"
                pct >= 60 -> "Solid Progress — Keep Revising"
                else -> "Good Practice — Review Missed Notes"
            },
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "${quiz.title} · Attempt saved offline",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.weight(1f))

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (quiz.missedIds.isNotEmpty()) {
                OutlinedButton(
                    onClick = onRetryWrong,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("results_retry_wrong_button")
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Replay,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Retry ${quiz.missedIds.size} Missed Questions")
                }
            }
            Button(
                onClick = onDone,
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("results_done_button")
            ) {
                Text("Back to Quiz Hub")
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
    }
}
