package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.localization.LocalizedStrings
import com.example.model.AppLanguage
import com.example.model.ContentReport
import com.example.model.IslamicCategory
import com.example.model.IslamicLesson
import com.example.model.QuizQuestion
import com.example.ui.theme.EmeraldPrimary

@Composable
fun AdminDashboardScreen(
    isAdmin: Boolean,
    strings: LocalizedStrings,
    language: AppLanguage,
    categories: List<IslamicCategory>,
    lessons: List<IslamicLesson>,
    questions: List<QuizQuestion>,
    reports: List<ContentReport>,
    onSaveQuestion: (QuizQuestion, Boolean) -> Unit,
    onDeleteQuestion: (String) -> Unit,
    onSaveLesson: (IslamicLesson, Boolean) -> Unit,
    onSaveCategory: (IslamicCategory) -> Unit,
    onReviewReport: (String, String, String) -> Unit,
    onPublishStarterCatalog: () -> Unit
) {
    if (!isAdmin) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(Icons.Filled.Shield, contentDescription = null, tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(48.dp))
            Text(
                text = strings.adminOnlyWarning,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(top = 12.dp)
            )
        }
        return
    }

    var selectedTab by remember { mutableIntStateOf(0) }
    var editingQuestion by remember { mutableStateOf<QuizQuestion?>(null) }
    var showNewQuestionDialog by remember { mutableStateOf(false) }
    var editingLesson by remember { mutableStateOf<IslamicLesson?>(null) }
    var showNewLessonDialog by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = strings.adminDashboardTitle,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = strings.adminOnlyWarning,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            FilledTonalButton(
                onClick = onPublishStarterCatalog,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("admin_publish_starter_btn")
            ) {
                Icon(Icons.Filled.CloudUpload, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text(strings.adminSyncStarterData)
            }
        }

        TabRow(selectedTabIndex = selectedTab) {
            Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text(strings.adminQuestionsTab, maxLines = 1) })
            Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text(strings.adminLessonsTab, maxLines = 1) })
            Tab(selected = selectedTab == 2, onClick = { selectedTab = 2 }, text = { Text(strings.adminCategoriesTab, maxLines = 1) })
            Tab(selected = selectedTab == 3, onClick = { selectedTab = 3 }, text = { Text("${strings.adminReportsTab} (${reports.count { it.status == "pending" }})", maxLines = 1) })
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            when (selectedTab) {
                0 -> {
                    item {
                        Button(
                            onClick = { showNewQuestionDialog = true },
                            colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary, contentColor = Color.White),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("admin_add_question_btn")
                        ) {
                            Icon(Icons.Filled.Add, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text(strings.adminAddQuestion)
                        }
                    }
                    items(questions, key = { it.id }) { q ->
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
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(50),
                                        color = if (q.published) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant
                                    ) {
                                        Text(
                                            text = if (q.published) strings.adminPublished else strings.adminDraft,
                                            style = MaterialTheme.typography.labelSmall,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                    Row {
                                        IconButton(onClick = { editingQuestion = q }) {
                                            Icon(Icons.Filled.Edit, contentDescription = strings.edit)
                                        }
                                        IconButton(onClick = { onDeleteQuestion(q.id) }) {
                                            Icon(Icons.Filled.Delete, contentDescription = strings.delete, tint = MaterialTheme.colorScheme.error)
                                        }
                                    }
                                }
                                Text(q.questionText(language), style = MaterialTheme.typography.titleSmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
                                Text(q.sourceReference, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                }

                1 -> {
                    item {
                        Button(
                            onClick = { showNewLessonDialog = true },
                            colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary, contentColor = Color.White),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("admin_add_lesson_btn")
                        ) {
                            Icon(Icons.Filled.Add, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text(strings.adminAddLesson)
                        }
                    }
                    items(lessons, key = { it.id }) { lesson ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(lesson.title(language), style = MaterialTheme.typography.titleSmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
                                    Text(
                                        "${lesson.categoryId} • ${if (lesson.published) strings.adminPublished else strings.adminDraft}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                IconButton(onClick = { editingLesson = lesson }) {
                                    Icon(Icons.Filled.Edit, contentDescription = strings.edit)
                                }
                            }
                        }
                    }
                }

                2 -> {
                    items(categories, key = { it.id }) { cat ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("${cat.code}. ${cat.title(language)}", style = MaterialTheme.typography.titleSmall)
                                    Text(
                                        cat.description(language),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                Switch(
                                    checked = cat.published,
                                    onCheckedChange = { pub -> onSaveCategory(cat.copy(published = pub)) }
                                )
                            }
                        }
                    }
                }

                else -> {
                    if (reports.isEmpty()) {
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                            ) {
                                Text(
                                    text = "No reported content issues right now.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                        }
                    } else {
                        items(reports, key = { it.id }) { rep ->
                            var note by remember(rep.id) { mutableStateOf(rep.reviewerNote ?: "") }
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text("${rep.targetType.uppercase()} • ${rep.status}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                                        Text(rep.reporterName, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    Text(rep.targetTitle, style = MaterialTheme.typography.titleSmall)
                                    Text(rep.reason, style = MaterialTheme.typography.bodyMedium)
                                    if (rep.status == "pending") {
                                        OutlinedTextField(
                                            value = note,
                                            onValueChange = { note = it },
                                            placeholder = { Text(strings.adminReviewerNoteHint) },
                                            singleLine = true,
                                            modifier = Modifier.fillMaxWidth()
                                        )
                                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                            Button(
                                                onClick = { onReviewReport(rep.id, "resolved", note) },
                                                colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary, contentColor = Color.White),
                                                modifier = Modifier.weight(1f)
                                            ) {
                                                Text(strings.adminResolveReport)
                                            }
                                            OutlinedButton(
                                                onClick = { onReviewReport(rep.id, "dismissed", note) },
                                                modifier = Modifier.weight(1f)
                                            ) {
                                                Text(strings.adminDismissReport)
                                            }
                                        }
                                    } else if (!rep.reviewerNote.isNullOrBlank()) {
                                        Text("Note: ${rep.reviewerNote}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showNewQuestionDialog || editingQuestion != null) {
        QuestionEditorDialog(
            existing = editingQuestion,
            categories = categories,
            strings = strings,
            onDismiss = {
                showNewQuestionDialog = false
                editingQuestion = null
            },
            onSave = { q, isNew ->
                onSaveQuestion(q, isNew)
                showNewQuestionDialog = false
                editingQuestion = null
            }
        )
    }

    if (showNewLessonDialog || editingLesson != null) {
        LessonEditorDialog(
            existing = editingLesson,
            strings = strings,
            onDismiss = {
                showNewLessonDialog = false
                editingLesson = null
            },
            onSave = { l, isNew ->
                onSaveLesson(l, isNew)
                showNewLessonDialog = false
                editingLesson = null
            }
        )
    }
}
