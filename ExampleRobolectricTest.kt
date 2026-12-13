package com.example

import android.content.Context
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.unit.LayoutDirection
import androidx.test.core.app.ApplicationProvider
import com.example.data.SeedCatalog
import com.example.data.SeedCatalogLessonsPart2
import com.example.data.SeedQuestionsPart1
import com.example.localization.AppStrings
import com.example.model.AnsweredQuestionResult
import com.example.model.AppLanguage
import com.example.model.DarkThemeMode
import com.example.model.DifficultyLevel
import com.example.model.QuizMode
import com.example.model.QuizSessionState
import com.example.model.QuizSummary
import com.example.ui.screens.ActiveQuizScreen
import com.example.ui.screens.AdminDashboardScreen
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.QuizResultScreen
import com.example.ui.screens.QuizSetupScreen
import com.example.ui.theme.MuhanadTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun readAppNameMatchesMuhanadAi() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Muhanad AI", appName)
    }

    @Test
    fun arabicLanguageAppliesRtlLayoutDirection() {
        var resolvedDirection: LayoutDirection? = null
        val arabic = AppLanguage.ARABIC
        composeTestRule.setContent {
            val dir = if (arabic.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr
            CompositionLocalProvider(LocalLayoutDirection provides dir) {
                MuhanadTheme(
                    darkThemeMode = DarkThemeMode.LIGHT,
                    isArabic = arabic == AppLanguage.ARABIC
                ) {
                    resolvedDirection = LocalLayoutDirection.current
                }
            }
        }
        composeTestRule.waitForIdle()
        assertEquals(LayoutDirection.Rtl, resolvedDirection)
    }

    @Test
    fun quizSetupStartsQuizWithChosenLevelAndCategory() {
        var startedMode: QuizMode? = null
        var startedCat: String? = null
        var startedLevel: DifficultyLevel? = null
        val strings = AppStrings.forLanguage(AppLanguage.ENGLISH)

        composeTestRule.setContent {
            MuhanadTheme {
                QuizSetupScreen(
                    strings = strings,
                    language = AppLanguage.ENGLISH,
                    categories = SeedCatalog.categories,
                    onStartQuiz = { m, c, l ->
                        startedMode = m
                        startedCat = c
                        startedLevel = l
                    }
                )
            }
        }

        composeTestRule.onNodeWithTag("quiz_level_beginner").performClick()
        composeTestRule.onNodeWithTag("quiz_cat_quran").performClick()
        composeTestRule.onNodeWithTag("quiz_mode_card_quick").performClick()

        assertEquals(QuizMode.CATEGORY, startedMode)
        assertEquals("quran", startedCat)
        assertEquals(DifficultyLevel.BEGINNER, startedLevel)
    }

    @Test
    fun activeQuizShows59sTimerFeedbackAndSourceReference() {
        val question = SeedQuestionsPart1.questions.first()
        val strings = AppStrings.forLanguage(AppLanguage.ENGLISH)
        var selected = emptySet<Int>()
        var submitted = false

        val sessionState = androidx.compose.runtime.mutableStateOf(
            QuizSessionState(
                active = true,
                mode = QuizMode.QUICK,
                categoryId = "quran",
                level = DifficultyLevel.BEGINNER,
                questions = listOf(question),
                currentIndex = 0,
                selectedIndices = emptySet(),
                submittedCurrent = false,
                secondsRemaining = 59
            )
        )

        composeTestRule.setContent {
            MuhanadTheme {
                ActiveQuizScreen(
                    session = sessionState.value,
                    strings = strings,
                    language = AppLanguage.ENGLISH,
                    bookmarks = emptyList(),
                    onToggleOption = { idx ->
                        selected = setOf(idx)
                        sessionState.value = sessionState.value.copy(selectedIndices = selected)
                    },
                    onSubmitAnswer = {
                        submitted = true
                        val correct = selected == question.correctIndices.map { it.toInt() }.toSet()
                        sessionState.value = sessionState.value.copy(
                            submittedCurrent = true,
                            results = listOf(
                                AnsweredQuestionResult(
                                    question = question,
                                    selectedIndices = selected,
                                    correct = correct,
                                    timedOut = false,
                                    secondsSpent = 7
                                )
                            )
                        )
                    },
                    onNextOrFinish = {},
                    onToggleBookmark = { _, _ -> },
                    onSubmitReport = { _, _, _ -> },
                    onQuitQuiz = {}
                )
            }
        }

        composeTestRule.onNodeWithTag("quiz_timer_pill").assertIsDisplayed()
        composeTestRule.onNodeWithTag("quiz_submit_btn").performScrollTo().assertIsNotEnabled()
        composeTestRule.onNodeWithTag("quiz_option_0").performScrollTo().performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("quiz_submit_btn").performScrollTo().assertIsEnabled().performClick()
        composeTestRule.waitForIdle()

        assertTrue(submitted)
        composeTestRule.onNodeWithText(strings.correctFeedback, substring = true).performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithText(question.sourceReference, substring = true).performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithTag("quiz_next_btn").performScrollTo().assertIsDisplayed()
    }

    @Test
    fun quizResultDisplaysScoreStatsAndRecommendedLessons() {
        val q = SeedQuestionsPart1.questions.first()
        val lesson = SeedCatalog.lessons.first()
        val strings = AppStrings.forLanguage(AppLanguage.SOMALI)
        val summary = QuizSummary(
            mode = QuizMode.QUICK,
            categoryId = "quran",
            level = DifficultyLevel.BEGINNER,
            totalQuestions = 1,
            correctCount = 1,
            incorrectCount = 0,
            percentage = 100,
            timeUsedSeconds = 14,
            results = listOf(AnsweredQuestionResult(q, setOf(0), correct = true, timedOut = false, secondsSpent = 14)),
            recommendedLessons = listOf(lesson)
        )

        composeTestRule.setContent {
            MuhanadTheme {
                QuizResultScreen(
                    summary = summary,
                    strings = strings,
                    language = AppLanguage.SOMALI,
                    onOpenLesson = {},
                    onRetake = {},
                    onDone = {}
                )
            }
        }

        composeTestRule.onNodeWithText("100%").assertIsDisplayed()
        composeTestRule.onNodeWithText(lesson.title(AppLanguage.SOMALI)).assertIsDisplayed()
        composeTestRule.onNodeWithTag("result_done_btn").assertIsDisplayed()
    }

    @Test
    fun librarySearchFiltersLessonsAndOpensSelectedLesson() {
        val lessons = SeedCatalog.lessons + SeedCatalogLessonsPart2.lessons
        val strings = AppStrings.forLanguage(AppLanguage.ENGLISH)
        var openedLessonId: String? = null

        composeTestRule.setContent {
            MuhanadTheme {
                LibraryScreen(
                    strings = strings,
                    language = AppLanguage.ENGLISH,
                    categories = SeedCatalog.categories,
                    lessons = lessons,
                    questions = SeedQuestionsPart1.questions,
                    bookmarks = emptyList(),
                    lessonProgress = emptyList(),
                    offlineLessonIds = emptySet(),
                    selectedCategoryId = null,
                    onSelectCategory = {},
                    onOpenLesson = { openedLessonId = it },
                    onStartCategoryQuiz = {}
                )
            }
        }

        composeTestRule.onNodeWithTag("library_search_input").performTextInput("Cave Hira")
        composeTestRule.onNodeWithTag("lesson_card_les_quran_2").performClick()
        assertEquals("les_quran_2", openedLessonId)
    }

    @Test
    fun adminDashboardEnforcesAuthorizationFlag() {
        val strings = AppStrings.forLanguage(AppLanguage.ENGLISH)
        val isAdminState = androidx.compose.runtime.mutableStateOf(false)

        composeTestRule.setContent {
            MuhanadTheme {
                AdminDashboardScreen(
                    isAdmin = isAdminState.value,
                    strings = strings,
                    language = AppLanguage.ENGLISH,
                    categories = SeedCatalog.categories,
                    lessons = SeedCatalog.lessons,
                    questions = SeedQuestionsPart1.questions,
                    reports = emptyList(),
                    onSaveQuestion = { _, _ -> },
                    onDeleteQuestion = {},
                    onSaveLesson = { _, _ -> },
                    onSaveCategory = {},
                    onReviewReport = { _, _, _ -> },
                    onPublishStarterCatalog = {}
                )
            }
        }

        composeTestRule.onNodeWithText(strings.adminOnlyWarning).assertIsDisplayed()

        isAdminState.value = true
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("admin_add_question_btn").assertIsDisplayed()
        composeTestRule.onNodeWithTag("admin_publish_starter_btn").assertIsDisplayed()
    }
}
