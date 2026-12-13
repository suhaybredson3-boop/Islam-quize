package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.DownloadedLessonDao
import com.example.data.DownloadedLessonEntity
import com.example.data.MuhanadRepository
import com.example.data.PreferencesManager
import com.example.data.SeedCatalog
import com.example.data.SeedCatalogLessonsPart2
import com.example.data.SeedQuestionsPart1
import com.example.data.SeedQuestionsPart2
import com.example.model.AnsweredQuestionResult
import com.example.model.AppLanguage
import com.example.model.BookmarkRecord
import com.example.model.ContentReport
import com.example.model.DarkThemeMode
import com.example.model.DifficultyLevel
import com.example.model.IslamicCategory
import com.example.model.IslamicLesson
import com.example.model.LessonProgressRecord
import com.example.model.QuizMode
import com.example.model.QuizQuestion
import com.example.model.QuizResultRecord
import com.example.model.QuizSessionState
import com.example.model.QuizSummary
import com.example.model.UserProfile
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
class AppViewModel(
    private val repository: MuhanadRepository,
    private val offlineDao: DownloadedLessonDao,
    private val prefs: PreferencesManager,
    val currentUserId: String,
    val currentUserName: String,
    val currentUserEmail: String?,
    val isEmailVerified: Boolean
) : ViewModel() {

    private val _isAdmin = MutableStateFlow(
        isEmailVerified && currentUserEmail.equals(MuhanadRepository.BOOTSTRAPPED_ADMIN_EMAIL, ignoreCase = true)
    )
    val isAdmin: StateFlow<Boolean> = _isAdmin.asStateFlow()

    val language: StateFlow<AppLanguage> = prefs.languageFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), AppLanguage.ENGLISH)

    val themeMode: StateFlow<DarkThemeMode> = prefs.themeModeFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), DarkThemeMode.SYSTEM)

    private val _statusMessage = MutableStateFlow<String?>(null)
    val statusMessage: StateFlow<String?> = _statusMessage.asStateFlow()

    private val _errorBanner = MutableStateFlow<String?>(null)
    val errorBanner: StateFlow<String?> = _errorBanner.asStateFlow()

    private val bundledCategories = SeedCatalog.categories
    private val bundledLessons = SeedCatalog.lessons + SeedCatalogLessonsPart2.lessons
    private val bundledQuestions = SeedQuestionsPart1.questions + SeedQuestionsPart2.questions

    val userProfile: StateFlow<UserProfile?> = repository.observeUserProfile(currentUserId)
        .catch { err ->
            handleStreamError("profile", err)
            emit(null)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), null)

    val categories: StateFlow<List<IslamicCategory>> = _isAdmin
        .flatMapLatest { admin -> repository.observeCategories(admin) }
        .map { cloud -> mergeById(bundledCategories, cloud) { it.id }.sortedBy { it.orderIndex } }
        .catch { err ->
            handleStreamError("categories", err)
            emit(bundledCategories)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), bundledCategories)

    val lessons: StateFlow<List<IslamicLesson>> = _isAdmin
        .flatMapLatest { admin -> repository.observeLessons(admin) }
        .map { cloud -> mergeById(bundledLessons, cloud) { it.id }.sortedBy { it.orderIndex } }
        .catch { err ->
            handleStreamError("lessons", err)
            emit(bundledLessons)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), bundledLessons)

    val questions: StateFlow<List<QuizQuestion>> = _isAdmin
        .flatMapLatest { admin -> repository.observeQuestions(admin) }
        .map { cloud -> mergeById(bundledQuestions, cloud) { it.id } }
        .catch { err ->
            handleStreamError("questions", err)
            emit(bundledQuestions)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), bundledQuestions)

    val quizHistory: StateFlow<List<QuizResultRecord>> = repository.observeQuizResults(currentUserId)
        .catch { err ->
            handleStreamError("quizHistory", err)
            emit(emptyList())
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    val bookmarks: StateFlow<List<BookmarkRecord>> = repository.observeBookmarks(currentUserId)
        .catch { err ->
            handleStreamError("bookmarks", err)
            emit(emptyList())
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    val lessonProgress: StateFlow<List<LessonProgressRecord>> = repository.observeLessonProgress(currentUserId)
        .catch { err ->
            handleStreamError("lessonProgress", err)
            emit(emptyList())
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    val offlineLessons: StateFlow<List<IslamicLesson>> = offlineDao.observeAll()
        .map { entities -> entities.map { it.toLesson() } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    val contentReports: StateFlow<List<ContentReport>> = _isAdmin
        .flatMapLatest { admin -> repository.observeContentReports(currentUserId, admin) }
        .catch { err ->
            handleStreamError("contentReports", err)
            emit(emptyList())
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    val dailyQuestion: StateFlow<QuizQuestion?> = questions
        .map { list ->
            val published = list.filter { it.published }
            published.firstOrNull { it.dailyFeatured } ?: published.firstOrNull()
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), bundledQuestions.firstOrNull { it.dailyFeatured })

    val continueLesson: StateFlow<IslamicLesson?> = combine(lessons, lessonProgress) { allLessons, progress ->
        val completedIds = progress.filter { it.completed }.map { it.lessonId }.toSet()
        allLessons.firstOrNull { it.published && it.id !in completedIds } ?: allLessons.firstOrNull()
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), bundledLessons.firstOrNull())

    private val _quizSession = MutableStateFlow(QuizSessionState())
    val quizSession: StateFlow<QuizSessionState> = _quizSession.asStateFlow()

    private var timerJob: Job? = null

    init {
        viewModelScope.launch {
            val admin = repository.checkAdminMarker(currentUserId, currentUserEmail, isEmailVerified)
            _isAdmin.value = admin
        }
        viewModelScope.launch {
            repository.ensureUserProfile(currentUserName, language.value, themeMode.value)
        }
    }

    fun clearStatusMessage() {
        _statusMessage.value = null
    }

    fun clearErrorBanner() {
        _errorBanner.value = null
    }

    fun setLanguage(lang: AppLanguage) {
        viewModelScope.launch {
            prefs.setLanguage(lang)
            repository.updateUserPreferences(lang, themeMode.value)
        }
    }

    fun setThemeMode(mode: DarkThemeMode) {
        viewModelScope.launch {
            prefs.setThemeMode(mode)
            repository.updateUserPreferences(language.value, mode)
        }
    }

    fun startQuiz(
        mode: QuizMode,
        categoryId: String = "all",
        level: DifficultyLevel = DifficultyLevel.MIXED,
        specificQuestionId: String? = null
    ) {
        val pool = questions.value.filter { it.published }
        val filtered = when {
            specificQuestionId != null -> pool.filter { it.id == specificQuestionId }
            mode == QuizMode.DAILY -> {
                val featured = pool.filter { it.dailyFeatured }
                if (featured.isNotEmpty()) listOf(featured.first()) else pool.take(1)
            }
            else -> {
                pool.filter { q ->
                    val matchesCat = categoryId == "all" || q.categoryId == categoryId
                    val matchesLevel = level == DifficultyLevel.MIXED || q.level == level.code
                    matchesCat && matchesLevel
                }.ifEmpty {
                    // Fallback to category match across all levels if exact level filter has few items
                    pool.filter { categoryId == "all" || it.categoryId == categoryId }.ifEmpty { pool }
                }
            }
        }

        val targetCount = when (mode) {
            QuizMode.QUICK -> 10
            QuizMode.STANDARD -> 20
            QuizMode.CHALLENGE -> 50
            QuizMode.DAILY -> 1
            QuizMode.CATEGORY -> 10
            QuizMode.RANDOM -> 15
        }
        val selectedQuestions = if (specificQuestionId != null || mode == QuizMode.DAILY) {
            filtered.take(1)
        } else {
            filtered.shuffled().take(targetCount.coerceAtMost(filtered.size))
        }

        if (selectedQuestions.isEmpty()) {
            _errorBanner.value = "No published questions available for this selection."
            return
        }

        _quizSession.value = QuizSessionState(
            active = true,
            mode = mode,
            categoryId = categoryId,
            level = level,
            questions = selectedQuestions,
            currentIndex = 0,
            selectedIndices = emptySet(),
            submittedCurrent = false,
            secondsRemaining = 59,
            totalSecondsUsed = 0,
            results = emptyList(),
            completedSummary = null
        )
        startQuestionTimer()
    }

    fun toggleOptionSelection(optionIndex: Int) {
        _quizSession.update { state ->
            if (!state.active || state.submittedCurrent) return@update state
            val q = state.currentQuestion ?: return@update state
            val updated = if (q.multiSelect) {
                if (optionIndex in state.selectedIndices) state.selectedIndices - optionIndex
                else state.selectedIndices + optionIndex
            } else {
                setOf(optionIndex)
            }
            state.copy(selectedIndices = updated)
        }
    }

    fun submitCurrentAnswer(timedOut: Boolean = false) {
        timerJob?.cancel()
        _quizSession.update { state ->
            if (!state.active || state.submittedCurrent) return@update state
            val q = state.currentQuestion ?: return@update state
            val expected = q.correctIndices.map { it.toInt() }.toSet()
            val chosen = if (timedOut) emptySet() else state.selectedIndices
            val isCorrect = !timedOut && chosen.isNotEmpty() && chosen == expected
            val spent = (59 - state.secondsRemaining).coerceIn(1, 59)

            val resultItem = AnsweredQuestionResult(
                question = q,
                selectedIndices = chosen,
                correct = isCorrect,
                timedOut = timedOut,
                secondsSpent = spent
            )
            state.copy(
                submittedCurrent = true,
                totalSecondsUsed = state.totalSecondsUsed + spent,
                results = state.results + resultItem
            )
        }
    }

    fun nextOrFinishQuiz() {
        val state = _quizSession.value
        if (!state.active) return
        if (state.currentIndex + 1 < state.questions.size) {
            _quizSession.update {
                it.copy(
                    currentIndex = it.currentIndex + 1,
                    selectedIndices = emptySet(),
                    submittedCurrent = false,
                    secondsRemaining = 59
                )
            }
            startQuestionTimer()
        } else {
            finishQuizSession()
        }
    }

    fun abandonQuiz() {
        timerJob?.cancel()
        _quizSession.value = QuizSessionState()
    }

    private fun finishQuizSession() {
        timerJob?.cancel()
        val state = _quizSession.value
        val total = state.results.size.coerceAtLeast(1)
        val correct = state.results.count { it.correct }
        val incorrect = total - correct
        val pct = ((correct * 100.0) / total).toInt().coerceIn(0, 100)

        val missedLessonIds = state.results
            .filter { !it.correct }
            .mapNotNull { it.question.recommendedLessonId.takeIf(String::isNotBlank) }
            .distinct()
        val allLessons = lessons.value
        val recommended = if (missedLessonIds.isNotEmpty()) {
            allLessons.filter { it.id in missedLessonIds }.take(4)
        } else {
            allLessons.filter { state.categoryId == "all" || it.categoryId == state.categoryId }.take(3)
        }

        val summary = QuizSummary(
            mode = state.mode,
            categoryId = state.categoryId,
            level = state.level,
            totalQuestions = total,
            correctCount = correct,
            incorrectCount = incorrect,
            percentage = pct,
            timeUsedSeconds = state.totalSecondsUsed,
            results = state.results,
            recommendedLessons = recommended
        )

        _quizSession.update {
            it.copy(active = false, completedSummary = summary)
        }

        viewModelScope.launch {
            repository.saveQuizResult(summary, language.value).onFailure { err ->
                _errorBanner.value = err.localizedMessage ?: "Failed to save quiz result."
            }
        }
    }

    private fun startQuestionTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            for (sec in 59 downTo 1) {
                delay(1000L)
                val current = _quizSession.value
                if (!current.active || current.submittedCurrent) return@launch
                _quizSession.update { it.copy(secondsRemaining = sec - 1) }
                if (sec - 1 == 0) {
                    submitCurrentAnswer(timedOut = true)
                    return@launch
                }
            }
        }
    }

    fun toggleBookmark(itemType: String, itemId: String, categoryId: String) {
        val isSaved = bookmarks.value.any { it.itemType == itemType && it.itemId == itemId }
        viewModelScope.launch {
            repository.toggleBookmark(itemType, itemId, categoryId, isSaved).onFailure { err ->
                _errorBanner.value = err.localizedMessage
            }
        }
    }

    fun toggleLessonCompleted(lesson: IslamicLesson) {
        val current = lessonProgress.value.firstOrNull { it.lessonId == lesson.id }
        val newCompleted = !(current?.completed ?: false)
        val offline = current?.downloadedOffline ?: offlineLessons.value.any { it.id == lesson.id }
        viewModelScope.launch {
            repository.upsertLessonProgress(lesson.id, lesson.categoryId, newCompleted, offline)
                .onFailure { err -> _errorBanner.value = err.localizedMessage }
        }
    }

    fun toggleOfflineDownload(lesson: IslamicLesson) {
        val isDownloaded = offlineLessons.value.any { it.id == lesson.id }
        val current = lessonProgress.value.firstOrNull { it.lessonId == lesson.id }
        val completed = current?.completed ?: false
        viewModelScope.launch {
            if (isDownloaded) {
                offlineDao.deleteById(lesson.id)
                repository.upsertLessonProgress(lesson.id, lesson.categoryId, completed, false)
            } else {
                offlineDao.upsert(DownloadedLessonEntity.fromLesson(lesson))
                repository.upsertLessonProgress(lesson.id, lesson.categoryId, completed, true)
            }
        }
    }

    fun submitContentReport(targetType: String, targetId: String, targetTitle: String, reason: String) {
        viewModelScope.launch {
            repository.submitContentReport(currentUserName, targetType, targetId, targetTitle, reason)
                .onSuccess { _statusMessage.value = "Report submitted for scholarly review." }
                .onFailure { err -> _errorBanner.value = err.localizedMessage }
        }
    }

    // --- ADMIN ACTIONS ---
    fun adminSaveQuestion(question: QuizQuestion, isNew: Boolean) {
        if (!_isAdmin.value) return
        viewModelScope.launch {
            repository.adminSaveQuestion(question, isNew)
                .onSuccess { _statusMessage.value = "Question saved." }
                .onFailure { err -> _errorBanner.value = err.localizedMessage }
        }
    }

    fun adminDeleteQuestion(questionId: String) {
        if (!_isAdmin.value) return
        viewModelScope.launch {
            repository.adminDeleteQuestion(questionId)
                .onSuccess { _statusMessage.value = "Question deleted." }
                .onFailure { err -> _errorBanner.value = err.localizedMessage }
        }
    }

    fun adminSaveLesson(lesson: IslamicLesson, isNew: Boolean) {
        if (!_isAdmin.value) return
        viewModelScope.launch {
            repository.adminSaveLesson(lesson, isNew)
                .onSuccess { _statusMessage.value = "Lesson saved." }
                .onFailure { err -> _errorBanner.value = err.localizedMessage }
        }
    }

    fun adminSaveCategory(category: IslamicCategory) {
        if (!_isAdmin.value) return
        viewModelScope.launch {
            repository.adminSaveCategory(category)
                .onSuccess { _statusMessage.value = "Category updated." }
                .onFailure { err -> _errorBanner.value = err.localizedMessage }
        }
    }

    fun adminReviewReport(reportId: String, status: String, reviewerNote: String) {
        if (!_isAdmin.value) return
        viewModelScope.launch {
            repository.adminReviewReport(reportId, status, reviewerNote)
                .onSuccess { _statusMessage.value = "Report marked as $status." }
                .onFailure { err -> _errorBanner.value = err.localizedMessage }
        }
    }

    fun adminPublishStarterCatalog() {
        if (!_isAdmin.value) return
        viewModelScope.launch {
            repository.adminSeedCatalogToCloud(bundledCategories, bundledLessons, bundledQuestions)
                .onSuccess { _statusMessage.value = "Starter catalog published to Firestore." }
                .onFailure { err -> _errorBanner.value = err.localizedMessage }
        }
    }

    private fun handleStreamError(tag: String, error: Throwable) {
        val firestoreError = generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) throw error
        val root = firestoreError ?: error
        Log.w("AppViewModel", "Stream error [$tag]", root)
    }

    private fun <T> mergeById(base: List<T>, cloud: List<T>, idSelector: (T) -> String): List<T> {
        val map = LinkedHashMap<String, T>()
        base.forEach { map[idSelector(it)] = it }
        cloud.forEach { map[idSelector(it)] = it }
        return map.values.toList()
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}
