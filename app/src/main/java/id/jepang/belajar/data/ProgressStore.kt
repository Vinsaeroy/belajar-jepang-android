package id.jepang.belajar.data

import android.content.Context
import android.content.SharedPreferences
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class ProgressStore(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("belajar_jepang_prefs", Context.MODE_PRIVATE)

    fun bestScore(level: JlptLevel): Int = prefs.getInt("best_${level.name}", 0)

    fun saveBestScore(level: JlptLevel, score: Int) {
        if (score > bestScore(level)) {
            prefs.edit().putInt("best_${level.name}", score).apply()
        }
    }

    fun streak(): Int = prefs.getInt("streak", 0)

    fun lastStudyDate(): String = prefs.getString("last_study_date", "") ?: ""

    private fun dateString(daysAgo: Int = 0): String {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -daysAgo)
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(cal.time)
    }

    /** Panggil saat pengguna belajar hari ini. Menghitung streak beruntun. */
    fun markStudiedToday() {
        val today = dateString(0)
        val last = lastStudyDate()
        if (last == today) return
        val yesterday = dateString(1)
        val newStreak = if (last == yesterday) streak() + 1 else 1
        prefs.edit()
            .putString("last_study_date", today)
            .putInt("streak", newStreak)
            .apply()
    }

    fun totalQuizzes(): Int = prefs.getInt("total_quizzes", 0)

    fun incrementQuizzes() {
        prefs.edit().putInt("total_quizzes", totalQuizzes() + 1).apply()
        markStudiedToday()
    }

    // --- Skor ujian (mode Ujian / simulasi JLPT, skala 0-180) ---
    fun bestExamScore(level: JlptLevel): Int = prefs.getInt("exam_best_${level.name}", 0)

    fun saveBestExamScore(level: JlptLevel, score: Int) {
        if (score > bestExamScore(level)) {
            prefs.edit().putInt("exam_best_${level.name}", score).apply()
        }
    }

    // --- Target SSW & skor ujian SSW (mode Ujian SSW, 8 bidang) ---
    fun sswTargetField(): String = prefs.getString("ssw_target_field", "") ?: ""

    fun saveSswTargetField(fieldId: String) {
        prefs.edit().putString("ssw_target_field", fieldId).apply()
    }

    fun bestSswScore(fieldId: String): Int = prefs.getInt("ssw_best_$fieldId", 0)

    fun saveBestSswScore(fieldId: String, score: Int) {
        if (score > bestSswScore(fieldId)) {
            prefs.edit().putInt("ssw_best_$fieldId", score).apply()
        }
    }

    fun sswCount(fieldId: String): Int = prefs.getInt("ssw_count_$fieldId", 0)

    fun incrementSswExams(fieldId: String) {
        prefs.edit().putInt("ssw_count_$fieldId", sswCount(fieldId) + 1).apply()
        markStudiedToday()
    }

    fun examCount(level: JlptLevel): Int = prefs.getInt("exam_count_${level.name}", 0)

    // --- Skor ujian JFT-Basic (simulasi, skala 10-250) ---
    fun bestJftScore(): Int = prefs.getInt("jft_best_score", 0)

    fun saveBestJftScore(score: Int) {
        if (score > bestJftScore()) {
            prefs.edit().putInt("jft_best_score", score).apply()
        }
    }

    fun jftCount(): Int = prefs.getInt("jft_count", 0)

    fun incrementJftExams() {
        prefs.edit().putInt("jft_count", jftCount() + 1).apply()
        markStudiedToday()
    }

    fun incrementExams(level: JlptLevel) {
        prefs.edit().putInt("exam_count_${level.name}", examCount(level) + 1).apply()
        markStudiedToday()
    }

    fun learnedKana(): Set<String> =
        prefs.getStringSet("learned_kana", emptySet()) ?: emptySet()

    fun toggleKana(kana: String) {
        val set = learnedKana().toMutableSet()
        if (set.contains(kana)) set.remove(kana) else set.add(kana)
        prefs.edit().putStringSet("learned_kana", set).apply()
        markStudiedToday()
    }

    fun isKanaLearned(kana: String): Boolean = learnedKana().contains(kana)

    // --- Riwayat latihan (mode Latihan, per level & kategori) ---
    fun practiceCount(level: JlptLevel): Int = prefs.getInt("practice_count_${level.name}", 0)

    fun practiceBest(level: JlptLevel, category: QuestionCategory): Int =
        prefs.getInt("practice_best_${level.name}_${category.name}", 0)

    fun practiceTotalAnswered(level: JlptLevel): Int =
        prefs.getInt("practice_total_${level.name}", 0)

    fun savePracticeResult(level: JlptLevel, category: QuestionCategory, score: Int, total: Int) {
        val bestKey = "practice_best_${level.name}_${category.name}"
        if (score > prefs.getInt(bestKey, 0)) {
            prefs.edit().putInt(bestKey, score).apply()
        }
        prefs.edit()
            .putInt("practice_count_${level.name}", practiceCount(level) + 1)
            .putInt("practice_total_${level.name}", practiceTotalAnswered(level) + total)
            .apply()
        markStudiedToday()
    }

    // --- Mode tampilan (terang / gelap / ikuti sistem) ---
    fun themeMode(): String = prefs.getString("theme_mode", "system") ?: "system"

    fun saveThemeMode(mode: String) {
        prefs.edit().putString("theme_mode", mode).apply()
    }
}
