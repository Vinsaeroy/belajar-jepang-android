package id.jepang.belajar.data

import kotlin.math.roundToInt

/**
 * Mode "Ujian" — SIMULASI ujian JLPT, bukan ujian resmi.
 *
 * SUMBER SOAL — JUJUR. Baca sebelum mengubah file ini:
 * - Soal ujian asli JLPT TIDAK PERNAH dipublikasikan oleh JEES dan
 *   berhak cipta; soal asli TIDAK BOLEH disalin ke aplikasi ini.
 * - Soal contoh resmi JLPT (gratis di jlpt.jp) TIDAK disertakan di sini:
 *   situs jlpt.jp sedang maintenance (dicek 2026-12-02 dan 2026-12-03,
 *   halaman hanya menampilkan pemberitahuan maintenance), sehingga teks
 *   resminya tidak bisa diverifikasi langsung; menyalin soal dari blog
 *   pihak ketiga berisiko salah / melanggar hak cipta. Pengguna diarahkan
 *   ke jlpt.jp lewat catatan di ExamScreen.
 * - SEMUA soal ujian di aplikasi ini adalah "Latihan gaya JLPT": soal
 *   original yang dibuat untuk aplikasi ini, mengikuti format, jenis soal,
 *   dan tingkat kesulitan JLPT. Tidak ada satu pun yang dilabeli sebagai
 *   soal asli / soal contoh resmi / past paper.
 *
 * KISI-KISI RESMI (tipe soal per level) — TERVERIFIKASI 2026-12-03:
 * jlpt.jp masih maintenance saat dicek, jadi tabel ini diverifikasi dengan
 * TIGA ringkasan independen yang semuanya mengutip tabel resmi jlpt.jp
 * ("Test sections" / 問題形式) dan ketiganya SEPAKAT:
 * - codexdungeon.com/guides/jlpt-question-types-mondai (diperbarui 2026-11-12)
 * - nihongon5n1.app/blog/guides/jlpt-test-structure-and-scoring
 * - kantanjlpt.com/blog/jlpt-test-format, dan glossa.study/exams/jlpt
 *   (untuk waktu per bagian dan ambang lulus).
 * Jumlah tipe soal resmi: N5 = 14, N4 = 15, N3 = 17, N2 = 19, N1 = 18.
 * - Kosakata: 漢字読み (semua level), 表記 (N5–N2), 語形成 (N2 saja),
 *   文脈規定 (semua level), 言い換え類義 (semua level), 用法 (N4–N1).
 * - Tata bahasa: 文の文法1, 文の文法2 (susun kalimat ★), 文章の文法
 *   (semua level).
 * - Membaca: 内容理解（短文）(semua level), 内容理解（中文）(semua level),
 *   内容理解（長文）(N3, N1), 統合理解 (N2, N1), 主張理解（長文）(N2, N1),
 *   情報検索 (semua level).
 * - Mendengarkan: 課題理解 (semua level), ポイント理解 (semua level),
 *   概要理解 (N3–N1), 発話表現 (N5–N3), 即時応答 (semua level),
 *   統合理解 (N2, N1).
 * Tidak ada tipe yang diperdebatkan antar sumber — semua sumber sepakat,
 * jadi tidak ada tipe yang dihilangkan dari tabel ini.
 * CATATAN: tipe 統合理解（聴解）N2/N1 di ujian asli berupa percakapan
 * panjang multi-pembicara. Di aplikasi ini disimulasikan secara jujur
 * sebagai narasi TTS satu suara yang membandingkan dua pendapat, dengan
 * penjelasan yang menyebut hal itu.
 *
 * FORMAT RESMI (waktu per bagian dan ambang lulus — dicek ulang 2026-12-03,
 * semua sumber di atas sepakat; angka lama di file ini TERNYATA BENAR,
 * jadi tidak ada yang diubah):
 * - N5: Kosakata 20 mnt | Tata Bahasa & Membaca 40 mnt | Mendengarkan 30 mnt
 * - N4: Kosakata 25 mnt | Tata Bahasa & Membaca 55 mnt | Mendengarkan 35 mnt
 * - N3: Kosakata 30 mnt | Tata Bahasa & Membaca 70 mnt | Mendengarkan 40 mnt
 * - N2: Bahasa & Membaca 105 mnt | Mendengarkan 50 mnt
 * - N1: Bahasa & Membaca 110 mnt | Mendengarkan 55 mnt
 * Skor resmi 0–180 dengan skor per bagian (skala):
 * - N5: lulus 80/180; minimum Bahasa & Membaca 38/120, Mendengarkan 19/60
 * - N4: lulus 90/180; minimum Bahasa & Membaca 38/120, Mendengarkan 19/60
 * - N3: lulus 95/180; minimum 19/60 di tiap bagian (Bahasa, Membaca, Mendengarkan)
 * - N2: lulus 90/180; minimum 19/60 di tiap bagian
 * - N1: lulus 100/180; minimum 19/60 di tiap bagian
 * Lulus hanya jika total mencapai nilai lulus DAN semua bagian mencapai
 * minimum bagiannya — aturan yang sama dipakai di aplikasi ini.
 *
 * JUMLAH SOAL: ujian asli N5 berisi ±91 soal. Simulasi di aplikasi ini
 * berisi 30 soal per level, dengan WAKTU PER BAGIAN YANG SAMA dengan ujian
 * asli. Susunannya mengikuti kisi-kisi di atas: SETIAP tipe resmi di level
 * itu terwakili minimal 1 soal. Per level: sebagian soal diambil dari bank
 * soal aplikasi (bacaan pendek = 内容理解（短文）, menyimak kalimat tunggal
 * = ポイント理解, dan 2 soal 文の文法1 khusus ujian di bawah), sisanya
 * adalah soal khusus ujian di examTypedQuestions (122 soal baru, 2026-12-03).
 * Karena jumlah soalnya lebih sedikit, skor di sini adalah PERKIRAAN
 * (skala 0–180) dan BUKAN skor resmi JLPT. Hal ini ditulis jelas di layar.
 */

enum class ExamScoringSection {
    LANGUAGE_KNOWLEDGE, READING, LISTENING
}

data class ExamItem(
    val question: PracticeQuestion,
    val scoringSection: ExamScoringSection,
    /** Label tipe soal resmi JLPT (kisi-kisi), mis. "漢字読み（Bacaan kanji）". */
    val examType: String = ""
)

// ---------------------------------------------------------------------------
// LABEL TIPE SOAL RESMI JLPT (kisi-kisi jlpt.jp, terverifikasi 2026-12-03).
// Label = nama resmi Jepang + arti Indonesia singkat; ditampilkan di layar
// ujian di atas tiap soal dan di daftar tipe pada layar pilih level.
// ---------------------------------------------------------------------------

val TYPE_KANJI_READING = "漢字読み（Bacaan kanji）"
val TYPE_ORTHOGRAPHY = "表記（Penulisan kanji）"
val TYPE_WORD_FORMATION = "語形成（Pembentukan kata）"
val TYPE_CONTEXT = "文脈規定（Kata sesuai konteks）"
val TYPE_PARAPHRASE = "言い換え類義（Parafrase）"
val TYPE_USAGE = "用法（Pemakaian kata）"
val TYPE_GRAMMAR1 = "文の文法1（Pilih bentuk tata bahasa）"
val TYPE_GRAMMAR2 = "文の文法2（Susun kalimat ★）"
val TYPE_TEXT_GRAMMAR = "文章の文法（Tata bahasa dalam teks）"
val TYPE_SHORT = "内容理解（短文）（Bacaan pendek）"
val TYPE_MID = "内容理解（中文）（Bacaan sedang）"
val TYPE_LONG = "内容理解（長文）（Bacaan panjang）"
val TYPE_INTEGRATED_READING = "統合理解（Bacaan terpadu）"
val TYPE_THEMATIC = "主張理解（長文）（Pendapat penulis）"
val TYPE_INFO = "情報検索（Cari informasi）"
val TYPE_TASK = "課題理解（Menyimak tugas）"
val TYPE_KEY_POINT = "ポイント理解（Poin penting）"
val TYPE_OUTLINE = "概要理解（Garis besar）"
val TYPE_VERBAL = "発話表現（Ungkapan lisan）"
val TYPE_QUICK = "即時応答（Respons cepat）"
val TYPE_INTEGRATED_LISTENING = "統合理解（Menyimak terpadu）"

data class ExamBlock(
    val title: String,
    val minutes: Int,
    val items: List<ExamItem>
)

data class ExamFormat(
    val level: JlptLevel,
    val blocks: List<ExamBlock>,
    val passMark: Int,
    /** Label bagian -> skor maksimum (skala resmi). */
    val sectionMax: Map<String, Int>,
    /** Label bagian -> skor minimum untuk lulus bagian itu. */
    val sectionMin: Map<String, Int>
) {
    val totalMinutes: Int get() = blocks.sumOf { it.minutes }
    val totalQuestions: Int get() = blocks.sumOf { it.items.size }
}

data class ExamScore(
    val total: Int,
    val sectionScores: Map<String, Int>,
    val sectionMax: Map<String, Int>,
    val sectionMin: Map<String, Int>,
    val passed: Boolean,
    val failedSections: List<String>
)

val EXAM_SECTION_LABEL_LK_READING = "Bahasa & Membaca"
val EXAM_SECTION_LABEL_LK = "Bahasa (Kosakata & Tata Bahasa)"
val EXAM_SECTION_LABEL_READING = "Membaca"
val EXAM_SECTION_LABEL_LISTENING = "Mendengarkan"

/** Waktu per bagian (menit) sesuai format resmi JLPT. */
fun examBlockMinutes(level: JlptLevel): List<Pair<String, Int>> = when (level) {
    JlptLevel.N5 -> listOf("Kosakata" to 20, "Tata Bahasa & Membaca" to 40, "Mendengarkan" to 30)
    JlptLevel.N4 -> listOf("Kosakata" to 25, "Tata Bahasa & Membaca" to 55, "Mendengarkan" to 35)
    JlptLevel.N3 -> listOf("Kosakata" to 30, "Tata Bahasa & Membaca" to 70, "Mendengarkan" to 40)
    JlptLevel.N2 -> listOf("Bahasa & Membaca" to 105, "Mendengarkan" to 50)
    JlptLevel.N1 -> listOf("Bahasa & Membaca" to 110, "Mendengarkan" to 55)
}

fun examPassMark(level: JlptLevel): Int = when (level) {
    JlptLevel.N5 -> 80
    JlptLevel.N4 -> 90
    JlptLevel.N3 -> 95
    JlptLevel.N2 -> 90
    JlptLevel.N1 -> 100
}

fun examFormat(level: JlptLevel): ExamFormat {
    val bank = questionsForLevel(level)
    val typed = examTypedQuestions[level].orEmpty()
    fun typedItems(type: String, section: ExamScoringSection): List<ExamItem> =
        typed.filter { it.first == type }
            .map { ExamItem(withShuffledOptions(it.second), section, it.first) }

    // Kosakata: semua tipe kosakata resmi di level ini.
    val vocabItems = typedItems(TYPE_KANJI_READING, ExamScoringSection.LANGUAGE_KNOWLEDGE) +
        typedItems(TYPE_ORTHOGRAPHY, ExamScoringSection.LANGUAGE_KNOWLEDGE) +
        typedItems(TYPE_WORD_FORMATION, ExamScoringSection.LANGUAGE_KNOWLEDGE) +
        typedItems(TYPE_CONTEXT, ExamScoringSection.LANGUAGE_KNOWLEDGE) +
        typedItems(TYPE_PARAPHRASE, ExamScoringSection.LANGUAGE_KNOWLEDGE) +
        typedItems(TYPE_USAGE, ExamScoringSection.LANGUAGE_KNOWLEDGE)
    // Tata bahasa: 2 soal 文の文法1 lama + 1 soal baru per level, lalu ★ dan teks.
    val grammarItems = examOnlyGrammarQuestions[level].orEmpty()
        .map { ExamItem(withShuffledOptions(it), ExamScoringSection.LANGUAGE_KNOWLEDGE, TYPE_GRAMMAR1) } +
        typedItems(TYPE_GRAMMAR1, ExamScoringSection.LANGUAGE_KNOWLEDGE) +
        typedItems(TYPE_GRAMMAR2, ExamScoringSection.LANGUAGE_KNOWLEDGE) +
        typedItems(TYPE_TEXT_GRAMMAR, ExamScoringSection.LANGUAGE_KNOWLEDGE)
    // Membaca: bacaan pendek diambil dari bank soal (sudah berupa bacaan
    // pendek asli); bacaan sedang/panjang/terpadu/pendapat/cari-info baru.
    val shortCount = when (level) {
        JlptLevel.N5 -> 3
        JlptLevel.N4 -> 2
        JlptLevel.N3 -> 2
        JlptLevel.N2 -> 1
        JlptLevel.N1 -> 1
    }
    val readingItems = bank.filter { it.category == QuestionCategory.MEMBACA }.take(shortCount)
        .map { ExamItem(it, ExamScoringSection.READING, TYPE_SHORT) } +
        typedItems(TYPE_MID, ExamScoringSection.READING) +
        typedItems(TYPE_LONG, ExamScoringSection.READING) +
        typedItems(TYPE_INTEGRATED_READING, ExamScoringSection.READING) +
        typedItems(TYPE_THEMATIC, ExamScoringSection.READING) +
        typedItems(TYPE_INFO, ExamScoringSection.READING)
    // Mendengarkan: poin penting diambil dari bank menyimak + soal khusus
    // ujian lama (keduanya berupa kalimat tunggal yang artinya dipilih —
    // format ini dipakai sebagai ポイント理解); tipe menyimak lain baru.
    val pointPool = (bank.filter { it.category == QuestionCategory.MENDENGARKAN } +
        examOnlyListeningQuestions[level].orEmpty()).shuffled()
    val pointCount = if (level == JlptLevel.N1) 1 else 2
    val listeningItems = pointPool.take(pointCount)
        .map { ExamItem(it, ExamScoringSection.LISTENING, TYPE_KEY_POINT) } +
        typedItems(TYPE_TASK, ExamScoringSection.LISTENING) +
        typedItems(TYPE_OUTLINE, ExamScoringSection.LISTENING) +
        typedItems(TYPE_VERBAL, ExamScoringSection.LISTENING) +
        typedItems(TYPE_QUICK, ExamScoringSection.LISTENING) +
        typedItems(TYPE_INTEGRATED_LISTENING, ExamScoringSection.LISTENING)

    val minutes = examBlockMinutes(level).toMap()
    val blocks: List<ExamBlock>
    val sectionMax: Map<String, Int>
    val sectionMin: Map<String, Int>
    if (level == JlptLevel.N5 || level == JlptLevel.N4) {
        blocks = listOf(
            ExamBlock("Kosakata", minutes.getValue("Kosakata"), vocabItems),
            ExamBlock(
                "Tata Bahasa & Membaca",
                minutes.getValue("Tata Bahasa & Membaca"),
                grammarItems + readingItems
            ),
            ExamBlock("Mendengarkan", minutes.getValue("Mendengarkan"), listeningItems)
        )
        sectionMax = mapOf(EXAM_SECTION_LABEL_LK_READING to 120, EXAM_SECTION_LABEL_LISTENING to 60)
        sectionMin = mapOf(EXAM_SECTION_LABEL_LK_READING to 38, EXAM_SECTION_LABEL_LISTENING to 19)
    } else if (level == JlptLevel.N3) {
        blocks = listOf(
            ExamBlock("Kosakata", minutes.getValue("Kosakata"), vocabItems),
            ExamBlock(
                "Tata Bahasa & Membaca",
                minutes.getValue("Tata Bahasa & Membaca"),
                grammarItems + readingItems
            ),
            ExamBlock("Mendengarkan", minutes.getValue("Mendengarkan"), listeningItems)
        )
        sectionMax = mapOf(
            EXAM_SECTION_LABEL_LK to 60,
            EXAM_SECTION_LABEL_READING to 60,
            EXAM_SECTION_LABEL_LISTENING to 60
        )
        sectionMin = mapOf(
            EXAM_SECTION_LABEL_LK to 19,
            EXAM_SECTION_LABEL_READING to 19,
            EXAM_SECTION_LABEL_LISTENING to 19
        )
    } else {
        blocks = listOf(
            ExamBlock(
                "Bahasa & Membaca",
                minutes.getValue("Bahasa & Membaca"),
                vocabItems + grammarItems + readingItems
            ),
            ExamBlock("Mendengarkan", minutes.getValue("Mendengarkan"), listeningItems)
        )
        sectionMax = mapOf(
            EXAM_SECTION_LABEL_LK to 60,
            EXAM_SECTION_LABEL_READING to 60,
            EXAM_SECTION_LABEL_LISTENING to 60
        )
        sectionMin = mapOf(
            EXAM_SECTION_LABEL_LK to 19,
            EXAM_SECTION_LABEL_READING to 19,
            EXAM_SECTION_LABEL_LISTENING to 19
        )
    }
    return ExamFormat(level, blocks, examPassMark(level), sectionMax, sectionMin)
}

/** Jumlah soal per tipe resmi dalam satu format ujian (untuk layar pilih level). */
fun examTypeCounts(format: ExamFormat): Map<String, Int> =
    format.blocks.flatMap { it.items }.groupingBy { it.examType }.eachCount()

/**
 * Nilai ujian: [results] berisi pasangan (bagian penilaian, benar?) untuk
 * setiap soal yang dijawab, sesuai urutan soal ujian.
 */
fun scoreExam(format: ExamFormat, results: List<Pair<ExamScoringSection, Boolean>>): ExamScore {
    fun scaled(section: ExamScoringSection, max: Int): Int {
        val items = results.filter { it.first == section }
        if (items.isEmpty()) return 0
        val correct = items.count { it.second }
        return (correct.toDouble() / items.size * max).roundToInt()
    }
    val sectionScores = mutableMapOf<String, Int>()
    if (format.level == JlptLevel.N5 || format.level == JlptLevel.N4) {
        val combined = results.filter {
            it.first == ExamScoringSection.LANGUAGE_KNOWLEDGE || it.first == ExamScoringSection.READING
        }
        val correct = combined.count { it.second }
        sectionScores[EXAM_SECTION_LABEL_LK_READING] =
            if (combined.isEmpty()) 0 else (correct.toDouble() / combined.size * 120).roundToInt()
        sectionScores[EXAM_SECTION_LABEL_LISTENING] =
            scaled(ExamScoringSection.LISTENING, 60)
    } else {
        sectionScores[EXAM_SECTION_LABEL_LK] =
            scaled(ExamScoringSection.LANGUAGE_KNOWLEDGE, 60)
        sectionScores[EXAM_SECTION_LABEL_READING] =
            scaled(ExamScoringSection.READING, 60)
        sectionScores[EXAM_SECTION_LABEL_LISTENING] =
            scaled(ExamScoringSection.LISTENING, 60)
    }
    val total = sectionScores.values.sum()
    val failed = format.sectionMin.filter { (label, min) ->
        (sectionScores[label] ?: 0) < min
    }.keys.toList()
    val passed = total >= format.passMark && failed.isEmpty()
    return ExamScore(total, sectionScores, format.sectionMax, format.sectionMin, passed, failed)
}

// ---------------------------------------------------------------------------
// SOAL KHUSUS UJIAN — 5 soal original per level (2 tata bahasa + 3
// mendengarkan), ditulis sendiri untuk mode Ujian. BUKAN soal asli JLPT.
// correctIndex diacak lagi oleh withShuffledOptions() saat ujian dimulai.
// ---------------------------------------------------------------------------

val examOnlyGrammarQuestions: Map<JlptLevel, List<PracticeQuestion>> = mapOf(
    JlptLevel.N5 to listOf(
        PracticeQuestion(JlptLevel.N5, QuestionCategory.TATA_BAHASA,
            "わたしは まいあさ 六時に（　　）。",
            listOf("おきます", "おきました", "おきませんでした", "おきるつもりです"), 0,
            "Kebiasaan setiap hari memakai bentuk sekarang: 「おきます」."),
        PracticeQuestion(JlptLevel.N5, QuestionCategory.TATA_BAHASA,
            "ここで 写真を（　　）ください。",
            listOf("とって", "とります", "とった", "とる"), 0,
            "Permintaan memakai bentuk -te: 「とってください」.")
    ),
    JlptLevel.N4 to listOf(
        PracticeQuestion(JlptLevel.N4, QuestionCategory.TATA_BAHASA,
            "雨が ふっていた（　　）、出かけました。",
            listOf("のに", "ので", "から", "ために"), 0,
            "「のに」= meskipun: meskipun hujan, tetap pergi."),
        PracticeQuestion(JlptLevel.N4, QuestionCategory.TATA_BAHASA,
            "この 本は（　　）おもしろいです。",
            listOf("とても", "あまり", "ぜんぜん", "けっして"), 0,
            "「とても」= sangat. 「あまり」「ぜんぜん」 dipakai dengan bentuk negatif.")
    ),
    JlptLevel.N3 to listOf(
        PracticeQuestion(JlptLevel.N3, QuestionCategory.TATA_BAHASA,
            "会議が 長引いた（　　）、電車に 乗り遅れた。",
            listOf("せいで", "おかげで", "ために", "ように"), 0,
            "「せいで」= gara-gara (alasan negatif): gara-gara rapat molor, ketinggalan kereta."),
        PracticeQuestion(JlptLevel.N3, QuestionCategory.TATA_BAHASA,
            "日本語が 上手に なる（　　）、毎日 練習している。",
            listOf("ように", "ために", "はずに", "わけに"), 0,
            "「ように」= agar/supaya: berlatih setiap hari agar bahasa Jepang lancar.")
    ),
    JlptLevel.N2 to listOf(
        PracticeQuestion(JlptLevel.N2, QuestionCategory.TATA_BAHASA,
            "彼は 忙しい（　　）、手伝ってくれた。",
            listOf("にもかかわらず", "せいで", "おかげで", "とおりに"), 0,
            "「にもかかわらず」= meskipun: meskipun sibuk, dia tetap membantu."),
        PracticeQuestion(JlptLevel.N2, QuestionCategory.TATA_BAHASA,
            "この 問題は、初心者（　　）難しい。",
            listOf("にとって", "について", "に対して", "によって"), 0,
            "「にとって」= bagi (sudut pandang): bagi pemula, soal ini sulit.")
    ),
    JlptLevel.N1 to listOf(
        PracticeQuestion(JlptLevel.N1, QuestionCategory.TATA_BAHASA,
            "事態は 改善する（　　）、悪化する 一方だ。",
            listOf("どころか", "ばかりか", "にもかかわらず", "おかげで"), 0,
            "「どころか」= bukannya … malah: bukannya membaik, malah makin buruk."),
        PracticeQuestion(JlptLevel.N1, QuestionCategory.TATA_BAHASA,
            "彼の 提案は、実現可能性（　　）乏しい。",
            listOf("の点で", "において", "に関して", "について"), 0,
            "「実現可能性の点で乏しい」= kurang dari segi kemungkinan terwujud.")
    )
)

val examOnlyListeningQuestions: Map<JlptLevel, List<PracticeQuestion>> = mapOf(
    JlptLevel.N5 to listOf(
        PracticeQuestion(JlptLevel.N5, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.",
            listOf("Di mana stasiun?", "Di mana toilet?", "Jam berapa sekarang?", "Apa ini?"), 0,
            "Kalimat yang dibacakan: 「すみません、駅はどこですか。」= Permisi, di mana stasiun?",
            audioText = "すみません、駅はどこですか。"),
        PracticeQuestion(JlptLevel.N5, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.",
            listOf("Hari ini panas, ya.", "Hari ini dingin, ya.", "Hari ini hujan, ya.", "Hari ini berangin, ya."), 0,
            "Kalimat yang dibacakan: 「今日は暑いですね。」= Hari ini panas, ya.",
            audioText = "今日は暑いですね。"),
        PracticeQuestion(JlptLevel.N5, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.",
            listOf("Apakah kamu sudah makan siang?", "Apakah kamu sudah makan malam?", "Apakah kamu belum makan siang?", "Apakah kamu mau makan siang besok?"), 0,
            "Kalimat yang dibacakan: 「もう昼ごはんを食べましたか。」= Apakah kamu sudah makan siang?",
            audioText = "もう昼ごはんを食べましたか。")
    ),
    JlptLevel.N4 to listOf(
        PracticeQuestion(JlptLevel.N4, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.",
            listOf("Katanya besok hujan.", "Katanya besok cerah.", "Katanya hari ini hujan.", "Katanya kemarin hujan."), 0,
            "Kalimat yang dibacakan: 「明日、雨が降るそうです。」= Katanya besok hujan.",
            audioText = "明日、雨が降るそうです。"),
        PracticeQuestion(JlptLevel.N4, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.",
            listOf("Apakah kereta ini pergi ke Shinjuku?", "Apakah kereta ini pergi ke Tokyo?", "Apakah kereta ini berhenti di Shinjuku?", "Apakah kereta ini berangkat dari Shinjuku?"), 0,
            "Kalimat yang dibacakan: 「この電車は新宿に行きますか。」= Apakah kereta ini pergi ke Shinjuku?",
            audioText = "この電車は新宿に行きますか。"),
        PracticeQuestion(JlptLevel.N4, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.",
            listOf("Saya lupa membawa PR.", "Saya sudah mengerjakan PR.", "Saya tidak punya PR.", "Saya mau mengerjakan PR besok."), 0,
            "Kalimat yang dibacakan: 「宿題を忘れてしまいました。」= Saya lupa membawa PR.",
            audioText = "宿題を忘れてしまいました。")
    ),
    JlptLevel.N3 to listOf(
        PracticeQuestion(JlptLevel.N3, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.",
            listOf("Tolong fotokopi materi rapat.", "Tolong tulis materi rapat.", "Tolong buang materi rapat.", "Tolong baca materi rapat."), 0,
            "Kalimat yang dibacakan: 「会議の資料をコピーしておいてください。」= Tolong fotokopi materi rapat.",
            audioText = "会議の資料をコピーしておいてください。"),
        PracticeQuestion(JlptLevel.N3, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.",
            listOf("Karena badan kurang sehat, hari ini saya pulang cepat.", "Karena badan sehat, saya pulang cepat.", "Karena ada rapat, saya pulang cepat.", "Karena lelah, saya tidak masuk kerja."), 0,
            "Kalimat yang dibacakan: 「体調が悪いので、今日は早く帰ります。」= Karena badan kurang sehat, hari ini saya pulang cepat.",
            audioText = "体調が悪いので、今日は早く帰ります。"),
        PracticeQuestion(JlptLevel.N3, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.",
            listOf("Toko ini tutup hari Minggu.", "Toko ini buka hari Minggu.", "Toko ini tutup setiap hari.", "Toko ini buka 24 jam."), 0,
            "Kalimat yang dibacakan: 「この店は日曜日は休みです。」= Toko ini tutup hari Minggu.",
            audioText = "この店は日曜日は休みです。")
    ),
    JlptLevel.N2 to listOf(
        PracticeQuestion(JlptLevel.N2, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.",
            listOf("Tentang hal yang Anda tunjukkan, kami akan menghubungi lagi.", "Kami menolak hal yang Anda tunjukkan.", "Hal itu sudah kami setujui.", "Kami tidak mengerti maksud Anda."), 0,
            "Kalimat yang dibacakan: 「ご指摘の点については、改めてご連絡いたします。」= Tentang hal yang Anda tunjukkan, kami akan menghubungi lagi.",
            audioText = "ご指摘の点については、改めてご連絡いたします。"),
        PracticeQuestion(JlptLevel.N2, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.",
            listOf("Akan sangat membantu jika Anda mematuhi tenggat.", "Tenggatnya dibatalkan.", "Anda tidak perlu mematuhi tenggat.", "Tenggatnya sudah lewat."), 0,
            "Kalimat yang dibacakan: 「締め切りを守っていただけると助かります。」= Akan sangat membantu jika Anda mematuhi tenggat.",
            audioText = "締め切りを守っていただけると助かります。"),
        PracticeQuestion(JlptLevel.N2, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.",
            listOf("Rencana ini ditunda karena anggaran.", "Rencana ini dibatalkan selamanya.", "Rencana ini dipercepat karena anggaran.", "Anggaran rencana ini bertambah."), 0,
            "Kalimat yang dibacakan: 「この企画は予算の都合で見送ることになりました。」= Rencana ini ditunda karena anggaran.",
            audioText = "この企画は予算の都合で見送ることになりました。")
    ),
    JlptLevel.N1 to listOf(
        PracticeQuestion(JlptLevel.N1, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.",
            listOf("Maaf mengganggu di tengah kesibukan, mohon pertimbangannya.", "Saya tidak sibuk, silakan bertanya.", "Mohon jangan ganggu saya.", "Saya sudah mempertimbangkan hal itu."), 0,
            "Kalimat yang dibacakan: 「ご多忙のところ、恐れ入りますが、ご検討のほどよろしくお願いいたします。」= Maaf mengganggu di tengah kesibukan, mohon pertimbangannya.",
            audioText = "ご多忙のところ、恐れ入りますが、ご検討のほどよろしくお願いいたします。"),
        PracticeQuestion(JlptLevel.N1, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.",
            listOf("Dalam hal ini, diperlukan penanganan yang hati-hati.", "Hal ini tidak perlu ditangani.", "Hal ini sudah selesai ditangani.", "Siapa pun boleh menangani hal ini."), 0,
            "Kalimat yang dibacakan: 「この件に関しては、慎重な対応が求められます。」= Dalam hal ini, diperlukan penanganan yang hati-hati.",
            audioText = "この件に関しては、慎重な対応が求められます。"),
        PracticeQuestion(JlptLevel.N1, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.",
            listOf("Karena keadaan yang tidak dapat dihindari, kami terpaksa menunda acara.", "Acara ditunda karena kami mau.", "Acara tetap berjalan sesuai rencana.", "Acara dibatalkan karena tidak ada peserta."), 0,
            "Kalimat yang dibacakan: 「やむを得ない事情により、開催を延期せざるを得ません。」= Karena keadaan yang tidak dapat dihindari, kami terpaksa menunda acara.",
            audioText = "やむを得ない事情により、開催を延期せざるを得ません。")
    )
)

// ---------------------------------------------------------------------------
// SOAL KHUSUS UJIAN PER TIPE RESMI — 122 soal original per kisi-kisi JLPT
// (2026-12-03). Ditulis sendiri untuk aplikasi ini; BUKAN soal asli JLPT
// dan BUKAN soal contoh resmi. Tiap entri = (label tipe, soal).
// Susunan per level (total 30 soal, tiap tipe resmi minimal 1 soal):
// N5: 23 soal baru + 3 bacaan pendek + 2 poin menyimak + 2文の文法1 lama.
// N4: 24 baru + 2 + 2 + 2. N3: 24 baru + 2 + 2 + 2.
// N2: 25 baru + 1 + 2 + 2. N1: 26 baru + 1 + 1 + 2.
// ---------------------------------------------------------------------------

val examTypedQuestions: Map<JlptLevel, List<Pair<String, PracticeQuestion>>> = mapOf(
    JlptLevel.N5 to listOf(
        // 漢字読み (Bacaan kanji) — 2
        TYPE_KANJI_READING to PracticeQuestion(JlptLevel.N5, QuestionCategory.KANJI,
            "Bacaan: 「駅の前で友だちを待ちました。」Pilih bacaan yang benar untuk kata 「待ちました」。",
            listOf("まちました", "もちました", "たちました", "かちました"), 0,
            "「待つ」 dibaca まつ; bentuk lampau 「待ちました」 dibaca まちました。"),
        TYPE_KANJI_READING to PracticeQuestion(JlptLevel.N5, QuestionCategory.KANJI,
            "Bacaan: 「先生は新しい本を買いました。」Pilih bacaan yang benar untuk kata 「新しい」。",
            listOf("あたらしい", "あらたしい", "しんしい", "あたらし"), 0,
            "「新しい」 dibaca あたらしい。"),
        // 表記 (Penulisan kanji) — 2
        TYPE_ORTHOGRAPHY to PracticeQuestion(JlptLevel.N5, QuestionCategory.KANJI,
            "Kata 「あたらしい」 ditulis dengan hiragana. Pilih penulisan kanji yang benar.",
            listOf("新しい", "古い", "新し", "あたらしい"), 0,
            "あたらしい = 新しい. 「古い」 artinya lama/tua, jadi salah."),
        TYPE_ORTHOGRAPHY to PracticeQuestion(JlptLevel.N5, QuestionCategory.KANJI,
            "Kata 「がっこう」 ditulis dengan hiragana. Pilih penulisan kanji yang benar.",
            listOf("学校", "学生", "学交", "校学"), 0,
            "がっこう = 学校. 「学生」 artinya pelajar, bukan sekolah."),
        // 文脈規定 (Kata sesuai konteks) — 3
        TYPE_CONTEXT to PracticeQuestion(JlptLevel.N5, QuestionCategory.KOSAKATA,
            "Kalimat: 「あしたは（　　）です。かさを持っていきます。」Pilih kata yang paling cocok.",
            listOf("雨", "晴れ", "くもり", "すずしい"), 0,
            "Karena membawa payung （かさ）, besok hujan （雨）。"),
        TYPE_CONTEXT to PracticeQuestion(JlptLevel.N5, QuestionCategory.KOSAKATA,
            "Kalimat: 「わたしは毎朝（　　）を飲みます。」Pilih kata yang paling cocok.",
            listOf("コーヒー", "本", "くつ", "かばん"), 0,
            "Yang diminum adalah コーヒー; buku, sepatu, dan tas tidak diminum."),
        TYPE_CONTEXT to PracticeQuestion(JlptLevel.N5, QuestionCategory.KOSAKATA,
            "Kalimat: 「電車が（　　）です。急いでください。」Pilih kata yang paling cocok.",
            listOf("来ました", "来ません", "行きます", "食べます"), 0,
            "Kereta sudah datang （来ました）, jadi harus buru-buru."),
        // 言い換え類義 (Parafrase) — 2
        TYPE_PARAPHRASE to PracticeQuestion(JlptLevel.N5, QuestionCategory.KOSAKATA,
            "Kalimat: 「この仕事は大変です。」Kata yang paling dekat artinya dengan 「大変」 adalah…",
            listOf("むずかしい", "やさしい", "たのしい", "はやい"), 0,
            "大変 (dalam konteks pekerjaan) berarti berat/sulit, mirip むずかしい。"),
        TYPE_PARAPHRASE to PracticeQuestion(JlptLevel.N5, QuestionCategory.KOSAKATA,
            "Kalimat: 「山田さんはやさしい人です。」Kata yang paling dekat artinya dengan 「やさしい」 adalah…",
            listOf("しんせつ", "きびしい", "こわい", "つめたい"), 0,
            "やさしい (baik hati) ≈ しんせつ (ramah, baik hati)."),
        // 文の文法1 (Pilih bentuk tata bahasa) — 1 (baru; + 2 soal lama)
        TYPE_GRAMMAR1 to PracticeQuestion(JlptLevel.N5, QuestionCategory.TATA_BAHASA,
            "わたしは毎日（　　）べんきょうします。",
            listOf("日本語を", "日本語が", "日本語に", "日本語で"), 0,
            "Objek yang dipelajari memakai partikel を: 日本語をべんきょうします。"),
        // 文の文法2 (Susun kalimat ★) — 2
        TYPE_GRAMMAR2 to PracticeQuestion(JlptLevel.N5, QuestionCategory.TATA_BAHASA,
            "Susun 4 potongan berikut menjadi kalimat yang benar, lalu pilih potongan yang ada di posisi ★ (kedua). 「きのう、友だちと ___ ___ ★ ___ ました。」1 えいがを　2 見に　3 行き　4 映画館へ",
            listOf("1 えいがを", "2 見に", "3 行き", "4 映画館へ"), 0,
            "Susunan benar: 映画館へ えいがを 見に 行きました。Posisi ★ (kedua) adalah えいがを。"),
        TYPE_GRAMMAR2 to PracticeQuestion(JlptLevel.N5, QuestionCategory.TATA_BAHASA,
            "Susun 4 potongan berikut menjadi kalimat yang benar, lalu pilih potongan yang ada di posisi ★ (kedua). 「わたしは毎朝 ___ ___ ★ ___ ます。」1 パンを　2 食べて　3 学校へ　4 行き",
            listOf("1 パンを", "2 食べて", "3 学校へ", "4 行き"), 1,
            "Susunan benar: パンを 食べて 学校へ 行きます。Posisi ★ (kedua) adalah 食べて。"),
        // 文章の文法 (Tata bahasa dalam teks) — 2
        TYPE_TEXT_GRAMMAR to PracticeQuestion(JlptLevel.N5, QuestionCategory.TATA_BAHASA,
            "あしたは日曜日です。わたしは友だちと動物園に行きます。（　　）、午前九時に駅で会います。",
            listOf("そして", "しかし", "だから", "もちろん"), 0,
            "Kalimat berikutnya menambah rencana, jadi そして (dan kemudian)."),
        TYPE_TEXT_GRAMMAR to PracticeQuestion(JlptLevel.N5, QuestionCategory.TATA_BAHASA,
            "わたしの家は駅の近くです。駅から歩いて五分です。（　　）、学校まで三十分かかります。",
            listOf("しかし", "そして", "だから", "それから"), 0,
            "Ada perbandingan berlawanan: dekat stasiun, tetapi jauh dari sekolah — しかし。"),
        // 内容理解（中文） (Bacaan sedang) — 2
        TYPE_MID to PracticeQuestion(JlptLevel.N5, QuestionCategory.MEMBACA,
            "Bacaan: 「鈴木さんは先生です。毎朝七時に起きて、朝ごはんを食べます。それから学校に行きます。学校では日本語を教えます。午後五時に家に帰ります。夜は本を読んだり、テレビを見たりします。」鈴木さんは朝ごはんの後、何をしますか。",
            listOf("学校に行く", "もう一度寝る", "買い物に行く", "仕事をする"), 0,
            "「それから学校に行きます」= lalu pergi ke sekolah."),
        TYPE_MID to PracticeQuestion(JlptLevel.N5, QuestionCategory.MEMBACA,
            "Bacaan: 「来週、学校でスポーツ大会があります。わたしはサッカーに出ます。毎日練習しています。友だちも出ます。大会は土曜日です。わたしはとても楽しみにしています。」大会はいつありますか。",
            listOf("土曜日", "日曜日", "来週の月曜日", "明日"), 0,
            "「大会は土曜日です」= pertandingan hari Sabtu."),
        // 情報検索 (Cari informasi) — 2
        TYPE_INFO to PracticeQuestion(JlptLevel.N5, QuestionCategory.MEMBACA,
            "Bacaan: 「開館時間：午前9時〜午後5時。休館日：月曜日。来週の月曜日は祝日ですが、図書館は休みです。」図書館はいつ休みですか。",
            listOf("月曜日", "火曜日", "日曜日", "土曜日"), 0,
            "Hari libur perpustakaan adalah Senin; Senin depan tetap libur meski hari libur nasional."),
        TYPE_INFO to PracticeQuestion(JlptLevel.N5, QuestionCategory.MEMBACA,
            "Bacaan: 「東京行き：9時00分、9時30分、10時00分。今は9時10分です。」東京行きの電車は次に何時に出ますか。",
            listOf("9時30分", "9時00分", "10時00分", "9時10分"), 0,
            "Sekarang 09.10, kereta 09.00 sudah lewat; berikutnya 09.30."),
        // 課題理解 (Menyimak tugas) — 2
        TYPE_TASK to PracticeQuestion(JlptLevel.N5, QuestionCategory.MENDENGARKAN,
            "Dengarkan pesannya, lalu pilih apa yang harus dilakukan pendengar.",
            listOf("資料を十部コピーして、会議室に持っていく", "資料を二部コピーして、会議室に持っていく", "午後二時に会議に行く", "明日の会議を中止する"), 0,
            "Pesan yang dibacakan: 「明日の会議は午後二時からです。資料は十部コピーして、会議室に持ってきてください。」= Rapat besok pukul 14.00; fotokopi materi 10 rangkap dan bawa ke ruang rapat.",
            audioText = "明日の会議は午後二時からです。資料は十部コピーして、会議室に持ってきてください。"),
        TYPE_TASK to PracticeQuestion(JlptLevel.N5, QuestionCategory.MENDENGARKAN,
            "Dengarkan pesannya, lalu pilih apa yang harus dilakukan pendengar.",
            listOf("かさを持って、午前九時に駅の前で会う", "かさを持って、午前十時に駅の前で会う", "かさを持っていかない", "学校で午前九時に会う"), 0,
            "Pesan yang dibacakan: 「明日は雨です。かさを忘れないでください。駅の前で午前九時に会いましょう。」= Besok hujan; jangan lupa payung; bertemu di depan stasiun pukul 09.00.",
            audioText = "明日は雨です。かさを忘れないでください。駅の前で午前九時に会いましょう。"),
        // 発話表現 (Ungkapan lisan) — 1
        TYPE_VERBAL to PracticeQuestion(JlptLevel.N5, QuestionCategory.MENDENGARKAN,
            "Situasi: Kamu berkunjung ke rumah teman. Saat masuk ke rumahnya, ucapan yang tepat adalah?",
            listOf("おじゃまします", "いってきます", "ただいま", "おかえりなさい"), 0,
            "Saat masuk ke rumah orang lain: 「おじゃまします」 (permisi, saya masuk).",
            audioText = "友だちの家に行きます。部屋に入るとき、何と言いますか。"),
        // 即時応答 (Respons cepat) — 2
        TYPE_QUICK to PracticeQuestion(JlptLevel.N5, QuestionCategory.MENDENGARKAN,
            "Dengarkan, lalu pilih tanggapan yang paling wajar.",
            listOf("おはようございます", "さようなら", "おやすみなさい", "いってらっしゃい"), 0,
            "Kalimat yang dibacakan: 「おはようございます。」Sapaan pagi dijawab dengan sapaan pagi yang sama.",
            audioText = "おはようございます。"),
        TYPE_QUICK to PracticeQuestion(JlptLevel.N5, QuestionCategory.MENDENGARKAN,
            "Dengarkan, lalu pilih tanggapan yang paling wajar.",
            listOf("あちらです", "ありがとう", "すみません", "はい、そうです"), 0,
            "Kalimat yang dibacakan: 「すみません、トイレはどこですか。」Pertanyaan “di mana” dijawab dengan menunjukkan arah: 「あちらです」.",
            audioText = "すみません、トイレはどこですか。")
    ),
    JlptLevel.N4 to listOf(
        // 漢字読み (Bacaan kanji) — 2
        TYPE_KANJI_READING to PracticeQuestion(JlptLevel.N4, QuestionCategory.KANJI,
            "Bacaan: 「この電車は新宿に行きます。」Pilih bacaan yang benar untuk kata 「行きます」。",
            listOf("いきます", "ゆきます", "おこないます", "かえります"), 0,
            "「行く」 dibaca いく; bentuk sopan 行きます dibaca いきます。"),
        TYPE_KANJI_READING to PracticeQuestion(JlptLevel.N4, QuestionCategory.KANJI,
            "Bacaan: 「来週、家族で海に行きます。」Pilih bacaan yang benar untuk kata 「来週」。",
            listOf("らいしゅう", "きしゅう", "らいすう", "こんしゅう"), 0,
            "「来週」 dibaca らいしゅう (minggu depan)."),
        // 表記 (Penulisan kanji) — 2
        TYPE_ORTHOGRAPHY to PracticeQuestion(JlptLevel.N4, QuestionCategory.KANJI,
            "Kata 「でんしゃ」 dalam kalimat 「あした、でんしゃで京都に行きます。」Pilih penulisan kanji yang benar.",
            listOf("電車", "電東", "でんしゃ", "デンシャ"), 0,
            "でんしゃ = 電車. Ditanya penulisan kanji, jadi hiragana/katakana salah."),
        TYPE_ORTHOGRAPHY to PracticeQuestion(JlptLevel.N4, QuestionCategory.KANJI,
            "Kata 「あめ」 dalam kalimat 「あしたはあめです。」Pilih penulisan kanji yang benar.",
            listOf("雨", "飴", "あめ", "アメ"), 0,
            "あめ dalam arti hujan = 雨. 「飴」 juga dibaca あめ tetapi artinya permen."),
        // 文脈規定 (Kata sesuai konteks) — 3
        TYPE_CONTEXT to PracticeQuestion(JlptLevel.N4, QuestionCategory.KOSAKATA,
            "Kalimat: 「この店のケーキは（　　）おいしいです。」Pilih kata yang paling cocok.",
            listOf("とても", "あまり", "ぜんぜん", "けっして"), 0,
            "「とても」= sangat. 「あまり」「ぜんぜん」「けっして」 dipakai dengan bentuk negatif."),
        TYPE_CONTEXT to PracticeQuestion(JlptLevel.N4, QuestionCategory.KOSAKATA,
            "Kalimat: 「雨が（　　）、出かけませんでした。」Pilih kata yang paling cocok.",
            listOf("ふったから", "ふったのに", "ふるから", "ふらないから"), 0,
            "Alasan tidak pergi: hujan sudah turun, jadi 「ふったから」 (karena hujan)."),
        TYPE_CONTEXT to PracticeQuestion(JlptLevel.N4, QuestionCategory.KOSAKATA,
            "Kalimat: 「山田さんは（　　）走ることができます。」Pilih kata yang paling cocok.",
            listOf("速く", "速い", "速さ", "速かった"), 0,
            "Kata kerja 走る didahului kata keterangan 速く (dengan cepat)."),
        // 言い換え類義 (Parafrase) — 2
        TYPE_PARAPHRASE to PracticeQuestion(JlptLevel.N4, QuestionCategory.KOSAKATA,
            "Kalimat: 「あの店は有名です。」Kata yang paling dekat artinya dengan 「有名」 adalah…",
            listOf("よく知られている", "あまり知られていない", "新しい", "安い"), 0,
            "有名 = banyak orang tahu = よく知られている。"),
        TYPE_PARAPHRASE to PracticeQuestion(JlptLevel.N4, QuestionCategory.KOSAKATA,
            "Kalimat: 「この映画はおもしろいです。」Kata yang paling dekat artinya dengan 「おもしろい」 adalah…",
            listOf("たのしい", "つまらない", "こわい", "かなしい"), 0,
            "おもしろい (menarik) ≈ たのしい (menyenangkan)."),
        // 用法 (Pemakaian kata) — 2
        TYPE_USAGE to PracticeQuestion(JlptLevel.N4, QuestionCategory.KOSAKATA,
            "Kata 「ぜひ」. Pilih kalimat yang memakai kata itu dengan benar.",
            listOf("ぜひ、日本に来てください。", "ぜひ、雨が降りました。", "ぜひ、昨日は休みでした。", "ぜひ、かばんを忘れました。"), 0,
            "ぜひ = tentu saja/pasti (ajakan atau permintaan yang kuat), bukan untuk menyatakan fakta lampau."),
        TYPE_USAGE to PracticeQuestion(JlptLevel.N4, QuestionCategory.KOSAKATA,
            "Kata 「せっかく」. Pilih kalimat yang memakai kata itu dengan benar.",
            listOf("せっかく日本に来たので、おすしを食べました。", "せっかく、昨日は雨でした。", "せっかく、かばんは赤いです。", "せっかく、明日は休みです。"), 0,
            "せっかく = karena sudah jauh-jauh/kesempatan langka; dipakai dengan alasan yang sudah terjadi."),
        // 文の文法1 (Pilih bentuk tata bahasa) — 1 (baru; + 2 soal lama)
        TYPE_GRAMMAR1 to PracticeQuestion(JlptLevel.N4, QuestionCategory.TATA_BAHASA,
            "この薬は食後に（　　）ください。",
            listOf("飲んで", "飲みます", "飲んだ", "飲む"), 0,
            "Permintaan memakai bentuk -te: 飲んでください。"),
        // 文の文法2 (Susun kalimat ★) — 2
        TYPE_GRAMMAR2 to PracticeQuestion(JlptLevel.N4, QuestionCategory.TATA_BAHASA,
            "Susun 4 potongan berikut menjadi kalimat yang benar, lalu pilih potongan yang ada di posisi ★ (kedua). 「わたしは来週 ___ ___ ★ ___ です。」1 京都へ　2 旅行に　3 行く　4 予定",
            listOf("1 京都へ", "2 旅行に", "3 行く", "4 予定"), 1,
            "Susunan benar: 京都へ 旅行に 行く 予定です。Posisi ★ (kedua) adalah 旅行に。"),
        TYPE_GRAMMAR2 to PracticeQuestion(JlptLevel.N4, QuestionCategory.TATA_BAHASA,
            "Susun 4 potongan berikut menjadi kalimat yang benar, lalu pilih potongan yang ada di posisi ★ (kedua). 「田中さんは ___ ___ ★ ___ です。」1 日本語が　2 とても　3 上手な　4 人",
            listOf("1 日本語が", "2 とても", "3 上手な", "4 人"), 1,
            "Susunan benar: 日本語が とても 上手な 人です。Posisi ★ (kedua) adalah とても。"),
        // 文章の文法 (Tata bahasa dalam teks) — 2
        TYPE_TEXT_GRAMMAR to PracticeQuestion(JlptLevel.N4, QuestionCategory.TATA_BAHASA,
            "日本の学校では、昼ごはんの時間に給食があります。子どもたちは自分で配膳をします。（　　）、片づけも自分でします。",
            listOf("それから", "しかし", "だから", "でも"), 0,
            "Urutan kegiatan: menyiapkan, lalu membereskan — それから。"),
        TYPE_TEXT_GRAMMAR to PracticeQuestion(JlptLevel.N4, QuestionCategory.TATA_BAHASA,
            "山田さんは毎日ジョギングをしています。雨の日も走ります。（　　）、体が丈夫になりました。",
            listOf("その結果", "しかし", "たとえば", "それでも"), 0,
            "Hasil dari kebiasaan itu: badan menjadi kuat — その結果。"),
        // 内容理解（中文） (Bacaan sedang) — 2
        TYPE_MID to PracticeQuestion(JlptLevel.N4, QuestionCategory.MEMBACA,
            "Bacaan: 「先月、家族で京都へ旅行に行きました。新幹線で二時間かかりました。京都では、古いお寺を見ました。夜は、ホテルの近くでおいしいごはんを食べました。とても楽しい旅行でした。」彼らは京都で夜、何をしましたか。",
            listOf("ホテルの近くでおいしいごはんを食べた", "新幹線に乗った", "お寺で写真を撮った", "家に帰った"), 0,
            "「夜は、ホテルの近くでおいしいごはんを食べました」= malam hari makan di dekat hotel."),
        TYPE_MID to PracticeQuestion(JlptLevel.N4, QuestionCategory.MEMBACA,
            "Bacaan: 「私の家には、犬が一匹います。名前はポチです。ポチは毎朝、公園で散歩をします。私もいっしょに行きます。ポチはとても元気で、走るのが速いです。」ポチは毎朝何をしますか。",
            listOf("公園で散歩をする", "家で寝る", "学校に行く", "ごはんを作る"), 0,
            "「ポチは毎朝、公園で散歩をします」= setiap pagi jalan-jalan di taman."),
        // 情報検索 (Cari informasi) — 1
        TYPE_INFO to PracticeQuestion(JlptLevel.N4, QuestionCategory.MEMBACA,
            "Bacaan: 「営業時間：午前10時〜午後9時。休み：月曜日。来月から、午前9時から開きます。」来月から、スポーツクラブは何時に開きますか。",
            listOf("午前9時", "午前10時", "午後9時", "午前8時"), 0,
            "「来月から、午前9時から開きます」= mulai bulan depan buka pukul 09.00."),
        // 課題理解 (Menyimak tugas) — 2
        TYPE_TASK to PracticeQuestion(JlptLevel.N4, QuestionCategory.MENDENGARKAN,
            "Dengarkan pesannya, lalu pilih apa yang harus dilakukan pendengar.",
            listOf("今日の午後、田中さんに電話して、明日の会議が午前十時からだと伝える", "明日の朝、田中さんに電話する", "明日の会議を中止する", "田中さんに電話して、会議が午後二時からだと伝える"), 0,
            "Pesan yang dibacakan: 「今日の午後、田中さんに電話してください。明日の会議の時間を伝えてください。会議は午前十時からです。」= Telepon Tanaka sore ini; sampaikan rapat besok pukul 10.00.",
            audioText = "今日の午後、田中さんに電話してください。明日の会議の時間を伝えてください。会議は午前十時からです。"),
        TYPE_TASK to PracticeQuestion(JlptLevel.N4, QuestionCategory.MENDENGARKAN,
            "Dengarkan pesannya. 遠足に行く場合、何をしなければなりませんか。",
            listOf("午前八時に学校に集まって、おべんとうを持っていく", "午前八時に駅に集まる", "おべんとうを持っていかない", "午前九時に集まる"), 0,
            "Pesan yang dibacakan: 「明日の遠足は雨の場合は中止です。行く場合は、午前八時に学校に集まってください。おべんとうを持ってきてください。」= Jika jadi berangkat: berkumpul di sekolah pukul 08.00 dan membawa bekal.",
            audioText = "明日の遠足は雨の場合は中止です。行く場合は、午前八時に学校に集まってください。おべんとうを持ってきてください。"),
        // 発話表現 (Ungkapan lisan) — 1
        TYPE_VERBAL to PracticeQuestion(JlptLevel.N4, QuestionCategory.MENDENGARKAN,
            "Situasi: Kamu menabrak orang di jalan. Ucapan yang tepat adalah?",
            listOf("すみません", "ありがとう", "おめでとう", "さようなら"), 0,
            "Saat menabrak orang: minta maaf dengan 「すみません」.",
            audioText = "道で人にぶつかりました。何と言いますか。"),
        // 即時応答 (Respons cepat) — 2
        TYPE_QUICK to PracticeQuestion(JlptLevel.N4, QuestionCategory.MENDENGARKAN,
            "Dengarkan, lalu pilih tanggapan yang paling wajar.",
            listOf("いいですね、行きましょう", "いいえ、食べませんでした", "はい、食べました", "すみません、わかりません"), 0,
            "Kalimat yang dibacakan: 「いっしょに昼ごはんを食べませんか。」Ajakan makan siang dijawab dengan menerima: 「いいですね、行きましょう」.",
            audioText = "いっしょに昼ごはんを食べませんか。"),
        TYPE_QUICK to PracticeQuestion(JlptLevel.N4, QuestionCategory.MENDENGARKAN,
            "Dengarkan, lalu pilih tanggapan yang paling wajar.",
            listOf("どうぞ", "いいえ、まだです", "すみません、わかりません", "はい、そうです"), 0,
            "Kalimat yang dibacakan: 「この本、借りてもいいですか。」Permintaan meminjam dijawab dengan mengizinkan: 「どうぞ」.",
            audioText = "この本、借りてもいいですか。")
    ),
    JlptLevel.N3 to listOf(
        // 漢字読み (Bacaan kanji) — 2
        TYPE_KANJI_READING to PracticeQuestion(JlptLevel.N3, QuestionCategory.KANJI,
            "Bacaan: 「この書類をコピーしてください。」Pilih bacaan yang benar untuk kata 「書類」。",
            listOf("しょるい", "しょりい", "かきるい", "しょる"), 0,
            "「書類」 dibaca しょるい (dokumen)."),
        TYPE_KANJI_READING to PracticeQuestion(JlptLevel.N3, QuestionCategory.KANJI,
            "Bacaan: 「会議の資料を準備しました。」Pilih bacaan yang benar untuk kata 「準備」。",
            listOf("じゅんび", "じゅび", "じゅんひ", "じゅうび"), 0,
            "「準備」 dibaca じゅんび (persiapan)."),
        // 表記 (Penulisan kanji) — 1
        TYPE_ORTHOGRAPHY to PracticeQuestion(JlptLevel.N3, QuestionCategory.KANJI,
            "Kata 「しゅっぱつ」 dalam kalimat 「あした、九時にしゅっぱつします。」Pilih penulisan kanji yang benar.",
            listOf("出発", "出廃", "しゅっぱつ", "シュッパツ"), 0,
            "しゅっぱつ = 出発 (berangkat). Ditanya penulisan kanji, jadi hiragana/katakana salah."),
        // 文脈規定 (Kata sesuai konteks) — 2
        TYPE_CONTEXT to PracticeQuestion(JlptLevel.N3, QuestionCategory.KOSAKATA,
            "Kalimat: 「この薬は（　　）飲んでください。」Pilih kata yang paling cocok.",
            listOf("一日三回", "一日三つ", "一日三人", "一日三日"), 0,
            "Frekuensi minum obat dinyatakan dengan 回: 一日三回 (3 kali sehari)."),
        TYPE_CONTEXT to PracticeQuestion(JlptLevel.N3, QuestionCategory.KOSAKATA,
            "Kalimat: 「あの人は（　　）お金持ちです。」Pilih kata yang paling cocok.",
            listOf("とても", "あまり", "ぜんぜん", "けっして"), 0,
            "「とても」= sangat. 「あまり」「ぜんぜん」「けっして」 dipakai dengan bentuk negatif."),
        // 言い換え類義 (Parafrase) — 2
        TYPE_PARAPHRASE to PracticeQuestion(JlptLevel.N3, QuestionCategory.KOSAKATA,
            "Kalimat: 「この問題はややこしいです。」Kata yang paling dekat artinya dengan 「ややこしい」 adalah…",
            listOf("むずかしい", "やさしい", "たのしい", "はやい"), 0,
            "ややこしい (rumit) ≈ むずかしい (sulit)."),
        TYPE_PARAPHRASE to PracticeQuestion(JlptLevel.N3, QuestionCategory.KOSAKATA,
            "Kalimat: 「山田さんは頭がいいです。」Kata yang paling dekat artinya dengan 「頭がいい」 adalah…",
            listOf("かしこい", "やさしい", "げんき", "おとなしい"), 0,
            "頭がいい (pintar) ≈ かしこい (pandai)."),
        // 用法 (Pemakaian kata) — 2
        TYPE_USAGE to PracticeQuestion(JlptLevel.N3, QuestionCategory.KOSAKATA,
            "Kata 「かえって」. Pilih kalimat yang memakai kata itu dengan benar.",
            listOf("かえって、具合が悪くなりました。", "かえって、今日は晴れです。", "かえって、かばんは赤いです。", "かえって、明日は休みです。"), 0,
            "かえって = malah/sebaliknya; dipakai saat hasilnya berlawanan dengan harapan."),
        TYPE_USAGE to PracticeQuestion(JlptLevel.N3, QuestionCategory.KOSAKATA,
            "Kata 「いったん」. Pilih kalimat yang memakai kata itu dengan benar.",
            listOf("いったん始めたら、最後までやりなさい。", "いったん、昨日は雨でした。", "いったん、このかばんは高いです。", "いったん、彼は学生です。"), 0,
            "いったん = sekali (sudah) … maka …; dipakai untuk syarat yang sudah terjadi."),
        // 文の文法1 (Pilih bentuk tata bahasa) — 1 (baru; + 2 soal lama)
        TYPE_GRAMMAR1 to PracticeQuestion(JlptLevel.N3, QuestionCategory.TATA_BAHASA,
            "この仕事は、やり方（　　）わかりません。",
            listOf("が", "を", "は", "に"), 0,
            "Kata kerja わかる memakai partikel が: やり方がわかりません。"),
        // 文の文法2 (Susun kalimat ★) — 2
        TYPE_GRAMMAR2 to PracticeQuestion(JlptLevel.N3, QuestionCategory.TATA_BAHASA,
            "Susun 4 potongan berikut menjadi kalimat yang benar, lalu pilih potongan yang ada di posisi ★ (kedua). 「わたしは日本語が ___ ___ ★ ___ です。」1 上手に　2 話せる　3 ように　4 なりたい",
            listOf("1 上手に", "2 話せる", "3 ように", "4 なりたい"), 1,
            "Susunan benar: 上手に 話せる ように なりたいです。Posisi ★ (kedua) adalah 話せる。"),
        TYPE_GRAMMAR2 to PracticeQuestion(JlptLevel.N3, QuestionCategory.TATA_BAHASA,
            "Susun 4 potongan berikut menjadi kalimat yang benar, lalu pilih potongan yang ada di posisi ★ (kedua). 「この本は ___ ___ ★ ___ です。」1 子どもにも　2 わかりやすく　3 書かれた　4 本",
            listOf("1 子どもにも", "2 わかりやすく", "3 書かれた", "4 本"), 1,
            "Susunan benar: 子どもにも わかりやすく 書かれた 本です。Posisi ★ (kedua) adalah わかりやすく。"),
        // 文章の文法 (Tata bahasa dalam teks) — 2
        TYPE_TEXT_GRAMMAR to PracticeQuestion(JlptLevel.N3, QuestionCategory.TATA_BAHASA,
            "最近、健康のためにジョギングを始めた人が多い。（　　）、ジョギングはお金がかからず、気軽に始められるからだ。",
            listOf("その理由は", "しかし", "たとえば", "それでも"), 0,
            "Kalimat berikutnya menjelaskan alasan banyak orang mulai jogging — その理由は。"),
        TYPE_TEXT_GRAMMAR to PracticeQuestion(JlptLevel.N3, QuestionCategory.TATA_BAHASA,
            "この店のラーメンはおいしい。（　　）、いつも行列ができている。",
            listOf("そのため", "しかし", "たとえば", "それなのに"), 0,
            "Karena enak, maka selalu antre — そのため (oleh karena itu)."),
        // 内容理解（中文） (Bacaan sedang) — 2
        TYPE_MID to PracticeQuestion(JlptLevel.N3, QuestionCategory.MEMBACA,
            "Bacaan: 「日本の会社では、会議の前に資料を配るのが一般的です。参加者は資料を先に読んでおくことが求められます。そのため、会議ではすぐに話し合いを始めることができます。」会議では、なぜすぐに話し合いを始めることができますか。",
            listOf("参加者は資料を先に読んでおくから", "資料がないから", "会議が長いから", "参加者が少ないから"), 0,
            "Peserta sudah membaca materi sebelumnya, jadi diskusi bisa langsung dimulai."),
        TYPE_MID to PracticeQuestion(JlptLevel.N3, QuestionCategory.MEMBACA,
            "Bacaan: 「最近、地方に移住する若者が増えています。家賃が安いことや、自然が多いことが理由です。一方で、仕事が少ないことが問題になっています。」地方に移住する人の問題は何ですか。",
            listOf("仕事が少ないこと", "家賃が高いこと", "自然が少ないこと", "交通が便利すぎること"), 0,
            "「仕事が少ないことが問題になっています」= sedikitnya pekerjaan menjadi masalah."),
        // 内容理解（長文） (Bacaan panjang) — 1
        TYPE_LONG to PracticeQuestion(JlptLevel.N3, QuestionCategory.MEMBACA,
            "Bacaan: 「日本語を学ぶ外国人が増えています。その理由はさまざまです。日本で働きたい人、日本の文化が好きな人、アニメやマンガが好きな人もいます。日本語を学ぶ一番の方法は、毎日少しずつ使うことだと、私は考えています。文法や単語を覚えることも大切ですが、実際に使ってみなければ身につきません。間違えることを恐れずに、話すことが大切です。」筆者によると、日本語を学ぶ一番の方法は何ですか。",
            listOf("毎日少しずつ使い、間違えることを恐れずに話すこと", "文法だけを覚えること", "一度にたくさん勉強すること", "話さずに本だけを読むこと"), 0,
            "Penulis berpendapat: pakai sedikit demi sedikit setiap hari dan jangan takut salah saat berbicara."),
        // 情報検索 (Cari informasi) — 2
        TYPE_INFO to PracticeQuestion(JlptLevel.N3, QuestionCategory.MEMBACA,
            "Bacaan: 「来月の開館時間は午前10時から午後6時までです。休館日は月曜日と祝日です。来月10日（火）は特別開館で、午後8時まで開いています。」来月10日、図書館は何時まで開いていますか。",
            listOf("午後8時", "午後6時", "午後5時", "午前10時"), 0,
            "Tanggal 10 adalah hari buka khusus sampai pukul 20.00."),
        TYPE_INFO to PracticeQuestion(JlptLevel.N3, QuestionCategory.MEMBACA,
            "Bacaan: 「東京駅行きの快速電車は、平日は30分ごとに出ます。土曜日と日曜日は、1時間ごとに出ます。今日は土曜日です。」今日、東京駅行きの快速電車は何分ごとに出ますか。",
            listOf("60分ごと", "30分ごと", "15分ごと", "90分ごと"), 0,
            "Hari ini Sabtu, jadi kereta cepat berangkat setiap 1 jam (60 menit)."),
        // 課題理解 (Menyimak tugas) — 2
        TYPE_TASK to PracticeQuestion(JlptLevel.N3, QuestionCategory.MENDENGARKAN,
            "Dengarkan pesannya, lalu pilih apa yang harus dilakukan pendengar.",
            listOf("明日の午後、山田さんに資料を渡して、電話で知らせる", "明日の朝、山田さんに資料を渡す", "新しい資料を作る", "山田さんに電話するだけ"), 0,
            "Pesan yang dibacakan: 「明日の午後、山田さんに資料を渡してください。資料は机の上にあります。渡したら、電話で知らせてください。」= Besok siang serahkan materi ke Yamada, lalu beri tahu lewat telepon.",
            audioText = "明日の午後、山田さんに資料を渡してください。資料は机の上にあります。渡したら、電話で知らせてください。"),
        TYPE_TASK to PracticeQuestion(JlptLevel.N3, QuestionCategory.MENDENGARKAN,
            "Dengarkan pesannya, lalu pilih apa yang harus dilakukan pendengar.",
            listOf("今週の金曜日までに書類を出す。できなければ月曜日でもいい", "来週の月曜日に書類を出す", "今週の金曜日に書類をもらう", "今日中に書類を出す"), 0,
            "Pesan yang dibacakan: 「今週の金曜日までに、この書類を出してください。出せない場合は、月曜日でもいいです。」= Serahkan dokumen paling lambat Jumat minggu ini; bila tidak sempat, Senin pun boleh.",
            audioText = "今週の金曜日までに、この書類を出してください。出せない場合は、月曜日でもいいです。"),
        // 概要理解 (Garis besar) — 1
        TYPE_OUTLINE to PracticeQuestion(JlptLevel.N3, QuestionCategory.MENDENGARKAN,
            "Dengarkan pendapat pembicara, lalu pilih pendapatnya.",
            listOf("オンラインと対面を組み合わせるのが一番いい", "オンライン会議はやめるべきだ", "対面の会議は必要ない", "オンライン会議はいつも一番いい"), 0,
            "Pembicara: rapat online menghemat waktu perjalanan tetapi sulit membaca ekspresi lawan bicara; menggabungkan online dan tatap muka adalah yang terbaik.",
            audioText = "最近、オンライン会議が増えました。移動の時間が減って便利ですが、相手の表情が見えにくく、話し合いに時間がかかることもあります。私は、オンラインと対面を組み合わせるのが一番いいと思います。"),
        // 発話表現 (Ungkapan lisan) — 1
        TYPE_VERBAL to PracticeQuestion(JlptLevel.N3, QuestionCategory.MENDENGARKAN,
            "Situasi: Kamu terlambat ke rapat dan masuk ke ruang rapat. Ucapan yang tepat adalah?",
            listOf("遅れてすみません", "お先に失礼します", "お疲れさまです", "よろしくお願いします"), 0,
            "Saat masuk rapat dengan terlambat: 「遅れてすみません」 (maaf saya terlambat).",
            audioText = "会議に遅れて、会議室に入ります。何と言いますか。"),
        // 即時応答 (Respons cepat) — 1
        TYPE_QUICK to PracticeQuestion(JlptLevel.N3, QuestionCategory.MENDENGARKAN,
            "Dengarkan, lalu pilih tanggapan yang paling wajar.",
            listOf("ありがとうございます、自分で作ったんです", "すみません、わかりません", "はい、高いです", "いいえ、違います"), 0,
            "Kalimat yang dibacakan: 「この料理、おいしいですね。」Pujian atas masakan dijawab dengan berterima kasih: 「ありがとうございます、自分で作ったんです」.",
            audioText = "この料理、おいしいですね。")
    ),
    JlptLevel.N2 to listOf(
        // 漢字読み (Bacaan kanji) — 2
        TYPE_KANJI_READING to PracticeQuestion(JlptLevel.N2, QuestionCategory.KANJI,
            "Bacaan: 「この案について、もう少し検討します。」Pilih bacaan yang benar untuk kata 「検討」。",
            listOf("けんとう", "げんとう", "けんどう", "けんとお"), 0,
            "「検討」 dibaca けんとう (mempertimbangkan)."),
        TYPE_KANJI_READING to PracticeQuestion(JlptLevel.N2, QuestionCategory.KANJI,
            "Bacaan: 「会議の結果を報告します。」Pilih bacaan yang benar untuk kata 「結果」。",
            listOf("けっか", "けつか", "けっが", "けか"), 0,
            "「結果」 dibaca けっか (hasil)."),
        // 表記 (Penulisan kanji) — 1
        TYPE_ORTHOGRAPHY to PracticeQuestion(JlptLevel.N2, QuestionCategory.KANJI,
            "Kata 「きかい」 dalam kalimat 「日本で働くのは、いいきかいです。」Pilih penulisan kanji yang benar.",
            listOf("機会", "機械", "きかい", "キカイ"), 0,
            "きかい dalam arti kesempatan = 機会. 「機械」 juga dibaca きかい tetapi artinya mesin."),
        // 語形成 (Pembentukan kata) — 1
        TYPE_WORD_FORMATION to PracticeQuestion(JlptLevel.N2, QuestionCategory.KOSAKATA,
            "Kalimat: 「この企画は（　　）可能です。」Pilih awalan yang membentuk kata yang benar.",
            listOf("不", "非", "無", "反"), 0,
            "不可能 = tidak mungkin. 非可能・無可能・反可能 bukan kata yang benar."),
        // 文脈規定 (Kata sesuai konteks) — 2
        TYPE_CONTEXT to PracticeQuestion(JlptLevel.N2, QuestionCategory.KOSAKATA,
            "Kalimat: 「この映画は、子ども（　　）少しこわいかもしれません。」Pilih kata yang paling cocok.",
            listOf("にとって", "について", "に対して", "によって"), 0,
            "「にとって」= bagi (sudut pandang): bagi anak-anak, film ini mungkin sedikit menakutkan."),
        TYPE_CONTEXT to PracticeQuestion(JlptLevel.N2, QuestionCategory.KOSAKATA,
            "Kalimat: 「彼の説明は（　　）わかりやすかった。」Pilih kata yang paling cocok.",
            listOf("とても", "あまり", "ぜんぜん", "けっして"), 0,
            "「とても」= sangat. 「あまり」「ぜんぜん」「けっして」 dipakai dengan bentuk negatif."),
        // 言い換え類義 (Parafrase) — 1
        TYPE_PARAPHRASE to PracticeQuestion(JlptLevel.N2, QuestionCategory.KOSAKATA,
            "Kalimat: 「この店は混雑しています。」Kata yang paling dekat artinya dengan 「混雑」 adalah…",
            listOf("込んでいる", "空いている", "広い", "きれいだ"), 0,
            "混雑している (ramai) ≈ 込んでいる (penuh sesak)."),
        // 用法 (Pemakaian kata) — 2
        TYPE_USAGE to PracticeQuestion(JlptLevel.N2, QuestionCategory.KOSAKATA,
            "Kata 「あえて」. Pilih kalimat yang memakai kata itu dengan benar.",
            listOf("あえて、難しい道を選びました。", "あえて、今日は晴れです。", "あえて、このかばんは赤いです。", "あえて、彼は学生です。"), 0,
            "あえて = dengan sengaja (meski tahu sulit); dipakai dengan keputusan yang disadari."),
        TYPE_USAGE to PracticeQuestion(JlptLevel.N2, QuestionCategory.KOSAKATA,
            "Kata 「いっそ」. Pilih kalimat yang memakai kata itu dengan benar.",
            listOf("いっそ、やめてしまおうかと思った。", "いっそ、今日は月曜日です。", "いっそ、この本は高いです。", "いっそ、彼は来ました。"), 0,
            "いっそ = sekalian saja / lebih baik (dengan nuansa pasrah)."),
        // 文の文法1 (Pilih bentuk tata bahasa) — 1 (baru; + 2 soal lama)
        TYPE_GRAMMAR1 to PracticeQuestion(JlptLevel.N2, QuestionCategory.TATA_BAHASA,
            "この本は高い（　　）、買いました。",
            listOf("のに", "ので", "から", "ために"), 0,
            "「のに」= meskipun: meskipun mahal, tetap membelinya."),
        // 文の文法2 (Susun kalimat ★) — 2
        TYPE_GRAMMAR2 to PracticeQuestion(JlptLevel.N2, QuestionCategory.TATA_BAHASA,
            "Susun 4 potongan berikut menjadi kalimat yang benar, lalu pilih potongan yang ada di posisi ★ (kedua). 「この問題は ___ ___ ★ ___ ください。」1 先生に　2 聞いて　3 わからなければ　4 みて",
            listOf("1 先生に", "2 聞いて", "3 わからなければ", "4 みて"), 0,
            "Susunan benar: わからなければ 先生に 聞いて みてください。Posisi ★ (kedua) adalah 先生に。"),
        TYPE_GRAMMAR2 to PracticeQuestion(JlptLevel.N2, QuestionCategory.TATA_BAHASA,
            "Susun 4 potongan berikut menjadi kalimat yang benar, lalu pilih potongan yang ada di posisi ★ (kedua). 「彼は ___ ___ ★ ___ と言いました。」1 来週から　2 働く　3 ことに　4 なった",
            listOf("1 来週から", "2 働く", "3 ことに", "4 なった"), 1,
            "Susunan benar: 来週から 働く ことに なったと言いました。Posisi ★ (kedua) adalah 働く。"),
        // 文章の文法 (Tata bahasa dalam teks) — 2
        TYPE_TEXT_GRAMMAR to PracticeQuestion(JlptLevel.N2, QuestionCategory.TATA_BAHASA,
            "テレワークが広がったことで、通勤時間が減った。（　　）、仕事と生活の区別がつきにくくなったという声もある。",
            listOf("その一方で", "そのため", "たとえば", "したがって"), 0,
            "Ada sisi lain (sisi negatif) dari kerja remote — その一方で。"),
        TYPE_TEXT_GRAMMAR to PracticeQuestion(JlptLevel.N2, QuestionCategory.TATA_BAHASA,
            "このアプリは無料で使えます。（　　）、特別な機能を使うには、月額500円が必要です。",
            listOf("ただし", "そのため", "たとえば", "したがって"), 0,
            "Ada pengecualian/batasan: fitur khusus berbayar — ただし。"),
        // 内容理解（中文） (Bacaan sedang) — 2
        TYPE_MID to PracticeQuestion(JlptLevel.N2, QuestionCategory.MEMBACA,
            "Bacaan: 「キャッシュレス決済が広がっています。現金を持ち歩かなくて済むので便利です。しかし、高齢者の中には、現金しか使えない人もいます。すべての人が使える仕組みが必要です。」筆者によると、何が必要ですか。",
            listOf("すべての人が使える仕組み", "現金の廃止", "スマホの無料配布", "店の閉鎖"), 0,
            "「すべての人が使える仕組みが必要です」= diperlukan sistem yang bisa dipakai semua orang."),
        TYPE_MID to PracticeQuestion(JlptLevel.N2, QuestionCategory.MEMBACA,
            "Bacaan: 「日本では、人口減少が進んでいる。地方では、学校や病院の数が減り、生活が不便になっている。一方で、空き家を活用して移住者を呼び込む取り組みも始まっている。」地方の町は何を始めていますか。",
            listOf("空き家を活用して移住者を呼び込む", "学校を増やす", "病院を閉鎖する", "税金を上げる"), 0,
            "Upaya yang mulai dilakukan: memanfaatkan rumah kosong untuk menarik pendatang."),
        // 統合理解 (Bacaan terpadu) — 1
        TYPE_INTEGRATED_READING to PracticeQuestion(JlptLevel.N2, QuestionCategory.MEMBACA,
            "Bacaan A: 「佐藤：来月の旅行は、海がいいと思います。泳ぎたいです。」Bacaan B: 「鈴木：私は山がいいと思います。涼しいし、ハイキングができます。」二人の意見の違いは何ですか。",
            listOf("佐藤は海、鈴木は山がいいと思っている", "二人とも海がいいと思っている", "二人とも山がいいと思っている", "佐藤は山、鈴木は海がいいと思っている"), 0,
            "Sato ingin ke laut, Suzuki ingin ke gunung — pendapat mereka berbeda."),
        // 主張理解（長文） (Pendapat penulis) — 1
        TYPE_THEMATIC to PracticeQuestion(JlptLevel.N2, QuestionCategory.MEMBACA,
            "Bacaan: 「本を読むことは、知識を得るだけではない。他人の考えに触れ、自分の考えを深めることでもある。だからこそ、忙しくても読書の時間を大切にしたい。」筆者によると、本を読むことは何ですか。",
            listOf("他人の考えに触れ、自分の考えを深めること", "知識を得るだけのこと", "時間の無駄", "眠くなるための方法"), 0,
            "Menurut penulis, membaca adalah menyentuh pikiran orang lain dan memperdalam pikiran sendiri."),
        // 情報検索 (Cari informasi) — 1
        TYPE_INFO to PracticeQuestion(JlptLevel.N2, QuestionCategory.MEMBACA,
            "Bacaan: 「日時：来月5日（土）午後2時〜4時。場所：市民センター3階。参加費：無料。申し込み：来月1日までに、電話で申し込んでください。」セミナーの申し込みはいつまでですか。",
            listOf("来月1日まで", "来月5日", "今日", "来月3日"), 0,
            "「申し込み：来月1日までに」= pendaftaran paling lambat tanggal 1 bulan depan."),
        // 課題理解 (Menyimak tugas) — 2
        TYPE_TASK to PracticeQuestion(JlptLevel.N2, QuestionCategory.MENDENGARKAN,
            "Dengarkan pesannya, lalu pilih apa yang harus dilakukan pendengar.",
            listOf("金曜日までに資料を準備して、できたら連絡する", "月曜日に資料を準備する", "今日、部長に連絡する", "打ち合わせを中止する"), 0,
            "Pesan yang dibacakan: 「来週の月曜日に、部長と打ち合わせがあります。資料は金曜日までに準備してください。準備ができたら、私に連絡してください。」= Siapkan materi paling lambat Jumat, lalu hubungi pembicara.",
            audioText = "来週の月曜日に、部長と打ち合わせがあります。資料は金曜日までに準備してください。準備ができたら、私に連絡してください。"),
        TYPE_TASK to PracticeQuestion(JlptLevel.N2, QuestionCategory.MENDENGARKAN,
            "Dengarkan pesannya. 遅れる場合、何をしなければなりませんか。",
            listOf("必ず電話する", "そのまま待つ", "帰る", "翌日に会う"), 0,
            "Pesan yang dibacakan: 「明日の朝、九時に駅で会いましょう。遅れる場合は、必ず電話してください。」= Jika terlambat, wajib menelepon.",
            audioText = "明日の朝、九時に駅で会いましょう。遅れる場合は、必ず電話してください。"),
        // 概要理解 (Garis besar) — 1
        TYPE_OUTLINE to PracticeQuestion(JlptLevel.N2, QuestionCategory.MENDENGARKAN,
            "Dengarkan pendapat pembicara, lalu pilih pendapatnya.",
            listOf("地方の魅力をもっと伝えることが大切だ", "若者は都会に住むべきだ", "地方の家賃は高すぎる", "地方に仕事は十分にある"), 0,
            "Pembicara: makin banyak anak muda bekerja di daerah karena sewa murah dan alam banyak; masalahnya sedikit pekerjaan; penting menyampaikan daya tarik daerah.",
            audioText = "最近、若い人の間で、地方で働く人が増えています。家賃が安く、自然が多いからです。しかし、仕事の数が少ないという問題もあります。私は、地方の魅力をもっと伝えることが大切だと思います。"),
        // 即時応答 (Respons cepat) — 2
        TYPE_QUICK to PracticeQuestion(JlptLevel.N2, QuestionCategory.MENDENGARKAN,
            "Dengarkan, lalu pilih tanggapan yang paling wajar.",
            listOf("はい、わかりました", "いいえ、見ません", "すみません、わかりません", "はい、資料です"), 0,
            "Kalimat yang dibacakan: 「この資料、明日までに見ていただけますか。」Permintaan sopan dijawab dengan menyanggupi: 「はい、わかりました」.",
            audioText = "この資料、明日までに見ていただけますか。"),
        TYPE_QUICK to PracticeQuestion(JlptLevel.N2, QuestionCategory.MENDENGARKAN,
            "Dengarkan, lalu pilih tanggapan yang paling wajar.",
            listOf("はい、どうしましたか", "いいえ、手伝いません", "すみません、わかりません", "はい、そうです"), 0,
            "Kalimat yang dibacakan: 「すみません、ちょっとお手伝いいただけますか。」Permintaan bantuan dijawab dengan menanyakan keperluannya: 「はい、どうしましたか」.",
            audioText = "すみません、ちょっとお手伝いいただけますか。"),
        // 統合理解 (Menyimak terpadu) — 1
        // CATATAN JUJUR: di ujian asli, tipe ini berupa percakapan panjang
        // multi-pembicara. Di sini disimulasikan sebagai narasi TTS satu
        // suara yang membandingkan dua pendapat, lalu menanyakan kesepakatan.
        TYPE_INTEGRATED_LISTENING to PracticeQuestion(JlptLevel.N2, QuestionCategory.MENDENGARKAN,
            "Dengarkan pembicaraan dua orang (dibacakan sebagai narasi), lalu pilih apa yang mereka putuskan.",
            listOf("駅の近くの店に決めた", "郊外の店に決めた", "店を開かないことにした", "来週また話し合うことにした"), 0,
            "Tanaka ingin dekat stasiun agar mudah didatangi pelanggan; Suzuki ingin pinggiran kota karena sewa murah; setelah berdiskusi mereka memutuskan toko dekat stasiun.",
            audioText = "田中さんと鈴木さんは、新しい店の場所について話しています。田中さんは、駅の近くがいいと言いました。お客さんが来やすいからです。鈴木さんは、家賃が安い郊外がいいと言いました。二人は話し合って、駅の近くの店に決めました。")
    ),
    JlptLevel.N1 to listOf(
        // 漢字読み (Bacaan kanji) — 2
        TYPE_KANJI_READING to PracticeQuestion(JlptLevel.N1, QuestionCategory.KANJI,
            "Bacaan: 「病気は悪化する一方です。」Pilih bacaan yang benar untuk kata 「悪化」。",
            listOf("あっか", "あくか", "あっが", "あか"), 0,
            "「悪化」 dibaca あっか (memburuk)."),
        TYPE_KANJI_READING to PracticeQuestion(JlptLevel.N1, QuestionCategory.KANJI,
            "Bacaan: 「この国の資源は乏しい。」Pilih bacaan yang benar untuk kata 「乏しい」。",
            listOf("とぼしい", "ともしい", "どぼしい", "とぼし"), 0,
            "「乏しい」 dibaca とぼしい (sedikit/langka)."),
        // 文脈規定 (Kata sesuai konteks) — 2
        TYPE_CONTEXT to PracticeQuestion(JlptLevel.N1, QuestionCategory.KOSAKATA,
            "Kalimat: 「彼の説明は、専門家（　　）わかりにくい。」Pilih kata yang paling cocok.",
            listOf("にとって", "について", "に対して", "によって"), 0,
            "「にとって」= bagi (sudut pandang): bahkan bagi ahli pun penjelasannya sulit dipahami."),
        TYPE_CONTEXT to PracticeQuestion(JlptLevel.N1, QuestionCategory.KOSAKATA,
            "Kalimat: 「この本は、内容（　　）優れている。」Pilih kata yang paling cocok.",
            listOf("の点で", "について", "に対して", "によって"), 0,
            "「内容の点で優れている」= unggul dari segi isi."),
        // 言い換え類義 (Parafrase) — 2
        TYPE_PARAPHRASE to PracticeQuestion(JlptLevel.N1, QuestionCategory.KOSAKATA,
            "Kalimat: 「彼は慎重な人です。」Kata yang paling dekat artinya dengan 「慎重」 adalah…",
            listOf("注意深い", "大胆だ", "速い", "明るい"), 0,
            "慎重 (hati-hati) ≈ 注意深い (penuh perhatian)."),
        TYPE_PARAPHRASE to PracticeQuestion(JlptLevel.N1, QuestionCategory.KOSAKATA,
            "Kalimat: 「この件は、やむを得ない事情で延期されました。」Kata yang paling dekat artinya dengan 「やむを得ない」 adalah…",
            listOf("しかたがない", "わざとだ", "簡単だ", "予定どおりだ"), 0,
            "やむを得ない (tidak dapat dihindari) ≈ しかたがない (tidak ada pilihan lain)."),
        // 用法 (Pemakaian kata) — 2
        TYPE_USAGE to PracticeQuestion(JlptLevel.N1, QuestionCategory.KOSAKATA,
            "Kata 「かねて」. Pilih kalimat yang memakai kata itu dengan benar.",
            listOf("かねてからの希望がかないました。", "かねて、今日は晴れです。", "かねて、このかばんは赤いです。", "かねて、彼は学生です。"), 0,
            "かねて (から) = sejak dulu; dipakai untuk harapan yang sudah lama ada."),
        TYPE_USAGE to PracticeQuestion(JlptLevel.N1, QuestionCategory.KOSAKATA,
            "Kata 「あいにく」. Pilih kalimat yang memakai kata itu dengan benar.",
            listOf("あいにく、今日は雨です。", "あいにく、今日は晴れです。", "あいにく、このかばんは新しいです。", "あいにく、彼は元気です。"), 0,
            "あいにく = sayangnya; dipakai untuk hal yang tidak diharapkan, seperti hujan."),
        // 文の文法1 (Pilih bentuk tata bahasa) — 1 (baru; + 2 soal lama)
        TYPE_GRAMMAR1 to PracticeQuestion(JlptLevel.N1, QuestionCategory.TATA_BAHASA,
            "雨が降っている（　　）、試合は行われました。",
            listOf("にもかかわらず", "おかげで", "せいで", "とおりに"), 0,
            "「にもかかわらず」= meskipun: meskipun hujan, pertandingan tetap berlangsung."),
        // 文の文法2 (Susun kalimat ★) — 2
        TYPE_GRAMMAR2 to PracticeQuestion(JlptLevel.N1, QuestionCategory.TATA_BAHASA,
            "Susun 4 potongan berikut menjadi kalimat yang benar, lalu pilih potongan yang ada di posisi ★ (kedua). 「この計画には ___ ___ ★ ___ 。」1 実現の　2 可能性が　3 ほとんど　4 ない",
            listOf("1 実現の", "2 可能性が", "3 ほとんど", "4 ない"), 1,
            "Susunan benar: 実現の 可能性が ほとんど ない。Posisi ★ (kedua) adalah 可能性が。"),
        TYPE_GRAMMAR2 to PracticeQuestion(JlptLevel.N1, QuestionCategory.TATA_BAHASA,
            "Susun 4 potongan berikut menjadi kalimat yang benar, lalu pilih potongan yang ada di posisi ★ (kedua). 「社長は ___ ___ ★ ___ と言いました。」1 新しい工場を　2 来年　3 建てる　4 ことにした",
            listOf("1 新しい工場を", "2 来年", "3 建てる", "4 ことにした"), 0,
            "Susunan benar: 来年 新しい工場を 建てる ことにしたと言いました。Posisi ★ (kedua) adalah 新しい工場を。"),
        // 文章の文法 (Tata bahasa dalam teks) — 2
        TYPE_TEXT_GRAMMAR to PracticeQuestion(JlptLevel.N1, QuestionCategory.TATA_BAHASA,
            "デジタル化が進むほど、情報へのアクセスは容易になる。（　　）、情報の真偽を見極める力の重要性も高まっている。",
            listOf("その一方で", "そのため", "たとえば", "したがって"), 0,
            "Ada sisi lain: makin mudah mengakses informasi, makin penting menilai benar-tidaknya — その一方で。"),
        TYPE_TEXT_GRAMMAR to PracticeQuestion(JlptLevel.N1, QuestionCategory.TATA_BAHASA,
            "本を読む習慣は、子どものころに身につくものだ。（　　）、親が本を読む姿を見せることが大切だと言われている。",
            listOf("そのため", "しかし", "たとえば", "それでも"), 0,
            "Karena kebiasaan terbentuk sejak kecil, maka penting menunjukkan teladan membaca — そのため。"),
        // 内容理解（中文） (Bacaan sedang) — 2
        TYPE_MID to PracticeQuestion(JlptLevel.N1, QuestionCategory.MEMBACA,
            "Bacaan: 「近年、地方の人口減少が進んでいる。学校や病院の数が減り、生活が不便になっている。一方で、空き家を活用して移住者を呼び込む取り組みも始まっている。」地方の町は何を始めていますか。",
            listOf("空き家を活用して移住者を呼び込む", "学校を増やす", "病院を閉鎖する", "出生率を上げる"), 0,
            "Upaya yang mulai dilakukan: memanfaatkan rumah kosong untuk menarik pendatang."),
        TYPE_MID to PracticeQuestion(JlptLevel.N1, QuestionCategory.MEMBACA,
            "Bacaan: 「近年、働き方が大きく変わっている。在宅勤務が広がり、通勤時間が減った。しかし、同僚との交流が減ったと感じる人も多い。企業は、働き方と交流の両立を考える必要がある。」企業は何を考える必要がありますか。",
            listOf("働き方と交流の両立", "通勤時間の増加", "在宅勤務の廃止", "同僚との交流の禁止"), 0,
            "「企業は、働き方と交流の両立を考える必要がある」= perusahaan perlu memikirkan keseimbangan cara kerja dan interaksi."),
        // 内容理解（長文） (Bacaan panjang) — 2
        TYPE_LONG to PracticeQuestion(JlptLevel.N1, QuestionCategory.MEMBACA,
            "Bacaan: 「日本では、少子高齢化が進んでいる。若い世代の負担が増える一方で、高齢者を支える仕組みも必要だ。政府は、子育て支援や、働き方改革を進めている。しかし、制度だけでは解決できない。地域のつながりや、家族の支え合いも大切だ。私たちは、社会全体でこの問題に向き合う必要がある。」筆者によると、制度のほかに何が大切ですか。",
            listOf("地域のつながりや、家族の支え合い", "子育て支援の廃止", "働き方改革の中止", "高齢者の負担増加"), 0,
            "Selain sistem, yang penting adalah ikatan komunitas dan saling mendukung dalam keluarga."),
        TYPE_LONG to PracticeQuestion(JlptLevel.N1, QuestionCategory.MEMBACA,
            "Bacaan: 「近年、SNSの利用が広がっている。情報の発信が簡単になった一方で、誤った情報も広がりやすくなった。情報を受け取る側は、その真偽を見極める力が求められる。学校でも、メディアリテラシーの教育が重要視されるようになっている。」情報を受け取る側に求められるのは何ですか。",
            listOf("情報の真偽を見極める力", "情報の発信をやめること", "SNSの利用禁止", "学校に行かないこと"), 0,
            "Penerima informasi dituntut mampu menilai benar-tidaknya informasi (literasi media)."),
        // 統合理解 (Bacaan terpadu) — 1
        TYPE_INTEGRATED_READING to PracticeQuestion(JlptLevel.N1, QuestionCategory.MEMBACA,
            "Bacaan A: 「田中：日本の働き方は、長時間労働が問題だ。もっと休みを増やすべきだ。」Bacaan B: 「鈴木：休みを増やすことは大切だ。しかし、仕事の量を減らさなければ、休みは増やせない。」二人の意見に共通しているのは何ですか。",
            listOf("休みを増やすことは大切だ", "長時間労働は問題ではない", "仕事の量を増やすべきだ", "休みは必要ない"), 0,
            "Keduanya sepakat bahwa menambah libur itu penting; Suzuki menambahkan syaratnya."),
        // 主張理解（長文） (Pendapat penulis) — 1
        TYPE_THEMATIC to PracticeQuestion(JlptLevel.N1, QuestionCategory.MEMBACA,
            "Bacaan: 「失敗を恐れる人は多い。しかし、失敗は学びの機会でもある。失敗から学んだことは、忘れにくい。だからこそ、失敗を恐れずに挑戦することが大切だ。」筆者によると、何が大切ですか。",
            listOf("失敗を恐れずに挑戦することが大切だ", "失敗は避けるべきだ", "挑戦は危険だ", "失敗からは何も学べない"), 0,
            "Menurut penulis, penting untuk berani mencoba tanpa takut gagal, karena kegagalan adalah kesempatan belajar."),
        // 情報検索 (Cari informasi) — 2
        TYPE_INFO to PracticeQuestion(JlptLevel.N1, QuestionCategory.MEMBACA,
            "Bacaan: 「会議室A：午前9時〜午後5時。会議室B：午前10時〜午後6時。予約は使用日の3日前までに、受付で申し込んでください。なお、月曜日は両方の会議室とも利用できません。」月曜日、会議室はどうなりますか。",
            listOf("両方の会議室とも利用できない", "会議室Aだけ利用できる", "会議室Bだけ利用できる", "両方とも利用できる"), 0,
            "「月曜日は両方の会議室とも利用できません」= hari Senin kedua ruang rapat tidak bisa dipakai."),
        TYPE_INFO to PracticeQuestion(JlptLevel.N1, QuestionCategory.MEMBACA,
            "Bacaan: 「本は一度に5冊まで、2週間借りられます。延長は一度だけ、1週間可能です。ただし、予約が入っている本は延長できません。」延長した場合、本は最長で何週間借りられますか。",
            listOf("3週間", "2週間", "4週間", "1週間"), 0,
            "2 minggu + perpanjangan 1 minggu = paling lama 3 minggu."),
        // 課題理解 (Menyimak tugas) — 2
        TYPE_TASK to PracticeQuestion(JlptLevel.N1, QuestionCategory.MENDENGARKAN,
            "Dengarkan pesannya, lalu pilih apa yang harus dilakukan pendengar.",
            listOf("会議の前日までに資料を山田さんに送る", "会議の当日に資料を山田さんに送る", "資料を部長に送る", "来週の会議を中止する"), 0,
            "Pesan yang dibacakan: 「来週の会議では、新しい企画について話し合います。資料は、会議の前日までに送ってください。送り先は、山田さんです。」= Kirim materi ke Yamada paling lambat sehari sebelum rapat.",
            audioText = "来週の会議では、新しい企画について話し合います。資料は、会議の前日までに送ってください。送り先は、山田さんです。"),
        TYPE_TASK to PracticeQuestion(JlptLevel.N1, QuestionCategory.MENDENGARKAN,
            "Dengarkan pesannya. 出張のとき、資料のほかに何を持っていかなければなりませんか。",
            listOf("名刺", "パスポート", "パソコン", "かばん"), 0,
            "Pesan yang dibacakan: 「今度の出張では、資料のほかに、名刺も持っていってください。ホテルの予約は済んでいます。」= Selain materi, bawa juga kartu nama.",
            audioText = "今度の出張では、資料のほかに、名刺も持っていってください。ホテルの予約は済んでいます。"),
        // 概要理解 (Garis besar) — 1
        TYPE_OUTLINE to PracticeQuestion(JlptLevel.N1, QuestionCategory.MENDENGARKAN,
            "Dengarkan pendapat pembicara, lalu pilih pendapatnya.",
            listOf("働き方と交流の両立が、これからの課題だ", "在宅勤務をやめるべきだ", "通勤時間を増やすべきだ", "同僚との交流は必要ない"), 0,
            "Pembicara: kerja remote mengurangi waktu perjalanan tetapi juga mengurangi interaksi; keseimbangan cara kerja dan interaksi adalah tantangan ke depan.",
            audioText = "近年、働き方が大きく変わっています。在宅勤務が広がり、通勤時間が減りました。しかし、同僚との交流が減ったと感じる人も多い。私は、働き方と交流の両立が、これからの課題だと思います。"),
        // 即時応答 (Respons cepat) — 1
        TYPE_QUICK to PracticeQuestion(JlptLevel.N1, QuestionCategory.MENDENGARKAN,
            "Dengarkan, lalu pilih tanggapan yang paling wajar.",
            listOf("いいえ、お気になさらず", "はい、忙しいです", "すみません、わかりません", "いいえ、違います"), 0,
            "Kalimat yang dibacakan: 「お忙しいところ、申し訳ありません。」Permintaan maaf karena mengganggu dijawab dengan merendah: 「いいえ、お気になさらず」.",
            audioText = "お忙しいところ、申し訳ありません。"),
        // 統合理解 (Menyimak terpadu) — 1
        // CATATAN JUJUR: di ujian asli, tipe ini berupa percakapan panjang
        // multi-pembicara. Di sini disimulasikan sebagai narasi TTS satu
        // suara yang membandingkan dua pendapat, lalu menanyakan kesepakatan.
        TYPE_INTEGRATED_LISTENING to PracticeQuestion(JlptLevel.N1, QuestionCategory.MENDENGARKAN,
            "Dengarkan pembicaraan dua orang (dibacakan sebagai narasi), lalu pilih apa yang mereka putuskan.",
            listOf("再来月から始めることに決めた", "来月から始めることに決めた", "プロジェクトをやめることにした", "準備をしないことにした"), 0,
            "Tanaka ingin memulai bulan depan; Suzuki berpendapat persiapan belum cukup; setelah berdiskusi mereka memutuskan memulai bulan depannya lagi (再来月).",
            audioText = "田中さんと鈴木さんは、新しいプロジェクトについて話しています。田中さんは、来月から始めるべきだと言いました。鈴木さんは、準備がまだ不十分だと言いました。二人は話し合って、再来月から始めることに決めました。")
)
)
