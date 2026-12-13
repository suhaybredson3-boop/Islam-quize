package com.example.data

import android.content.Context
import com.example.R
import com.example.model.AppLanguage
import com.example.model.BookmarkRecord
import com.example.model.ContentReport
import com.example.model.DarkThemeMode
import com.example.model.IslamicCategory
import com.example.model.IslamicLesson
import com.example.model.LessonProgressRecord
import com.example.model.QuizQuestion
import com.example.model.QuizResultRecord
import com.example.model.QuizSummary
import com.example.model.UserProfile
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.util.UUID

class MuhanadRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")
    }

    suspend fun checkAdminMarker(uid: String, email: String?, emailVerified: Boolean): Boolean {
        if (emailVerified && email.equals(BOOTSTRAPPED_ADMIN_EMAIL, ignoreCase = true)) {
            return true
        }
        return try {
            val doc = db.collection("admins").document(uid).get().await()
            doc.exists()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            false
        }
    }

    fun observeUserProfile(userId: String): Flow<UserProfile?> = flow {
        val path = "users/$userId"
        emitAll(
            db.collection("users").document(userId)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObject(UserProfile::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                }
                .catch { error ->
                    logStreamError(error, OperationType.GET, path, userId)
                    throw error
                }
        )
    }

    suspend fun ensureUserProfile(
        displayName: String,
        preferredLanguage: AppLanguage,
        darkMode: DarkThemeMode
    ): Result<Unit> {
        var docPath = "users/unknown"
        return try {
            val uid = requireUserId()
            val ref = db.collection("users").document(uid)
            docPath = ref.path
            val existing = ref.get().await()
            if (!existing.exists()) {
                val safeName = displayName.trim().ifBlank { "Muslim Learner" }.take(80)
                val payload = mapOf(
                    "userId" to uid,
                    "displayName" to safeName,
                    "preferredLanguage" to preferredLanguage.code,
                    "darkMode" to darkMode.code,
                    "totalQuizzesCompleted" to 0L,
                    "totalCorrectAnswers" to 0L,
                    "totalQuestionsAnswered" to 0L,
                    "currentStreak" to 0L,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                ref.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    suspend fun updateUserPreferences(
        preferredLanguage: AppLanguage,
        darkMode: DarkThemeMode
    ): Result<Unit> {
        var docPath = "users/unknown"
        return try {
            val uid = requireUserId()
            val ref = db.collection("users").document(uid)
            docPath = ref.path
            ref.update(
                mapOf(
                    "preferredLanguage" to preferredLanguage.code,
                    "darkMode" to darkMode.code,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    fun observeQuizResults(userId: String): Flow<List<QuizResultRecord>> = flow {
        val path = "users/$userId/quizResults"
        emitAll(
            db.collection("users").document(userId).collection("quizResults")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(QuizResultRecord::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .sortedByDescending { it.createdAt?.seconds ?: 0L }
                }
                .catch { error ->
                    logStreamError(error, OperationType.LIST, path, userId)
                    throw error
                }
        )
    }

    suspend fun saveQuizResult(summary: QuizSummary, language: AppLanguage): Result<Unit> {
        var docPath = "users/unknown/quizResults"
        return try {
            val uid = requireUserId()
            val resultId = "qr_${UUID.randomUUID().toString().replace("-", "").take(20)}"
            val resultRef = db.collection("users").document(uid)
                .collection("quizResults").document(resultId)
            docPath = resultRef.path
            val payload = mapOf(
                "userId" to uid,
                "mode" to summary.mode.code,
                "categoryId" to summary.categoryId.take(64).ifBlank { "all" },
                "level" to summary.level.code,
                "totalQuestions" to summary.totalQuestions.toLong(),
                "correctCount" to summary.correctCount.toLong(),
                "incorrectCount" to summary.incorrectCount.toLong(),
                "percentage" to summary.percentage.toLong().coerceIn(0L, 100L),
                "timeUsedSeconds" to summary.timeUsedSeconds.toLong().coerceAtLeast(0L),
                "language" to language.code,
                "createdAt" to FieldValue.serverTimestamp()
            )
            resultRef.set(payload).await()

            val userRef = db.collection("users").document(uid)
            val userDoc = userRef.get().await()
            if (userDoc.exists()) {
                userRef.update(
                    mapOf(
                        "totalQuizzesCompleted" to FieldValue.increment(1L),
                        "totalCorrectAnswers" to FieldValue.increment(summary.correctCount.toLong()),
                        "totalQuestionsAnswered" to FieldValue.increment(summary.totalQuestions.toLong()),
                        "currentStreak" to FieldValue.increment(1L),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    fun observeBookmarks(userId: String): Flow<List<BookmarkRecord>> = flow {
        val path = "users/$userId/bookmarks"
        emitAll(
            db.collection("users").document(userId).collection("bookmarks")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(BookmarkRecord::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                }
                .catch { error ->
                    logStreamError(error, OperationType.LIST, path, userId)
                    throw error
                }
        )
    }

    suspend fun toggleBookmark(
        itemType: String,
        itemId: String,
        categoryId: String,
        currentlyBookmarked: Boolean
    ): Result<Unit> {
        var docPath = "users/unknown/bookmarks"
        return try {
            val uid = requireUserId()
            val safeId = sanitizeDocId("${itemType}_$itemId")
            val ref = db.collection("users").document(uid).collection("bookmarks").document(safeId)
            docPath = ref.path
            if (currentlyBookmarked) {
                ref.delete().await()
            } else {
                ref.set(
                    mapOf(
                        "userId" to uid,
                        "itemType" to itemType,
                        "itemId" to itemId,
                        "categoryId" to categoryId,
                        "createdAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    fun observeLessonProgress(userId: String): Flow<List<LessonProgressRecord>> = flow {
        val path = "users/$userId/lessonProgress"
        emitAll(
            db.collection("users").document(userId).collection("lessonProgress")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(LessonProgressRecord::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                }
                .catch { error ->
                    logStreamError(error, OperationType.LIST, path, userId)
                    throw error
                }
        )
    }

    suspend fun upsertLessonProgress(
        lessonId: String,
        categoryId: String,
        completed: Boolean,
        downloadedOffline: Boolean
    ): Result<Unit> {
        var docPath = "users/unknown/lessonProgress/$lessonId"
        return try {
            val uid = requireUserId()
            val safeId = sanitizeDocId(lessonId)
            val ref = db.collection("users").document(uid).collection("lessonProgress").document(safeId)
            docPath = ref.path
            val snap = ref.get().await()
            if (snap.exists()) {
                ref.update(
                    mapOf(
                        "completed" to completed,
                        "downloadedOffline" to downloadedOffline,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                ref.set(
                    mapOf(
                        "userId" to uid,
                        "lessonId" to lessonId,
                        "categoryId" to categoryId,
                        "completed" to completed,
                        "downloadedOffline" to downloadedOffline,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    fun observeCategories(isAdmin: Boolean): Flow<List<IslamicCategory>> = flow {
        val uid = requireUserId()
        val query = if (isAdmin) {
            db.collection("categories")
        } else {
            db.collection("categories").whereEqualTo("published", true)
        }
        emitAll(
            query.snapshots()
                .map { snapshot ->
                    snapshot.toObjects(IslamicCategory::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .sortedBy { it.orderIndex }
                }
                .catch { error ->
                    logStreamError(error, OperationType.LIST, "categories", uid)
                    throw error
                }
        )
    }

    fun observeLessons(isAdmin: Boolean): Flow<List<IslamicLesson>> = flow {
        val uid = requireUserId()
        val query = if (isAdmin) {
            db.collection("lessons")
        } else {
            db.collection("lessons").whereEqualTo("published", true)
        }
        emitAll(
            query.snapshots()
                .map { snapshot ->
                    snapshot.toObjects(IslamicLesson::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .sortedBy { it.orderIndex }
                }
                .catch { error ->
                    logStreamError(error, OperationType.LIST, "lessons", uid)
                    throw error
                }
        )
    }

    fun observeQuestions(isAdmin: Boolean): Flow<List<QuizQuestion>> = flow {
        val uid = requireUserId()
        val query = if (isAdmin) {
            db.collection("questions")
        } else {
            db.collection("questions").whereEqualTo("published", true)
        }
        emitAll(
            query.snapshots()
                .map { snapshot ->
                    snapshot.toObjects(QuizQuestion::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                }
                .catch { error ->
                    logStreamError(error, OperationType.LIST, "questions", uid)
                    throw error
                }
        )
    }

    fun observeContentReports(userId: String, isAdmin: Boolean): Flow<List<ContentReport>> = flow {
        val query = if (isAdmin) {
            db.collection("contentReports")
        } else {
            db.collection("contentReports").whereEqualTo("reporterId", userId)
        }
        emitAll(
            query.snapshots()
                .map { snapshot ->
                    snapshot.toObjects(ContentReport::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .sortedByDescending { it.createdAt?.seconds ?: 0L }
                }
                .catch { error ->
                    logStreamError(error, OperationType.LIST, "contentReports", userId)
                    throw error
                }
        )
    }

    suspend fun submitContentReport(
        reporterName: String,
        targetType: String,
        targetId: String,
        targetTitle: String,
        reason: String
    ): Result<Unit> {
        var docPath = "contentReports"
        return try {
            val uid = requireUserId()
            val cleanReason = reason.trim()
            require(cleanReason.length >= 5) { "Please enter at least 5 characters describing the issue." }
            val reportId = "rep_${UUID.randomUUID().toString().replace("-", "").take(18)}"
            val ref = db.collection("contentReports").document(reportId)
            docPath = ref.path
            ref.set(
                mapOf(
                    "reporterId" to uid,
                    "reporterName" to reporterName.trim().ifBlank { "Learner" }.take(100),
                    "targetType" to targetType,
                    "targetId" to sanitizeDocId(targetId),
                    "targetTitle" to targetTitle.trim().take(250).ifBlank { targetId },
                    "reason" to cleanReason.take(1000),
                    "status" to "pending",
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun adminReviewReport(reportId: String, status: String, reviewerNote: String): Result<Unit> {
        val path = "contentReports/$reportId"
        return try {
            requireUserId()
            val payload = mutableMapOf<String, Any>(
                "status" to status,
                "updatedAt" to FieldValue.serverTimestamp()
            )
            if (reviewerNote.isNotBlank()) {
                payload["reviewerNote"] = reviewerNote.trim().take(500)
            }
            db.collection("contentReports").document(reportId).update(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun adminSaveQuestion(question: QuizQuestion, isNew: Boolean): Result<Unit> {
        val docId = if (isNew || question.id.isBlank()) {
            "q_${UUID.randomUUID().toString().replace("-", "").take(18)}"
        } else {
            sanitizeDocId(question.id)
        }
        val path = "questions/$docId"
        return try {
            requireUserId()
            val ref = db.collection("questions").document(docId)
            val existing = ref.get().await()
            if (!existing.exists()) {
                val payload = mapOf(
                    "categoryId" to question.categoryId.trim().take(64),
                    "level" to question.level,
                    "recommendedLessonId" to question.recommendedLessonId.trim().take(128),
                    "questionEn" to question.questionEn.trim().take(800),
                    "questionAr" to question.questionAr.trim().ifBlank { question.questionEn.trim() }.take(800),
                    "questionSo" to question.questionSo.trim().ifBlank { question.questionEn.trim() }.take(800),
                    "optionsEn" to question.optionsEn.map { it.trim() }.take(4),
                    "optionsAr" to question.optionsAr.map { it.trim().ifBlank { "-" } }.take(4),
                    "optionsSo" to question.optionsSo.map { it.trim().ifBlank { "-" } }.take(4),
                    "correctIndices" to question.correctIndices.ifEmpty { listOf(0L) },
                    "multiSelect" to question.multiSelect,
                    "explanationEn" to question.explanationEn.trim().take(2000),
                    "explanationAr" to question.explanationAr.trim().ifBlank { question.explanationEn.trim() }.take(2000),
                    "explanationSo" to question.explanationSo.trim().ifBlank { question.explanationEn.trim() }.take(2000),
                    "sourceReference" to question.sourceReference.trim().take(400),
                    "authenticityGrade" to question.authenticityGrade.trim().take(100),
                    "dailyFeatured" to question.dailyFeatured,
                    "published" to question.published,
                    "verifiedBy" to question.verifiedBy.trim().ifBlank { "Authorized Reviewer" }.take(150),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                ref.set(payload).await()
            } else {
                val payload = mapOf(
                    "categoryId" to question.categoryId.trim().take(64),
                    "level" to question.level,
                    "recommendedLessonId" to question.recommendedLessonId.trim().take(128),
                    "questionEn" to question.questionEn.trim().take(800),
                    "questionAr" to question.questionAr.trim().ifBlank { question.questionEn.trim() }.take(800),
                    "questionSo" to question.questionSo.trim().ifBlank { question.questionEn.trim() }.take(800),
                    "optionsEn" to question.optionsEn.map { it.trim() }.take(4),
                    "optionsAr" to question.optionsAr.map { it.trim().ifBlank { "-" } }.take(4),
                    "optionsSo" to question.optionsSo.map { it.trim().ifBlank { "-" } }.take(4),
                    "correctIndices" to question.correctIndices.ifEmpty { listOf(0L) },
                    "multiSelect" to question.multiSelect,
                    "explanationEn" to question.explanationEn.trim().take(2000),
                    "explanationAr" to question.explanationAr.trim().ifBlank { question.explanationEn.trim() }.take(2000),
                    "explanationSo" to question.explanationSo.trim().ifBlank { question.explanationEn.trim() }.take(2000),
                    "sourceReference" to question.sourceReference.trim().take(400),
                    "authenticityGrade" to question.authenticityGrade.trim().take(100),
                    "dailyFeatured" to question.dailyFeatured,
                    "published" to question.published,
                    "verifiedBy" to question.verifiedBy.trim().ifBlank { "Authorized Reviewer" }.take(150),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                ref.update(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun adminDeleteQuestion(questionId: String): Result<Unit> {
        val path = "questions/$questionId"
        return try {
            requireUserId()
            db.collection("questions").document(sanitizeDocId(questionId)).delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, path)
            Result.failure(e)
        }
    }

    suspend fun adminSaveLesson(lesson: IslamicLesson, isNew: Boolean): Result<Unit> {
        val docId = if (isNew || lesson.id.isBlank()) {
            "les_${UUID.randomUUID().toString().replace("-", "").take(18)}"
        } else {
            sanitizeDocId(lesson.id)
        }
        val path = "lessons/$docId"
        return try {
            requireUserId()
            val ref = db.collection("lessons").document(docId)
            val existing = ref.get().await()
            if (!existing.exists()) {
                val payload = mapOf(
                    "categoryId" to lesson.categoryId.trim().take(64),
                    "level" to lesson.level,
                    "orderIndex" to lesson.orderIndex,
                    "titleEn" to lesson.titleEn.trim().take(200),
                    "titleAr" to lesson.titleAr.trim().ifBlank { lesson.titleEn.trim() }.take(200),
                    "titleSo" to lesson.titleSo.trim().ifBlank { lesson.titleEn.trim() }.take(200),
                    "summaryEn" to lesson.summaryEn.trim().take(600),
                    "summaryAr" to lesson.summaryAr.trim().ifBlank { lesson.summaryEn.trim() }.take(600),
                    "summarySo" to lesson.summarySo.trim().ifBlank { lesson.summaryEn.trim() }.take(600),
                    "bodyEn" to lesson.bodyEn.trim().take(8000),
                    "bodyAr" to lesson.bodyAr.trim().ifBlank { lesson.bodyEn.trim() }.take(8000),
                    "bodySo" to lesson.bodySo.trim().ifBlank { lesson.bodyEn.trim() }.take(8000),
                    "quranReference" to lesson.quranReference.trim().take(300),
                    "quranArabic" to lesson.quranArabic.trim().take(1500),
                    "hadithReference" to lesson.hadithReference.trim().take(300),
                    "hadithGrade" to lesson.hadithGrade.trim().take(100),
                    "hadithArabic" to lesson.hadithArabic.trim().take(1500),
                    "keyFactsEn" to lesson.keyFactsEn.take(10),
                    "keyFactsAr" to lesson.keyFactsAr.take(10),
                    "keyFactsSo" to lesson.keyFactsSo.take(10),
                    "published" to lesson.published,
                    "verifiedBy" to lesson.verifiedBy.trim().ifBlank { "Authorized Reviewer" }.take(150),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                ref.set(payload).await()
            } else {
                val payload = mapOf(
                    "categoryId" to lesson.categoryId.trim().take(64),
                    "level" to lesson.level,
                    "orderIndex" to lesson.orderIndex,
                    "titleEn" to lesson.titleEn.trim().take(200),
                    "titleAr" to lesson.titleAr.trim().ifBlank { lesson.titleEn.trim() }.take(200),
                    "titleSo" to lesson.titleSo.trim().ifBlank { lesson.titleEn.trim() }.take(200),
                    "summaryEn" to lesson.summaryEn.trim().take(600),
                    "summaryAr" to lesson.summaryAr.trim().ifBlank { lesson.summaryEn.trim() }.take(600),
                    "summarySo" to lesson.summarySo.trim().ifBlank { lesson.summaryEn.trim() }.take(600),
                    "bodyEn" to lesson.bodyEn.trim().take(8000),
                    "bodyAr" to lesson.bodyAr.trim().ifBlank { lesson.bodyEn.trim() }.take(8000),
                    "bodySo" to lesson.bodySo.trim().ifBlank { lesson.bodyEn.trim() }.take(8000),
                    "quranReference" to lesson.quranReference.trim().take(300),
                    "quranArabic" to lesson.quranArabic.trim().take(1500),
                    "hadithReference" to lesson.hadithReference.trim().take(300),
                    "hadithGrade" to lesson.hadithGrade.trim().take(100),
                    "hadithArabic" to lesson.hadithArabic.trim().take(1500),
                    "keyFactsEn" to lesson.keyFactsEn.take(10),
                    "keyFactsAr" to lesson.keyFactsAr.take(10),
                    "keyFactsSo" to lesson.keyFactsSo.take(10),
                    "published" to lesson.published,
                    "verifiedBy" to lesson.verifiedBy.trim().ifBlank { "Authorized Reviewer" }.take(150),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                ref.update(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun adminSaveCategory(category: IslamicCategory): Result<Unit> {
        val docId = sanitizeDocId(category.id.ifBlank { "cat_${System.currentTimeMillis()}" })
        val path = "categories/$docId"
        return try {
            requireUserId()
            val ref = db.collection("categories").document(docId)
            val payload = mapOf(
                "code" to category.code.trim().take(8),
                "orderIndex" to category.orderIndex,
                "titleEn" to category.titleEn.trim().take(150),
                "titleAr" to category.titleAr.trim().ifBlank { category.titleEn.trim() }.take(150),
                "titleSo" to category.titleSo.trim().ifBlank { category.titleEn.trim() }.take(150),
                "descriptionEn" to category.descriptionEn.trim().take(500),
                "descriptionAr" to category.descriptionAr.trim().ifBlank { category.descriptionEn.trim() }.take(500),
                "descriptionSo" to category.descriptionSo.trim().ifBlank { category.descriptionEn.trim() }.take(500),
                "published" to category.published,
                "updatedAt" to FieldValue.serverTimestamp()
            )
            val existing = ref.get().await()
            if (existing.exists()) {
                ref.update(payload).await()
            } else {
                ref.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun adminSeedCatalogToCloud(
        categories: List<IslamicCategory>,
        lessons: List<IslamicLesson>,
        questions: List<QuizQuestion>
    ): Result<Unit> {
        return try {
            requireUserId()
            categories.forEach { adminSaveCategory(it).getOrThrow() }
            lessons.forEach { adminSaveLesson(it, isNew = false).getOrThrow() }
            questions.forEach { adminSaveQuestion(it, isNew = false).getOrThrow() }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, "seedCatalog")
            Result.failure(e)
        }
    }

    private fun logStreamError(error: Throwable, op: OperationType, path: String, expectedUid: String) {
        val firestoreError = generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) return
        val ex = firestoreError ?: (error as? Exception)
        if (ex != null && auth.currentUser?.uid == expectedUid) {
            handleFirestoreError(ex, op, path)
        }
    }

    private fun sanitizeDocId(raw: String): String {
        val cleaned = raw.replace(Regex("[^a-zA-Z0-9_\\-]"), "_")
        return cleaned.take(120).ifBlank { "item_${System.currentTimeMillis()}" }
    }

    companion object {
        const val BOOTSTRAPPED_ADMIN_EMAIL = "suhaybredson3@gmail.com"
    }
}
