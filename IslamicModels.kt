package com.example.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

@Keep
@IgnoreExtraProperties
data class UserProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "",
    val preferredLanguage: String = AppLanguage.ENGLISH.code,
    val darkMode: String = DarkThemeMode.SYSTEM.code,
    val totalQuizzesCompleted: Long = 0L,
    val totalCorrectAnswers: Long = 0L,
    val totalQuestionsAnswered: Long = 0L,
    val currentStreak: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class IslamicCategory(
    @DocumentId val id: String = "",
    val code: String = "",
    val orderIndex: Long = 0L,
    val titleEn: String = "",
    val titleAr: String = "",
    val titleSo: String = "",
    val descriptionEn: String = "",
    val descriptionAr: String = "",
    val descriptionSo: String = "",
    val published: Boolean = true,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun title(lang: AppLanguage): String = when (lang) {
        AppLanguage.ENGLISH -> titleEn
        AppLanguage.ARABIC -> titleAr
        AppLanguage.SOMALI -> titleSo
    }

    fun description(lang: AppLanguage): String = when (lang) {
        AppLanguage.ENGLISH -> descriptionEn
        AppLanguage.ARABIC -> descriptionAr
        AppLanguage.SOMALI -> descriptionSo
    }
}

@Keep
@IgnoreExtraProperties
data class IslamicLesson(
    @DocumentId val id: String = "",
    val categoryId: String = "",
    val level: String = DifficultyLevel.BEGINNER.code,
    val orderIndex: Long = 0L,
    val titleEn: String = "",
    val titleAr: String = "",
    val titleSo: String = "",
    val summaryEn: String = "",
    val summaryAr: String = "",
    val summarySo: String = "",
    val bodyEn: String = "",
    val bodyAr: String = "",
    val bodySo: String = "",
    val quranReference: String = "",
    val quranArabic: String = "",
    val hadithReference: String = "",
    val hadithGrade: String = "",
    val hadithArabic: String = "",
    val keyFactsEn: List<String> = emptyList(),
    val keyFactsAr: List<String> = emptyList(),
    val keyFactsSo: List<String> = emptyList(),
    val published: Boolean = true,
    val verifiedBy: String = "Islamic Editorial Review",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun title(lang: AppLanguage): String = when (lang) {
        AppLanguage.ENGLISH -> titleEn
        AppLanguage.ARABIC -> titleAr
        AppLanguage.SOMALI -> titleSo
    }

    fun summary(lang: AppLanguage): String = when (lang) {
        AppLanguage.ENGLISH -> summaryEn
        AppLanguage.ARABIC -> summaryAr
        AppLanguage.SOMALI -> summarySo
    }

    fun body(lang: AppLanguage): String = when (lang) {
        AppLanguage.ENGLISH -> bodyEn
        AppLanguage.ARABIC -> bodyAr
        AppLanguage.SOMALI -> bodySo
    }

    fun keyFacts(lang: AppLanguage): List<String> = when (lang) {
        AppLanguage.ENGLISH -> keyFactsEn
        AppLanguage.ARABIC -> keyFactsAr
        AppLanguage.SOMALI -> keyFactsSo
    }
}

@Keep
@IgnoreExtraProperties
data class QuizQuestion(
    @DocumentId val id: String = "",
    val categoryId: String = "",
    val level: String = DifficultyLevel.BEGINNER.code,
    val recommendedLessonId: String = "",
    val questionEn: String = "",
    val questionAr: String = "",
    val questionSo: String = "",
    val optionsEn: List<String> = emptyList(),
    val optionsAr: List<String> = emptyList(),
    val optionsSo: List<String> = emptyList(),
    val correctIndices: List<Long> = listOf(0L),
    val multiSelect: Boolean = false,
    val explanationEn: String = "",
    val explanationAr: String = "",
    val explanationSo: String = "",
    val sourceReference: String = "",
    val authenticityGrade: String = "",
    val dailyFeatured: Boolean = false,
    val published: Boolean = true,
    val verifiedBy: String = "Islamic Editorial Review",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun questionText(lang: AppLanguage): String = when (lang) {
        AppLanguage.ENGLISH -> questionEn
        AppLanguage.ARABIC -> questionAr
        AppLanguage.SOMALI -> questionSo
    }

    fun options(lang: AppLanguage): List<String> = when (lang) {
        AppLanguage.ENGLISH -> optionsEn
        AppLanguage.ARABIC -> optionsAr
        AppLanguage.SOMALI -> optionsSo
    }

    fun explanation(lang: AppLanguage): String = when (lang) {
        AppLanguage.ENGLISH -> explanationEn
        AppLanguage.ARABIC -> explanationAr
        AppLanguage.SOMALI -> explanationSo
    }
}

@Keep
@IgnoreExtraProperties
data class QuizResultRecord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val mode: String = QuizMode.QUICK.code,
    val categoryId: String = "all",
    val level: String = DifficultyLevel.MIXED.code,
    val totalQuestions: Long = 0L,
    val correctCount: Long = 0L,
    val incorrectCount: Long = 0L,
    val percentage: Long = 0L,
    val timeUsedSeconds: Long = 0L,
    val language: String = AppLanguage.ENGLISH.code,
    @ServerTimestamp val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class BookmarkRecord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val itemType: String = "lesson",
    val itemId: String = "",
    val categoryId: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class LessonProgressRecord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val lessonId: String = "",
    val categoryId: String = "",
    val completed: Boolean = false,
    val downloadedOffline: Boolean = false,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class ContentReport(
    @DocumentId val id: String = "",
    val reporterId: String = "",
    val reporterName: String = "",
    val targetType: String = "question",
    val targetId: String = "",
    val targetTitle: String = "",
    val reason: String = "",
    val status: String = "pending",
    val reviewerNote: String? = null,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)
