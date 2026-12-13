package com.example

import com.example.data.SeedCatalog
import com.example.data.SeedCatalogLessonsPart2
import com.example.data.SeedQuestionsPart1
import com.example.data.SeedQuestionsPart2
import com.example.localization.AppStrings
import com.example.model.AppLanguage
import com.example.model.DarkThemeMode
import com.example.model.DifficultyLevel
import com.example.model.QuizMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun allElevenCategoriesPresentWithTrilingualContent() {
        val categories = SeedCatalog.categories
        assertEquals(11, categories.size)
        val expectedCodes = listOf("A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K")
        assertEquals(expectedCodes, categories.map { it.code })

        categories.forEach { cat ->
            assertTrue("Missing EN title for ${cat.id}", cat.titleEn.isNotBlank())
            assertTrue("Missing AR title for ${cat.id}", cat.titleAr.isNotBlank())
            assertTrue("Missing SO title for ${cat.id}", cat.titleSo.isNotBlank())
            assertTrue("Missing EN desc for ${cat.id}", cat.descriptionEn.isNotBlank())
            assertTrue("Missing AR desc for ${cat.id}", cat.descriptionAr.isNotBlank())
            assertTrue("Missing SO desc for ${cat.id}", cat.descriptionSo.isNotBlank())
        }
    }

    @Test
    fun allTwentyTwoLessonsHaveVerifiedSourcesAndTrilingualBody() {
        val allLessons = SeedCatalog.lessons + SeedCatalogLessonsPart2.lessons
        assertEquals(22, allLessons.size)
        val categoryIds = SeedCatalog.categories.map { it.id }.toSet()

        allLessons.forEach { lesson ->
            assertTrue("Invalid category ${lesson.categoryId}", lesson.categoryId in categoryIds)
            assertTrue(lesson.level in setOf("beginner", "intermediate", "advanced"))
            AppLanguage.entries.forEach { lang ->
                assertTrue("Blank title (${lang.code}) on ${lesson.id}", lesson.title(lang).isNotBlank())
                assertTrue("Blank summary (${lang.code}) on ${lesson.id}", lesson.summary(lang).isNotBlank())
                assertTrue("Blank body (${lang.code}) on ${lesson.id}", lesson.body(lang).isNotBlank())
                assertTrue("Empty keyFacts (${lang.code}) on ${lesson.id}", lesson.keyFacts(lang).isNotEmpty())
            }
            assertTrue(
                "Lesson ${lesson.id} must cite Quran or Hadith",
                lesson.quranReference.isNotBlank() || lesson.hadithReference.isNotBlank()
            )
        }
    }

    @Test
    fun allFiftyFiveQuestionsHaveFourOptionsSourcesAndAllDifficultyLevels() {
        val allQuestions = SeedQuestionsPart1.questions + SeedQuestionsPart2.questions
        assertEquals(55, allQuestions.size)
        val categoryIds = SeedCatalog.categories.map { it.id }.toSet()

        allQuestions.forEach { q ->
            assertTrue("Invalid category ${q.categoryId}", q.categoryId in categoryIds)
            assertTrue(q.level in setOf("beginner", "intermediate", "advanced"))
            assertTrue("Question ${q.id} missing source", q.sourceReference.isNotBlank())
            assertTrue("Question ${q.id} missing authenticity grade", q.authenticityGrade.isNotBlank())
            assertTrue("Question ${q.id} missing correct index", q.correctIndices.isNotEmpty())
            assertTrue(q.correctIndices.all { it in 0L..3L })

            AppLanguage.entries.forEach { lang ->
                assertTrue("Blank question (${lang.code}) on ${q.id}", q.questionText(lang).isNotBlank())
                val opts = q.options(lang)
                assertEquals("Need 4 options (${lang.code}) on ${q.id}", 4, opts.size)
                assertTrue("Blank option (${lang.code}) on ${q.id}", opts.all { it.isNotBlank() })
                assertTrue("Blank explanation (${lang.code}) on ${q.id}", q.explanation(lang).isNotBlank())
            }
        }

        val levels = allQuestions.map { it.level }.toSet()
        assertTrue("beginner" in levels)
        assertTrue("intermediate" in levels)
        assertTrue("advanced" in levels)
        assertTrue("At least one daily featured question required", allQuestions.any { it.dailyFeatured })
    }

    @Test
    fun languageRtlAndStringsAreProperlyConfigured() {
        assertFalse(AppLanguage.ENGLISH.isRtl)
        assertTrue(AppLanguage.ARABIC.isRtl)
        assertFalse(AppLanguage.SOMALI.isRtl)

        val en = AppStrings.forLanguage(AppLanguage.ENGLISH)
        val ar = AppStrings.forLanguage(AppLanguage.ARABIC)
        val so = AppStrings.forLanguage(AppLanguage.SOMALI)

        assertNotEquals(en.navHome, ar.navHome)
        assertNotEquals(en.navHome, so.navHome)
        assertNotEquals(ar.navHome, so.navHome)
        assertEquals(QuizMode.QUICK, QuizMode.fromCode("quick"))
        assertEquals(DifficultyLevel.ADVANCED, DifficultyLevel.fromCode("advanced"))
        assertEquals(DarkThemeMode.DARK, DarkThemeMode.fromCode("dark"))
    }
}
