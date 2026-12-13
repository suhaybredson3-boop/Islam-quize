package com.example.model

data class AnsweredQuestionResult(
    val question: QuizQuestion,
    val selectedIndices: Set<Int>,
    val correct: Boolean,
    val timedOut: Boolean,
    val secondsSpent: Int
)

data class QuizSessionState(
    val active: Boolean = false,
    val mode: QuizMode = QuizMode.QUICK,
    val categoryId: String = "all",
    val level: DifficultyLevel = DifficultyLevel.MIXED,
    val questions: List<QuizQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val selectedIndices: Set<Int> = emptySet(),
    val submittedCurrent: Boolean = false,
    val secondsRemaining: Int = 59,
    val totalSecondsUsed: Int = 0,
    val results: List<AnsweredQuestionResult> = emptyList(),
    val completedSummary: QuizSummary? = null
) {
    val currentQuestion: QuizQuestion?
        get() = questions.getOrNull(currentIndex)
}

data class QuizSummary(
    val mode: QuizMode,
    val categoryId: String,
    val level: DifficultyLevel,
    val totalQuestions: Int,
    val correctCount: Int,
    val incorrectCount: Int,
    val percentage: Int,
    val timeUsedSeconds: Int,
    val results: List<AnsweredQuestionResult>,
    val recommendedLessons: List<IslamicLesson>
)

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}
