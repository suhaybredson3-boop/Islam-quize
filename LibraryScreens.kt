package com.example.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.localization.LocalizedStrings
import com.example.model.AppLanguage
import com.example.model.BookmarkRecord
import com.example.model.DifficultyLevel
import com.example.model.IslamicCategory
import com.example.model.IslamicLesson
import com.example.model.LessonProgressRecord
import com.example.model.QuizMode
import com.example.model.QuizQuestion
import com.example.ui.theme.ArabicScriptStyle
import com.example.ui.theme.AuthenticityBadge
import com.example.ui.theme.CategoryBadgePill
import com.example.ui.theme.EmeraldPrimary

@Composable
fun LibraryScreen(
    strings: LocalizedStrings,
    language: AppLanguage,
    categories: List<IslamicCategory>,
    lessons: List<IslamicLesson>,
    questions: List<QuizQuestion>,
    bookmarks: List<BookmarkRecord>,
    lessonProgress: List<LessonProgressRecord>,
    offlineLessonIds: Set<String>,
    selectedCategoryId: String?,
    onSelectCategory: (String?) -> Unit,
    onOpenLesson: (String) -> Unit,
    onStartCategoryQuiz: (String) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    val publishedCategories = categories.filter { it.published }
    val publishedLessons = lessons.filter { it.published }
    val completedIds = lessonProgress.filter { it.completed }.map { it.lessonId }.toSet()
    val bookmarkedLessonIds = bookmarks.filter { it.itemType == "lesson" }.map { it.itemId }.toSet()

    val filteredLessons = remember(publishedLessons, selectedCategoryId, searchQuery, language) {
        publishedLessons.filter { lesson ->
            val catMatch = selectedCategoryId == null || lesson.categoryId == selectedCategoryId
            val q = searchQuery.trim()
            val textMatch = q.isBlank() ||
                lesson.title(language).contains(q, ignoreCase = true) ||
                lesson.summary(language).contains(q, ignoreCase = true) ||
                lesson.body(language).contains(q, ignoreCase = true) ||
                lesson.quranReference.contains(q, ignoreCase = true) ||
                lesson.hadithReference.contains(q, ignoreCase = true)
            catMatch && textMatch
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text(strings.searchLibraryHint) },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = strings.searchLibraryHint) },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("library_search_input")
            )
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = selectedCategoryId == null,
                        onClick = { onSelectCategory(null) },
                        label = { Text(strings.allCategories) },
                        modifier = Modifier.testTag("library_filter_all")
                    )
                }
                items(publishedCategories, key = { it.id }) { cat ->
                    FilterChip(
                        selected = selectedCategoryId == cat.id,
                        onClick = { onSelectCategory(cat.id) },
                        label = { Text("${cat.code}. ${cat.title(language)}") },
                        modifier = Modifier.testTag("library_filter_${cat.id}")
                    )
                }
            }
        }

        if (selectedCategoryId != null) {
            val activeCat = publishedCategories.firstOrNull { it.id == selectedCategoryId }
            if (activeCat != null) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                CategoryBadgePill(code = activeCat.code)
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = activeCat.title(language),
                                        style = MaterialTheme.typography.titleLarge,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                    Text(
                                        text = activeCat.description(language),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                }
                            }
                            Button(
                                onClick = { onStartCategoryQuiz(activeCat.id) },
                                colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.testTag("category_quiz_start_${activeCat.id}")
                            ) {
                                Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(strings.quizThisTopic)
                            }
                        }
                    }
                }
            }
        } else if (searchQuery.isBlank()) {
            item {
                Text(
                    text = strings.islamicCategories,
                    style = MaterialTheme.typography.titleLarge
                )
            }
            items(publishedCategories, key = { "cat_card_${it.id}" }) { cat ->
                val catLessonsCount = publishedLessons.count { it.categoryId == cat.id }
                val catQuestionsCount = questions.count { it.published && it.categoryId == cat.id }
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelectCategory(cat.id) }
                        .testTag("library_cat_card_${cat.id}"),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CategoryBadgePill(code = cat.code)
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Text(cat.title(language), style = MaterialTheme.typography.titleMedium)
                            Text(
                                cat.description(language),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                "$catLessonsCount ${strings.lessonsCountLabel} • $catQuestionsCount ${strings.questionsCountLabel}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }

        item {
            Text(
                text = strings.lessonsCountLabel,
                style = MaterialTheme.typography.titleLarge
            )
        }

        items(filteredLessons, key = { it.id }) { lesson ->
            val isCompleted = lesson.id in completedIds
            val isOffline = lesson.id in offlineLessonIds
            val isBookmarked = lesson.id in bookmarkedLessonIds
            val levelEnum = DifficultyLevel.fromCode(lesson.level)

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onOpenLesson(lesson.id) }
                    .testTag("lesson_card_${lesson.id}"),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Text(
                                text = strings.difficultyTitle(levelEnum),
                                style = MaterialTheme.typography.labelSmall,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                            if (isOffline) {
                                Icon(
                                    Icons.Filled.CloudDone,
                                    contentDescription = strings.availableOffline,
                                    tint = EmeraldPrimary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            if (isBookmarked) {
                                Icon(
                                    Icons.Filled.Bookmark,
                                    contentDescription = strings.bookmarkedLabel,
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            if (isCompleted) {
                                Icon(
                                    Icons.Filled.CheckCircle,
                                    contentDescription = strings.completedLabel,
                                    tint = EmeraldPrimary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                    Text(
                        text = lesson.title(language),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = lesson.summary(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "${lesson.quranReference} • ${lesson.hadithReference}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LessonDetailScreen(
    lesson: IslamicLesson,
    category: IslamicCategory?,
    strings: LocalizedStrings,
    language: AppLanguage,
    isBookmarked: Boolean,
    isCompleted: Boolean,
    isOfflineSaved: Boolean,
    onBack: () -> Unit,
    onToggleBookmark: () -> Unit,
    onToggleCompleted: () -> Unit,
    onToggleOffline: () -> Unit,
    onStartCategoryQuiz: (String) -> Unit,
    onSubmitReport: (String) -> Unit
) {
    var showReportDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = category?.title(language) ?: strings.lessonsCountLabel,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("lesson_back_btn")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = strings.backToHome)
                    }
                },
                actions = {
                    IconButton(onClick = onToggleBookmark, modifier = Modifier.testTag("lesson_bookmark_btn")) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                            contentDescription = strings.bookmarkLabel,
                            tint = if (isBookmarked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurface
                        )
                    }
                    IconButton(onClick = onToggleOffline, modifier = Modifier.testTag("lesson_offline_btn")) {
                        Icon(
                            imageVector = if (isOfflineSaved) Icons.Filled.CloudDone else Icons.Filled.CloudDownload,
                            contentDescription = strings.downloadOffline,
                            tint = if (isOfflineSaved) EmeraldPrimary else MaterialTheme.colorScheme.onSurface
                        )
                    }
                    IconButton(onClick = { showReportDialog = true }, modifier = Modifier.testTag("lesson_report_btn")) {
                        Icon(Icons.Filled.Flag, contentDescription = strings.reportMistake)
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                AuthenticityBadge(label = "${strings.verifiedByLabel}: ${lesson.verifiedBy}")
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Text(
                        text = strings.difficultyTitle(DifficultyLevel.fromCode(lesson.level)),
                        style = MaterialTheme.typography.labelSmall,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Text(
                text = lesson.title(language),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = lesson.summary(language),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Quran Reference Card (Always RTL Arabic script for original verse)
            if (lesson.quranArabic.isNotBlank() || lesson.quranReference.isNotBlank()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "${strings.quranReferenceTitle} • ${lesson.quranReference}",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        if (lesson.quranArabic.isNotBlank()) {
                            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                Text(
                                    text = lesson.quranArabic,
                                    style = ArabicScriptStyle,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                }
            }

            // Detailed Lesson Body
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = strings.lessonContentTitle,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = lesson.body(language),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }

            // Hadith Reference Card with Grade
            if (lesson.hadithArabic.isNotBlank() || lesson.hadithReference.isNotBlank()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = strings.hadithReferenceTitle,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = MaterialTheme.colorScheme.surface
                            ) {
                                Text(
                                    text = lesson.hadithGrade,
                                    style = MaterialTheme.typography.labelSmall,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                        if (lesson.hadithArabic.isNotBlank()) {
                            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                Text(
                                    text = lesson.hadithArabic,
                                    style = ArabicScriptStyle,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                        Text(
                            text = lesson.hadithReference,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }

            // Key Facts
            val facts = lesson.keyFacts(language)
            if (facts.isNotEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = strings.keyFactsTitle,
                            style = MaterialTheme.typography.titleMedium
                        )
                        facts.forEach { fact ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = null,
                                    tint = EmeraldPrimary,
                                    modifier = Modifier
                                        .padding(top = 2.dp)
                                        .size(16.dp)
                                )
                                Text(text = fact, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
            }

            // Actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onToggleCompleted,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("lesson_complete_btn")
                ) {
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = null,
                        tint = if (isCompleted) EmeraldPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(if (isCompleted) strings.completedLabel else strings.markCompleted)
                }

                Button(
                    onClick = { onStartCategoryQuiz(lesson.categoryId) },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary, contentColor = Color.White),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("lesson_quiz_topic_btn")
                ) {
                    Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(strings.quizThisTopic)
                }
            }

            Text(
                text = strings.scholarlyDisclaimer,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }

    if (showReportDialog) {
        ReportMistakeDialog(
            strings = strings,
            onDismiss = { showReportDialog = false },
            onSubmit = { reason ->
                onSubmitReport(reason)
                showReportDialog = false
            }
        )
    }
}

@Composable
fun ReportMistakeDialog(
    strings: LocalizedStrings,
    onDismiss: () -> Unit,
    onSubmit: (String) -> Unit
) {
    var reason by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(strings.reportDialogTitle) },
        text = {
            OutlinedTextField(
                value = reason,
                onValueChange = { reason = it },
                placeholder = { Text(strings.reportReasonHint) },
                minLines = 3,
                maxLines = 5,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("report_reason_input")
            )
        },
        confirmButton = {
            Button(
                onClick = { if (reason.trim().length >= 5) onSubmit(reason.trim()) },
                enabled = reason.trim().length >= 5,
                modifier = Modifier.testTag("report_submit_btn")
            ) {
                Text(strings.submitReport)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(strings.cancel)
            }
        }
    )
}
