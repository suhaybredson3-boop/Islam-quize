package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.localization.LocalizedStrings
import com.example.model.IslamicCategory
import com.example.model.IslamicLesson
import com.example.model.QuizQuestion

@Composable
fun QuestionEditorDialog(
    existing: QuizQuestion?,
    categories: List<IslamicCategory>,
    strings: LocalizedStrings,
    onDismiss: () -> Unit,
    onSave: (QuizQuestion, Boolean) -> Unit
) {
    val isNew = existing == null
    var categoryId by remember { mutableStateOf(existing?.categoryId ?: categories.firstOrNull()?.id ?: "quran") }
    var level by remember { mutableStateOf(existing?.level ?: "beginner") }
    var questionEn by remember { mutableStateOf(existing?.questionEn ?: "") }
    var questionAr by remember { mutableStateOf(existing?.questionAr ?: "") }
    var questionSo by remember { mutableStateOf(existing?.questionSo ?: "") }

    var optAEn by remember { mutableStateOf(existing?.optionsEn?.getOrNull(0) ?: "") }
    var optBEn by remember { mutableStateOf(existing?.optionsEn?.getOrNull(1) ?: "") }
    var optCEn by remember { mutableStateOf(existing?.optionsEn?.getOrNull(2) ?: "") }
    var optDEn by remember { mutableStateOf(existing?.optionsEn?.getOrNull(3) ?: "") }

    var optAAr by remember { mutableStateOf(existing?.optionsAr?.getOrNull(0) ?: "") }
    var optBAr by remember { mutableStateOf(existing?.optionsAr?.getOrNull(1) ?: "") }
    var optCAr by remember { mutableStateOf(existing?.optionsAr?.getOrNull(2) ?: "") }
    var optDAr by remember { mutableStateOf(existing?.optionsAr?.getOrNull(3) ?: "") }

    var optASo by remember { mutableStateOf(existing?.optionsSo?.getOrNull(0) ?: "") }
    var optBSo by remember { mutableStateOf(existing?.optionsSo?.getOrNull(1) ?: "") }
    var optCSo by remember { mutableStateOf(existing?.optionsSo?.getOrNull(2) ?: "") }
    var optDSo by remember { mutableStateOf(existing?.optionsSo?.getOrNull(3) ?: "") }

    var correctIdx by remember { mutableIntStateOf(existing?.correctIndices?.firstOrNull()?.toInt() ?: 0) }
    var explanationEn by remember { mutableStateOf(existing?.explanationEn ?: "") }
    var explanationAr by remember { mutableStateOf(existing?.explanationAr ?: "") }
    var explanationSo by remember { mutableStateOf(existing?.explanationSo ?: "") }
    var sourceRef by remember { mutableStateOf(existing?.sourceReference ?: "") }
    var authGrade by remember { mutableStateOf(existing?.authenticityGrade ?: "Sahih (Authentic)") }
    var published by remember { mutableStateOf(existing?.published ?: true) }
    var dailyFeatured by remember { mutableStateOf(existing?.dailyFeatured ?: false) }

    val canSave = questionEn.isNotBlank() && optAEn.isNotBlank() && optBEn.isNotBlank() &&
        optCEn.isNotBlank() && optDEn.isNotBlank() && explanationEn.isNotBlank() && sourceRef.isNotBlank()

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (isNew) strings.adminAddQuestion else "${strings.edit} Question") },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 460.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Category ID: $categoryId", style = MaterialTheme.typography.labelMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("beginner", "intermediate", "advanced").forEach { lvl ->
                        FilterChip(
                            selected = level == lvl,
                            onClick = { level = lvl },
                            label = { Text(lvl.take(3).uppercase()) }
                        )
                    }
                }
                OutlinedTextField(
                    value = categoryId,
                    onValueChange = { categoryId = it },
                    label = { Text("Category ID (e.g. quran, prophet, fiqh)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(value = questionEn, onValueChange = { questionEn = it }, label = { Text("Question (English)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = questionAr, onValueChange = { questionAr = it }, label = { Text("Question (Arabic)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = questionSo, onValueChange = { questionSo = it }, label = { Text("Question (Somali)") }, modifier = Modifier.fillMaxWidth())

                Text("Options (English):", style = MaterialTheme.typography.labelLarge)
                OutlinedTextField(value = optAEn, onValueChange = { optAEn = it }, label = { Text("A (EN)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optBEn, onValueChange = { optBEn = it }, label = { Text("B (EN)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optCEn, onValueChange = { optCEn = it }, label = { Text("C (EN)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optDEn, onValueChange = { optDEn = it }, label = { Text("D (EN)") }, modifier = Modifier.fillMaxWidth())

                Text("Options (Arabic - optional fallback to EN):", style = MaterialTheme.typography.labelMedium)
                OutlinedTextField(value = optAAr, onValueChange = { optAAr = it }, label = { Text("A (AR)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optBAr, onValueChange = { optBAr = it }, label = { Text("B (AR)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optCAr, onValueChange = { optCAr = it }, label = { Text("C (AR)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optDAr, onValueChange = { optDAr = it }, label = { Text("D (AR)") }, modifier = Modifier.fillMaxWidth())

                Text("Options (Somali - optional fallback to EN):", style = MaterialTheme.typography.labelMedium)
                OutlinedTextField(value = optASo, onValueChange = { optASo = it }, label = { Text("A (SO)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optBSo, onValueChange = { optBSo = it }, label = { Text("B (SO)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optCSo, onValueChange = { optCSo = it }, label = { Text("C (SO)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optDSo, onValueChange = { optDSo = it }, label = { Text("D (SO)") }, modifier = Modifier.fillMaxWidth())

                Text("Correct Answer:", style = MaterialTheme.typography.labelLarge)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("A", "B", "C", "D").forEachIndexed { idx, label ->
                        FilterChip(
                            selected = correctIdx == idx,
                            onClick = { correctIdx = idx },
                            label = { Text(label) }
                        )
                    }
                }

                OutlinedTextField(value = explanationEn, onValueChange = { explanationEn = it }, label = { Text("Explanation (EN)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = explanationAr, onValueChange = { explanationAr = it }, label = { Text("Explanation (AR)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = explanationSo, onValueChange = { explanationSo = it }, label = { Text("Explanation (SO)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = sourceRef, onValueChange = { sourceRef = it }, label = { Text("Reliable Source Reference") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = authGrade, onValueChange = { authGrade = it }, label = { Text("Authenticity Grade") }, modifier = Modifier.fillMaxWidth())

                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    Text(strings.adminPublishToggle)
                    Switch(checked = published, onCheckedChange = { published = it })
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = dailyFeatured, onCheckedChange = { dailyFeatured = it })
                    Text("Daily Featured Question")
                }
            }
        },
        confirmButton = {
            Button(
                enabled = canSave,
                onClick = {
                    val enOpts = listOf(optAEn, optBEn, optCEn, optDEn)
                    val arOpts = listOf(
                        optAAr.ifBlank { optAEn },
                        optBAr.ifBlank { optBEn },
                        optCAr.ifBlank { optCEn },
                        optDAr.ifBlank { optDEn }
                    )
                    val soOpts = listOf(
                        optASo.ifBlank { optAEn },
                        optBSo.ifBlank { optBEn },
                        optCSo.ifBlank { optCEn },
                        optDSo.ifBlank { optDEn }
                    )
                    val updated = QuizQuestion(
                        id = existing?.id ?: "",
                        categoryId = categoryId.trim().ifBlank { "quran" },
                        level = level,
                        recommendedLessonId = existing?.recommendedLessonId ?: "",
                        questionEn = questionEn.trim(),
                        questionAr = questionAr.trim().ifBlank { questionEn.trim() },
                        questionSo = questionSo.trim().ifBlank { questionEn.trim() },
                        optionsEn = enOpts,
                        optionsAr = arOpts,
                        optionsSo = soOpts,
                        correctIndices = listOf(correctIdx.toLong()),
                        multiSelect = false,
                        explanationEn = explanationEn.trim(),
                        explanationAr = explanationAr.trim().ifBlank { explanationEn.trim() },
                        explanationSo = explanationSo.trim().ifBlank { explanationEn.trim() },
                        sourceReference = sourceRef.trim(),
                        authenticityGrade = authGrade.trim().ifBlank { "Verified" },
                        dailyFeatured = dailyFeatured,
                        published = published,
                        verifiedBy = existing?.verifiedBy ?: "Authorized Reviewer"
                    )
                    onSave(updated, isNew)
                }
            ) {
                Text(strings.save)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(strings.cancel) }
        }
    )
}

@Composable
fun LessonEditorDialog(
    existing: IslamicLesson?,
    strings: LocalizedStrings,
    onDismiss: () -> Unit,
    onSave: (IslamicLesson, Boolean) -> Unit
) {
    val isNew = existing == null
    var categoryId by remember { mutableStateOf(existing?.categoryId ?: "quran") }
    var level by remember { mutableStateOf(existing?.level ?: "beginner") }
    var titleEn by remember { mutableStateOf(existing?.titleEn ?: "") }
    var titleAr by remember { mutableStateOf(existing?.titleAr ?: "") }
    var titleSo by remember { mutableStateOf(existing?.titleSo ?: "") }
    var summaryEn by remember { mutableStateOf(existing?.summaryEn ?: "") }
    var summaryAr by remember { mutableStateOf(existing?.summaryAr ?: "") }
    var summarySo by remember { mutableStateOf(existing?.summarySo ?: "") }
    var bodyEn by remember { mutableStateOf(existing?.bodyEn ?: "") }
    var bodyAr by remember { mutableStateOf(existing?.bodyAr ?: "") }
    var bodySo by remember { mutableStateOf(existing?.bodySo ?: "") }
    var quranRef by remember { mutableStateOf(existing?.quranReference ?: "") }
    var quranAr by remember { mutableStateOf(existing?.quranArabic ?: "") }
    var hadithRef by remember { mutableStateOf(existing?.hadithReference ?: "") }
    var hadithGrade by remember { mutableStateOf(existing?.hadithGrade ?: "Sahih (Authentic)") }
    var published by remember { mutableStateOf(existing?.published ?: true) }

    val canSave = titleEn.isNotBlank() && summaryEn.isNotBlank() && bodyEn.isNotBlank()

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (isNew) strings.adminAddLesson else "${strings.edit} Lesson") },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 460.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(value = categoryId, onValueChange = { categoryId = it }, label = { Text("Category ID") }, modifier = Modifier.fillMaxWidth())
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("beginner", "intermediate", "advanced").forEach { lvl ->
                        FilterChip(selected = level == lvl, onClick = { level = lvl }, label = { Text(lvl.take(3).uppercase()) })
                    }
                }
                OutlinedTextField(value = titleEn, onValueChange = { titleEn = it }, label = { Text("Title (EN)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = titleAr, onValueChange = { titleAr = it }, label = { Text("Title (AR)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = titleSo, onValueChange = { titleSo = it }, label = { Text("Title (SO)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = summaryEn, onValueChange = { summaryEn = it }, label = { Text("Summary (EN)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = summaryAr, onValueChange = { summaryAr = it }, label = { Text("Summary (AR)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = summarySo, onValueChange = { summarySo = it }, label = { Text("Summary (SO)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = bodyEn, onValueChange = { bodyEn = it }, label = { Text("Body (EN)") }, minLines = 3, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = bodyAr, onValueChange = { bodyAr = it }, label = { Text("Body (AR)") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = bodySo, onValueChange = { bodySo = it }, label = { Text("Body (SO)") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = quranRef, onValueChange = { quranRef = it }, label = { Text("Quran Reference") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = quranAr, onValueChange = { quranAr = it }, label = { Text("Quran Verse (Arabic)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = hadithRef, onValueChange = { hadithRef = it }, label = { Text("Hadith Reference") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = hadithGrade, onValueChange = { hadithGrade = it }, label = { Text("Hadith Grade") }, modifier = Modifier.fillMaxWidth())
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    Text(strings.adminPublishToggle)
                    Switch(checked = published, onCheckedChange = { published = it })
                }
            }
        },
        confirmButton = {
            Button(
                enabled = canSave,
                onClick = {
                    val lesson = IslamicLesson(
                        id = existing?.id ?: "",
                        categoryId = categoryId.trim().ifBlank { "quran" },
                        level = level,
                        orderIndex = existing?.orderIndex ?: 10L,
                        titleEn = titleEn.trim(),
                        titleAr = titleAr.trim().ifBlank { titleEn.trim() },
                        titleSo = titleSo.trim().ifBlank { titleEn.trim() },
                        summaryEn = summaryEn.trim(),
                        summaryAr = summaryAr.trim().ifBlank { summaryEn.trim() },
                        summarySo = summarySo.trim().ifBlank { summaryEn.trim() },
                        bodyEn = bodyEn.trim(),
                        bodyAr = bodyAr.trim().ifBlank { bodyEn.trim() },
                        bodySo = bodySo.trim().ifBlank { bodyEn.trim() },
                        quranReference = quranRef.trim(),
                        quranArabic = quranAr.trim(),
                        hadithReference = hadithRef.trim(),
                        hadithGrade = hadithGrade.trim(),
                        hadithArabic = existing?.hadithArabic ?: "",
                        keyFactsEn = existing?.keyFactsEn ?: emptyList(),
                        keyFactsAr = existing?.keyFactsAr ?: emptyList(),
                        keyFactsSo = existing?.keyFactsSo ?: emptyList(),
                        published = published,
                        verifiedBy = existing?.verifiedBy ?: "Authorized Reviewer"
                    )
                    onSave(lesson, isNew)
                }
            ) {
                Text(strings.save)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(strings.cancel) }
        }
    )
}
