package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Timer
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
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.localization.LocalizedStrings
import com.example.model.AppLanguage
import com.example.model.BookmarkRecord
import com.example.model.DifficultyLevel
import com.example.model.IslamicCategory
import com.example.model.QuizMode
import com.example.model.QuizSessionState
import com.example.model.QuizSummary
import com.example.ui.theme.AuthenticityBadge
import com.example.ui.theme.CorrectContainerLight
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.IncorrectContainerLight
import com.example.ui.theme.IncorrectRed
import com.example.ui.theme.WarningAmber

@Composable
fun QuizSetupScreen(
    strings: LocalizedStrings,
    language: AppLanguage,
    categories: List<IslamicCategory>,
    onStartQuiz: (QuizMode, String, DifficultyLevel) -> Unit
) {
    var selectedCategory by remember { mutableStateOf("all") }
    var selectedLevel by remember { mutableStateOf(DifficultyLevel.MIXED) }

    val modes = listOf(
        Triple(QuizMode.QUICK, strings.quickQuiz, strings.quickQuizDesc),
        Triple(QuizMode.STANDARD, strings.standardQuiz, strings.standardQuizDesc),
        Triple(QuizMode.CHALLENGE, strings.challengeQuiz, strings.challengeQuizDesc),
        Triple(QuizMode.RANDOM, strings.randomQuiz, strings.randomQuizDesc),
        Triple(QuizMode.DAILY, strings.dailyIslamicQuestion, strings.dailyChallenge)
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(
                text = strings.startQuiz,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
        }

        item {
            Text(
                text = strings.difficultyLabel,
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(Modifier.height(6.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(DifficultyLevel.entries) { lvl ->
                    FilterChip(
                        selected = selectedLevel == lvl,
                        onClick = { selectedLevel = lvl },
                        label = { Text(strings.difficultyTitle(lvl)) },
                        modifier = Modifier.testTag("quiz_level_${lvl.code}")
                    )
                }
            }
        }

        item {
            Text(
                text = strings.selectCategory,
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(Modifier.height(6.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = selectedCategory == "all",
                        onClick = { selectedCategory = "all" },
                        label = { Text(strings.allCategories) },
                        modifier = Modifier.testTag("quiz_cat_all")
                    )
                }
                items(categories.filter { it.published }, key = { it.id }) { cat ->
                    FilterChip(
                        selected = selectedCategory == cat.id,
                        onClick = { selectedCategory = cat.id },
                        label = { Text("${cat.code}. ${cat.title(language)}") },
                        modifier = Modifier.testTag("quiz_cat_${cat.id}")
                    )
                }
            }
        }

        items(modes, key = { it.first.code }) { (mode, title, desc) ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        val effectiveMode = if (selectedCategory != "all" && mode == QuizMode.QUICK) {
                            QuizMode.CATEGORY
                        } else mode
                        onStartQuiz(effectiveMode, selectedCategory, selectedLevel)
                    }
                    .testTag("quiz_mode_card_${mode.code}"),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(text = title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                        Text(text = desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Surface(
                        shape = CircleShape,
                        color = EmeraldPrimary,
                        modifier = Modifier.size(42.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Filled.PlayArrow, contentDescription = title, tint = Color.White)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ActiveQuizScreen(
    session: QuizSessionState,
    strings: LocalizedStrings,
    language: AppLanguage,
    bookmarks: List<BookmarkRecord>,
    onToggleOption: (Int) -> Unit,
    onSubmitAnswer: () -> Unit,
    onNextOrFinish: () -> Unit,
    onToggleBookmark: (String, String) -> Unit,
    onSubmitReport: (String, String, String) -> Unit,
    onQuitQuiz: () -> Unit
) {
    BackHandler { onQuitQuiz() }

    val question = session.currentQuestion ?: return
    val isBookmarked = bookmarks.any { it.itemType == "question" && it.itemId == question.id }
    val lastResult = if (session.submittedCurrent) session.results.lastOrNull() else null
    var showReportDialog by remember { mutableStateOf(false) }

    val timerColor = when {
        session.secondsRemaining <= 5 -> IncorrectRed
        session.secondsRemaining <= 15 -> WarningAmber
        else -> EmeraldPrimary
    }

    val letters = listOf("A", "B", "C", "D")
    val options = question.options(language)
    val correctSet = question.correctIndices.map { it.toInt() }.toSet()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Top Header: Close + Progress + 59s Timer
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(
                onClick = onQuitQuiz,
                modifier = Modifier.testTag("quiz_quit_btn")
            ) {
                Icon(Icons.Filled.Close, contentDescription = strings.cancel)
            }

            Text(
                text = "${session.currentIndex + 1} / ${session.questions.size}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = { onToggleBookmark(question.id, question.categoryId) },
                    modifier = Modifier.testTag("quiz_bookmark_btn")
                ) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                        contentDescription = strings.bookmarkLabel,
                        tint = if (isBookmarked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurface
                    )
                }
                Surface(
                    shape = RoundedCornerShape(50),
                    color = timerColor.copy(alpha = 0.14f),
                    modifier = Modifier.testTag("quiz_timer_pill")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(Icons.Filled.Timer, contentDescription = null, tint = timerColor, modifier = Modifier.size(16.dp))
                        Text(
                            text = "${session.secondsRemaining}${strings.secondsLeft}",
                            style = MaterialTheme.typography.labelLarge,
                            color = timerColor,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        LinearProgressIndicator(
            progress = { session.secondsRemaining / 59f },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(50)),
            color = timerColor,
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )

        // Question Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AuthenticityBadge(label = question.authenticityGrade)
                    Text(
                        text = strings.difficultyTitle(DifficultyLevel.fromCode(question.level)),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                    text = question.questionText(language),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold
                )
                if (question.multiSelect) {
                    Text(
                        text = strings.multiSelectHint,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        // Options A, B, C, D
        options.forEachIndexed { idx, optText ->
            val letter = letters.getOrElse(idx) { "${idx + 1}" }
            val isSelected = idx in session.selectedIndices
            val isCorrectOpt = idx in correctSet

            val containerColor = when {
                !session.submittedCurrent && isSelected -> MaterialTheme.colorScheme.primaryContainer
                session.submittedCurrent && isCorrectOpt -> CorrectContainerLight
                session.submittedCurrent && isSelected && !isCorrectOpt -> IncorrectContainerLight
                else -> MaterialTheme.colorScheme.surface
            }
            val borderColor = when {
                !session.submittedCurrent && isSelected -> EmeraldPrimary
                session.submittedCurrent && isCorrectOpt -> CorrectGreen
                session.submittedCurrent && isSelected && !isCorrectOpt -> IncorrectRed
                else -> MaterialTheme.colorScheme.outlineVariant
            }
            val contentColor = when {
                session.submittedCurrent && isCorrectOpt -> Color(0xFF0A3D1D)
                session.submittedCurrent && isSelected && !isCorrectOpt -> Color(0xFF6B1414)
                !session.submittedCurrent && isSelected -> MaterialTheme.colorScheme.onPrimaryContainer
                else -> MaterialTheme.colorScheme.onSurface
            }

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable(enabled = !session.submittedCurrent) { onToggleOption(idx) }
                    .testTag("quiz_option_$idx"),
                shape = RoundedCornerShape(16.dp),
                color = containerColor,
                border = BorderStroke(width = if (isSelected || (session.submittedCurrent && isCorrectOpt)) 2.dp else 1.dp, color = borderColor)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = if (isSelected || (session.submittedCurrent && isCorrectOpt)) borderColor else MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = letter,
                                style = MaterialTheme.typography.labelLarge,
                                color = if (isSelected || (session.submittedCurrent && isCorrectOpt)) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Text(
                        text = optText,
                        style = MaterialTheme.typography.bodyLarge,
                        color = contentColor,
                        modifier = Modifier.weight(1f)
                    )
                    if (session.submittedCurrent && isCorrectOpt) {
                        Icon(Icons.Filled.CheckCircle, contentDescription = strings.correctFeedback, tint = CorrectGreen)
                    } else if (session.submittedCurrent && isSelected && !isCorrectOpt) {
                        Icon(Icons.Filled.Cancel, contentDescription = strings.incorrectFeedback, tint = IncorrectRed)
                    }
                }
            }
        }

        // Submit Button (before submission)
        if (!session.submittedCurrent) {
            Button(
                onClick = onSubmitAnswer,
                enabled = session.selectedIndices.isNotEmpty(),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary, contentColor = Color.White),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("quiz_submit_btn")
            ) {
                Text(strings.submitAnswer, style = MaterialTheme.typography.titleMedium)
            }
        }

        // Immediate Feedback + Explanation + Reliable Source Reference
        AnimatedVisibility(visible = session.submittedCurrent && lastResult != null) {
            if (lastResult != null) {
                val feedbackTitle = when {
                    lastResult.timedOut -> strings.timeExpiredFeedback
                    lastResult.correct -> strings.correctFeedback
                    else -> strings.incorrectFeedback
                }
                val feedbackBg = if (lastResult.correct) CorrectContainerLight else IncorrectContainerLight
                val feedbackTextColor = if (lastResult.correct) Color(0xFF0A3D1D) else Color(0xFF6B1414)

                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = feedbackBg)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = if (lastResult.correct) Icons.Filled.CheckCircle else Icons.Filled.Cancel,
                                    contentDescription = null,
                                    tint = if (lastResult.correct) CorrectGreen else IncorrectRed
                                )
                                Text(
                                    text = feedbackTitle,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = feedbackTextColor
                                )
                            }
                            Text(
                                text = "${strings.explanationLabel}: ${question.explanation(language)}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = feedbackTextColor
                            )
                            Text(
                                text = "${strings.sourceReferenceLabel}: ${question.sourceReference}",
                                style = MaterialTheme.typography.labelLarge,
                                color = feedbackTextColor
                            )
                            Text(
                                text = "${strings.authenticityLabel}: ${question.authenticityGrade} • ${strings.verifiedByLabel}: ${question.verifiedBy}",
                                style = MaterialTheme.typography.labelSmall,
                                color = feedbackTextColor.copy(alpha = 0.85f)
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = { showReportDialog = true },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.testTag("quiz_report_btn")
                        ) {
                            Icon(Icons.Filled.Flag, contentDescription = strings.reportMistake, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(strings.reportMistake)
                        }

                        Button(
                            onClick = onNextOrFinish,
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary, contentColor = Color.White),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("quiz_next_btn")
                        ) {
                            val isLast = session.currentIndex + 1 >= session.questions.size
                            Text(if (isLast) strings.finishQuiz else strings.nextQuestion)
                            Spacer(Modifier.width(6.dp))
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }
        }
    }

    if (showReportDialog) {
        ReportMistakeDialog(
            strings = strings,
            onDismiss = { showReportDialog = false },
            onSubmit = { reason ->
                onSubmitReport(question.id, question.questionText(language), reason)
                showReportDialog = false
            }
        )
    }
}

@Composable
fun QuizResultScreen(
    summary: QuizSummary,
    strings: LocalizedStrings,
    language: AppLanguage,
    onOpenLesson: (String) -> Unit,
    onRetake: () -> Unit,
    onDone: () -> Unit
) {
    BackHandler { onDone() }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.EmojiEvents,
                        contentDescription = null,
                        tint = EmeraldPrimary,
                        modifier = Modifier.size(44.dp)
                    )
                    Text(
                        text = strings.quizResultsTitle,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        text = "${summary.percentage}%",
                        style = MaterialTheme.typography.displaySmall,
                        fontWeight = FontWeight.Bold,
                        color = EmeraldPrimary
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        ResultStatChip(strings.totalScore, "${summary.correctCount}/${summary.totalQuestions}")
                        ResultStatChip(strings.correctAnswers, summary.correctCount.toString())
                        ResultStatChip(strings.incorrectAnswers, summary.incorrectCount.toString())
                        ResultStatChip(strings.timeUsedLabel, "${summary.timeUsedSeconds}s")
                    }
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onRetake,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("result_retake_btn")
                ) {
                    Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(strings.retakeQuiz)
                }
                Button(
                    onClick = onDone,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary, contentColor = Color.White),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("result_done_btn")
                ) {
                    Text(strings.backToHome)
                }
            }
        }

        if (summary.recommendedLessons.isNotEmpty()) {
            item {
                Text(
                    text = strings.recommendedLessons,
                    style = MaterialTheme.typography.titleLarge
                )
            }
            items(summary.recommendedLessons, key = { it.id }) { lesson ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenLesson(lesson.id) },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = null, tint = EmeraldPrimary)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(lesson.title(language), style = MaterialTheme.typography.titleSmall)
                            Text(
                                lesson.summary(language),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
                    }
                }
            }
        }

        item {
            Text(
                text = strings.reviewExplanations,
                style = MaterialTheme.typography.titleLarge
            )
        }

        items(summary.results, key = { it.question.id }) { item ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = if (item.correct) Icons.Filled.CheckCircle else Icons.Filled.Cancel,
                            contentDescription = null,
                            tint = if (item.correct) CorrectGreen else IncorrectRed,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = item.question.questionText(language),
                            style = MaterialTheme.typography.titleSmall,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Text(
                        text = "${strings.explanationLabel}: ${item.question.explanation(language)}",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Text(
                        text = "${strings.sourceReferenceLabel}: ${item.question.sourceReference}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

@Composable
private fun ResultStatChip(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onPrimaryContainer)
    }
}
