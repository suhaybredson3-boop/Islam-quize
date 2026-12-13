package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.model.AppLanguage
import com.example.model.DarkThemeMode
import com.example.model.IslamicLesson
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "muhanad_prefs")

class PreferencesManager(context: Context) {
    private val appContext = context.applicationContext

    private object Keys {
        val LANGUAGE = stringPreferencesKey("preferred_language")
        val THEME_MODE = stringPreferencesKey("dark_theme_mode")
        val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
    }

    val languageFlow: Flow<AppLanguage> = appContext.dataStore.data.map { prefs ->
        AppLanguage.fromCode(prefs[Keys.LANGUAGE])
    }

    val themeModeFlow: Flow<DarkThemeMode> = appContext.dataStore.data.map { prefs ->
        DarkThemeMode.fromCode(prefs[Keys.THEME_MODE])
    }

    val onboardingCompletedFlow: Flow<Boolean> = appContext.dataStore.data.map { prefs ->
        prefs[Keys.ONBOARDING_COMPLETED] ?: false
    }

    suspend fun setLanguage(language: AppLanguage) {
        appContext.dataStore.edit { it[Keys.LANGUAGE] = language.code }
    }

    suspend fun setThemeMode(mode: DarkThemeMode) {
        appContext.dataStore.edit { it[Keys.THEME_MODE] = mode.code }
    }

    suspend fun setOnboardingCompleted(done: Boolean) {
        appContext.dataStore.edit { it[Keys.ONBOARDING_COMPLETED] = done }
    }
}

@Entity(tableName = "downloaded_lessons")
data class DownloadedLessonEntity(
    @PrimaryKey val id: String,
    val categoryId: String,
    val level: String,
    val orderIndex: Long,
    val titleEn: String,
    val titleAr: String,
    val titleSo: String,
    val summaryEn: String,
    val summaryAr: String,
    val summarySo: String,
    val bodyEn: String,
    val bodyAr: String,
    val bodySo: String,
    val quranReference: String,
    val quranArabic: String,
    val hadithReference: String,
    val hadithGrade: String,
    val hadithArabic: String,
    val keyFactsEnJoined: String,
    val keyFactsArJoined: String,
    val keyFactsSoJoined: String,
    val verifiedBy: String,
    val savedAtMillis: Long
) {
    fun toLesson(): IslamicLesson = IslamicLesson(
        id = id,
        categoryId = categoryId,
        level = level,
        orderIndex = orderIndex,
        titleEn = titleEn,
        titleAr = titleAr,
        titleSo = titleSo,
        summaryEn = summaryEn,
        summaryAr = summaryAr,
        summarySo = summarySo,
        bodyEn = bodyEn,
        bodyAr = bodyAr,
        bodySo = bodySo,
        quranReference = quranReference,
        quranArabic = quranArabic,
        hadithReference = hadithReference,
        hadithGrade = hadithGrade,
        hadithArabic = hadithArabic,
        keyFactsEn = keyFactsEnJoined.split("\n").filter { it.isNotBlank() },
        keyFactsAr = keyFactsArJoined.split("\n").filter { it.isNotBlank() },
        keyFactsSo = keyFactsSoJoined.split("\n").filter { it.isNotBlank() },
        published = true,
        verifiedBy = verifiedBy
    )

    companion object {
        fun fromLesson(lesson: IslamicLesson): DownloadedLessonEntity = DownloadedLessonEntity(
            id = lesson.id,
            categoryId = lesson.categoryId,
            level = lesson.level,
            orderIndex = lesson.orderIndex,
            titleEn = lesson.titleEn,
            titleAr = lesson.titleAr,
            titleSo = lesson.titleSo,
            summaryEn = lesson.summaryEn,
            summaryAr = lesson.summaryAr,
            summarySo = lesson.summarySo,
            bodyEn = lesson.bodyEn,
            bodyAr = lesson.bodyAr,
            bodySo = lesson.bodySo,
            quranReference = lesson.quranReference,
            quranArabic = lesson.quranArabic,
            hadithReference = lesson.hadithReference,
            hadithGrade = lesson.hadithGrade,
            hadithArabic = lesson.hadithArabic,
            keyFactsEnJoined = lesson.keyFactsEn.joinToString("\n"),
            keyFactsArJoined = lesson.keyFactsAr.joinToString("\n"),
            keyFactsSoJoined = lesson.keyFactsSo.joinToString("\n"),
            verifiedBy = lesson.verifiedBy,
            savedAtMillis = System.currentTimeMillis()
        )
    }
}

@Dao
interface DownloadedLessonDao {
    @Query("SELECT * FROM downloaded_lessons ORDER BY savedAtMillis DESC")
    fun observeAll(): Flow<List<DownloadedLessonEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(lesson: DownloadedLessonEntity)

    @Query("DELETE FROM downloaded_lessons WHERE id = :lessonId")
    suspend fun deleteById(lessonId: String)
}

@Database(entities = [DownloadedLessonEntity::class], version = 1, exportSchema = false)
abstract class MuhanadOfflineDatabase : RoomDatabase() {
    abstract fun downloadedLessonDao(): DownloadedLessonDao

    companion object {
        @Volatile
        private var INSTANCE: MuhanadOfflineDatabase? = null

        fun getInstance(context: Context): MuhanadOfflineDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    MuhanadOfflineDatabase::class.java,
                    "muhanad_offline_lessons.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
