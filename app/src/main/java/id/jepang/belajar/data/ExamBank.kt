package id.jepang.belajar.data

import kotlin.math.roundToInt

/**
 * Mode "Ujian" — SIMULASI ujian JLPT, bukan ujian resmi.
 *
 * JUJUR SOAL SUMBER SOAL — baca sebelum mengubah file ini:
 * - Soal ujian asli JLPT TIDAK PERNAH dipublikasikan oleh JEES dan
 *   berhak cipta; soal asli TIDAK BOLEH disalin ke aplikasi ini.
 * - Soal contoh resmi JLPT (gratis di jlpt.jp) TIDAK disertakan di sini:
 *   saat file ini ditulis (2026-12-02) situs jlpt.jp sedang maintenance
 *   sehingga teks resminya tidak bisa diverifikasi langsung, dan menyalin
 *   soal dari blog pihak ketiga berisiko salah / melanggar hak cipta.
 *   Pengguna diarahkan ke jlpt.jp lewat catatan di ExamScreen.
 * - SEMUA soal ujian di aplikasi ini adalah "Latihan gaya JLPT": soal
 *   original yang dibuat untuk aplikasi ini, mengikuti format, jenis soal,
 *   dan tingkat kesulitan JLPT. Tidak ada satu pun yang dilabeli sebagai
 *   soal asli / soal contoh resmi / past paper.
 *
 * FORMAT RESMI (sumber: jlpt.jp — "Test sections and time" dan
 * "Passing scores"; dicek 2026-12-02, situs sedang maintenance saat itu,
 * angka dikonfirmasi dari beberapa sumber yang mengutip jlpt.jp):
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
 * berisi 30 soal per level (25 dari bank soal aplikasi + 5 soal khusus
 * ujian di bawah), dengan WAKTU PER BAGIAN YANG SAMA dengan ujian asli.
 * Karena jumlah soalnya lebih sedikit, skor di sini adalah PERKIRAAN
 * (skala 0–180) dan BUKAN skor resmi JLPT. Hal ini ditulis jelas di layar.
 */

enum class ExamScoringSection {
    LANGUAGE_KNOWLEDGE, READING, LISTENING
}

data class ExamItem(
    val question: PracticeQuestion,
    val scoringSection: ExamScoringSection
)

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
    val vocabItems = (bank.filter {
        it.category == QuestionCategory.KOSAKATA || it.category == QuestionCategory.KANJI
    }.take(10)).map { ExamItem(it, ExamScoringSection.LANGUAGE_KNOWLEDGE) }
    val grammarItems = (bank.filter { it.category == QuestionCategory.TATA_BAHASA } +
        examOnlyGrammarQuestions[level].orEmpty())
        .map { withShuffledOptions(it) }
        .map { ExamItem(it, ExamScoringSection.LANGUAGE_KNOWLEDGE) }
    val readingItems = bank.filter { it.category == QuestionCategory.MEMBACA }
        .map { ExamItem(it, ExamScoringSection.READING) }
    val listeningItems = (bank.filter { it.category == QuestionCategory.MENDENGARKAN } +
        examOnlyListeningQuestions[level].orEmpty())
        .map { withShuffledOptions(it) }
        .map { ExamItem(it, ExamScoringSection.LISTENING) }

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
