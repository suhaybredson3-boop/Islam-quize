package com.example.model

enum class AppLanguage(
    val code: String,
    val nativeLabel: String,
    val shortCode: String,
    val isRtl: Boolean
) {
    ENGLISH("en", "English", "EN", false),
    ARABIC("ar", "العربية", "عربي", true),
    SOMALI("so", "Soomaali", "SO", false);

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code.equals(code, ignoreCase = true) } ?: ENGLISH
    }
}

enum class DarkThemeMode(val code: String) {
    SYSTEM("system"),
    LIGHT("light"),
    DARK("dark");

    companion object {
        fun fromCode(code: String?): DarkThemeMode =
            entries.firstOrNull { it.code.equals(code, ignoreCase = true) } ?: SYSTEM
    }
}

enum class DifficultyLevel(val code: String) {
    BEGINNER("beginner"),
    INTERMEDIATE("intermediate"),
    ADVANCED("advanced"),
    MIXED("mixed");

    companion object {
        fun fromCode(code: String?): DifficultyLevel =
            entries.firstOrNull { it.code.equals(code, ignoreCase = true) } ?: BEGINNER
    }
}

enum class QuizMode(val code: String, val defaultCount: Int) {
    QUICK("quick", 10),
    STANDARD("standard", 20),
    CHALLENGE("challenge", 50),
    DAILY("daily", 1),
    CATEGORY("category", 10),
    RANDOM("random", 15);

    companion object {
        fun fromCode(code: String?): QuizMode =
            entries.firstOrNull { it.code.equals(code, ignoreCase = true) } ?: QUICK
    }
}
