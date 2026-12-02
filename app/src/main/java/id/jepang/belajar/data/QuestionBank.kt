package id.jepang.belajar.data

/**
 * Bank soal latihan gaya JLPT — ORIGINAL, dibuat sendiri untuk aplikasi ini.
 * Bukan salinan soal ujian resmi. Format dan tingkat kesulitan mengikuti
 * JLPT terbaru, dengan kosakata dan situasi sehari-hari yang relevan
 * sekarang (belanja online, ponsel, kerja remote, dll).
 *
 * Per level: 30 soal = Kosakata 8 + Kanji 7 + Tata Bahasa 7 + Membaca 5
 * + Mendengarkan 3. Total 150 soal (N5–N1).
 */
enum class QuestionCategory {
    KOSAKATA, KANJI, TATA_BAHASA, MEMBACA, MENDENGARKAN
}

data class PracticeQuestion(
    val level: JlptLevel,
    val category: QuestionCategory,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val audioText: String? = null
)

// Acak urutan pilihan jawaban dan sesuaikan correctIndex.
// Dipakai untuk SEMUA soal, supaya soal tulisan tangan (yang correctIndex-nya 0)
// tidak selalu menaruh jawaban benar di pilihan pertama.
fun withShuffledOptions(q: PracticeQuestion): PracticeQuestion {
    val paired = q.options.mapIndexed { i, text -> text to (i == q.correctIndex) }
    val shuffled = paired.shuffled()
    return q.copy(
        options = shuffled.map { it.first },
        correctIndex = shuffled.indexOfFirst { it.second }
    )
}

fun questionsForLevel(level: JlptLevel): List<PracticeQuestion> =
    (generatedVocabQuestions(level) +
        generatedKanjiQuestions(level) +
        generatedGrammarQuestions(level) +
        readingQuestions[level].orEmpty() +
        listeningQuestions[level].orEmpty())
        .map(::withShuffledOptions)

fun questionsFor(level: JlptLevel, category: QuestionCategory?): List<PracticeQuestion> {
    val all = questionsForLevel(level)
    return if (category == null) all else all.filter { it.category == category }
}

fun generatedVocabQuestions(level: JlptLevel): List<PracticeQuestion> {
    val vocab = vocabForLevel(level)
    return vocab.take(12).shuffled().take(8).map { v ->
        val distractors = vocab.filter { it.meaning != v.meaning }.shuffled().take(3).map { it.meaning }
        val options = (distractors + v.meaning).shuffled()
        PracticeQuestion(
            level = level,
            category = QuestionCategory.KOSAKATA,
            question = "Apa arti \"${v.japanese}\" (${v.reading})?",
            options = options,
            correctIndex = options.indexOf(v.meaning),
            explanation = "${v.japanese} (${v.reading}) berarti \"${v.meaning}\". Contoh: ${v.exampleJa} — ${v.exampleId}"
        )
    }
}

fun generatedKanjiQuestions(level: JlptLevel): List<PracticeQuestion> {
    val kanji = kanjiForLevel(level)
    return kanji.shuffled().take(7).map { k ->
        val distractors = kanji.filter { it.meaning != k.meaning }.shuffled().take(3).map { it.meaning }
        val options = (distractors + k.meaning).shuffled()
        PracticeQuestion(
            level = level,
            category = QuestionCategory.KANJI,
            question = "Apa arti kanji \"${k.kanji}\"?",
            options = options,
            correctIndex = options.indexOf(k.meaning),
            explanation = "${k.kanji} berarti \"${k.meaning}\". On: ${k.onReading}, Kun: ${k.kunReading}. Contoh: ${k.exampleWord} (${k.exampleReading}) — ${k.exampleMeaning}"
        )
    }
}

fun generatedGrammarQuestions(level: JlptLevel): List<PracticeQuestion> {
    val grammar = grammarForLevel(level)
    return grammar.shuffled().take(7).map { g ->
        val distractors = grammar.filter { it.meaning != g.meaning }.shuffled().take(3).map { it.meaning }
        val options = (distractors + g.meaning).shuffled()
        PracticeQuestion(
            level = level,
            category = QuestionCategory.TATA_BAHASA,
            question = "Apa arti pola \"${g.pattern}\"?",
            options = options,
            correctIndex = options.indexOf(g.meaning),
            explanation = "${g.pattern} berarti \"${g.meaning}\". Contoh: ${g.exampleJa} — ${g.exampleId}"
        )
    }
}

// ---------------------------------------------------------------------------
// MEMBACA — 5 bacaan asli per level, situasi modern.
// ---------------------------------------------------------------------------

val readingQuestions: Map<JlptLevel, List<PracticeQuestion>> = mapOf(
    JlptLevel.N5 to listOf(
        PracticeQuestion(JlptLevel.N5, QuestionCategory.MEMBACA,
            "Bacaan: 「あした、山田さんと駅で会います。十時に会います。」Kapan mereka bertemu?",
            listOf("Besok pukul 10", "Hari ini pukul 10", "Besok pukul 9", "Kemarin pukul 10"), 0,
            "「あした」= besok, 「十時」= pukul 10. Jadi mereka bertemu besok pukul 10."),
        PracticeQuestion(JlptLevel.N5, QuestionCategory.MEMBACA,
            "Bacaan: 「月曜日は数学、火曜日は日本語です。」Pelajaran apa pada hari Selasa?",
            listOf("Bahasa Jepang", "Matematika", "Bahasa Inggris", "Olahraga"), 0,
            "「火曜日」= Selasa, pelajarannya 「日本語」= bahasa Jepang."),
        PracticeQuestion(JlptLevel.N5, QuestionCategory.MEMBACA,
            "Bacaan: 「スーパーでりんごが安いです。一個百円です。」Berapa harga satu apel?",
            listOf("100 yen", "200 yen", "1000 yen", "10 yen"), 0,
            "「一個百円」= satu buah 100 yen."),
        PracticeQuestion(JlptLevel.N5, QuestionCategory.MEMBACA,
            "Bacaan: 「あしたは雨です。かさを持ってください。」Apa yang harus dibawa besok?",
            listOf("Payung", "Topi", "Kacamata", "Tas"), 0,
            "「かさ」= payung. Karena besok hujan, bawa payung."),
        PracticeQuestion(JlptLevel.N5, QuestionCategory.MEMBACA,
            "Bacaan: 「私の家族は四人です。父と母と妹と私です。」Berapa jumlah anggota keluarga?",
            listOf("4 orang", "3 orang", "5 orang", "2 orang"), 0,
            "Disebutkan ayah, ibu, adik perempuan, dan saya = 4 orang.")
    ),
    JlptLevel.N4 to listOf(
        PracticeQuestion(JlptLevel.N4, QuestionCategory.MEMBACA,
            "Bacaan: 「京都へ旅行に行きます。新幹線で二時間かかります。」Berapa lama perjalanan ke Kyoto?",
            listOf("2 jam dengan shinkansen", "1 jam dengan bus", "3 jam dengan kereta biasa", "2 jam dengan pesawat"), 0,
            "「新幹線で二時間」= 2 jam dengan shinkansen."),
        PracticeQuestion(JlptLevel.N4, QuestionCategory.MEMBACA,
            "Bacaan: 「アルバイトの仕事は午後五時から九時までです。土曜日は休みです。」Kapan dia bekerja?",
            listOf("17.00–21.00, libur Sabtu", "09.00–17.00 setiap hari", "17.00–21.00 hanya Sabtu", "09.00–21.00"), 0,
            "「午後五時から九時まで」= 17.00–21.00, dan Sabtu libur."),
        PracticeQuestion(JlptLevel.N4, QuestionCategory.MEMBACA,
            "Bacaan: 「このレストランは予約が必要です。電話で予約してください。」Apa yang harus dilakukan sebelum datang?",
            listOf("Reservasi lewat telepon", "Datang langsung tanpa reservasi", "Pesan lewat aplikasi saja", "Bayar di muka"), 0,
            "Teks menyebut reservasi diperlukan dan dilakukan lewat telepon."),
        PracticeQuestion(JlptLevel.N4, QuestionCategory.MEMBACA,
            "Bacaan: 「電車が遅れています。十分遅れます。」Apa yang terjadi dengan kereta?",
            listOf("Terlambat 10 menit", "Berhenti beroperasi", "Datang lebih cepat", "Pindah jalur"), 0,
            "「十分遅れます」= terlambat 10 menit."),
        PracticeQuestion(JlptLevel.N4, QuestionCategory.MEMBACA,
            "Bacaan: 「田中さんは来月引っ越します。新しい家は駅の近くです。」Di mana rumah baru Tanaka?",
            listOf("Dekat stasiun", "Dekat sekolah", "Di pegunungan", "Di pusat kota"), 0,
            "「駅の近く」= dekat stasiun.")
    ),
    JlptLevel.N3 to listOf(
        PracticeQuestion(JlptLevel.N3, QuestionCategory.MEMBACA,
            "Bacaan: 「市はごみの分別を呼びかけています。ペットボトルは洗って出してください。」Apa yang diminta pemerintah kota?",
            listOf("Pilah sampah, cuci botol PET sebelum dibuang", "Jangan membuang botol PET", "Bakar semua sampah", "Buang sampah kapan saja"), 0,
            "Teks meminta pemilahan sampah dan botol PET dicuci dulu."),
        PracticeQuestion(JlptLevel.N3, QuestionCategory.MEMBACA,
            "Bacaan: 「明日の会議は午後二時から三時に変更になりました。場所は同じです。」Kapan rapat besok?",
            listOf("14.00–15.00, tempat sama", "10.00–11.00, tempat baru", "14.00–16.00", "Dibatalkan"), 0,
            "Rapat diubah menjadi pukul 14.00–15.00, tempat tidak berubah."),
        PracticeQuestion(JlptLevel.N3, QuestionCategory.MEMBACA,
            "Bacaan: 「子どもがスマホを使う時間が増えています。専門家は、寝る前の使用を控えるよう勧めています。」Apa saran ahli?",
            listOf("Kurangi penggunaan ponsel sebelum tidur", "Larangan total ponsel untuk anak", "Gunakan ponsel lebih lama", "Tidur dengan ponsel menyala"), 0,
            "Ahli menyarankan mengurangi penggunaan sebelum tidur, bukan melarang total."),
        PracticeQuestion(JlptLevel.N3, QuestionCategory.MEMBACA,
            "Bacaan: 「このアパートでは、夜十時以降、大きな音を出してはいけません。」Apa aturan apartemen itu?",
            listOf("Setelah pukul 22.00 dilarang berisik", "Dilarang keluar malam", "Dilarang menerima tamu", "Wajib tidur pukul 22.00"), 0,
            "Aturannya: setelah pukul 22.00 tidak boleh membuat suara besar."),
        PracticeQuestion(JlptLevel.N3, QuestionCategory.MEMBACA,
            "Bacaan: 「言語を学ぶ一番の方法は、毎日少しずつ使うことだと筆者は考えています。」Menurut penulis, cara terbaik belajar bahasa adalah?",
            listOf("Menggunakannya sedikit demi sedikit setiap hari", "Menghafal kamus sekaligus", "Hanya belajar tata bahasa", "Belajar seminggu sekali dalam waktu lama"), 0,
            "Penulis berpendapat: pakai sedikit demi sedikit setiap hari.")
    ),
    JlptLevel.N2 to listOf(
        PracticeQuestion(JlptLevel.N2, QuestionCategory.MEMBACA,
            "Bacaan: 「今期の売上は前年比で15％増加しました。主な理由は、オンライン販売の拡大です。」Mengapa penjualan meningkat?",
            listOf("Karena penjualan online meluas", "Karena harga naik", "Karena toko baru di luar negeri", "Karena iklan TV saja"), 0,
            "Teks menyebut alasan utamanya adalah perluasan penjualan online."),
        PracticeQuestion(JlptLevel.N2, QuestionCategory.MEMBACA,
            "Bacaan: 「在宅勤務が広がり、通勤時間が減った一方で、同僚との交流が減ったと感じる人も多い。」Apa sisi negatif kerja remote menurut teks?",
            listOf("Interaksi dengan rekan kerja berkurang", "Gaji menurun", "Jam kerja bertambah", "Biaya listrik naik"), 0,
            "Sisi negatif yang disebut: berkurangnya interaksi dengan rekan kerja."),
        PracticeQuestion(JlptLevel.N2, QuestionCategory.MEMBACA,
            "Bacaan: 「AIを使った診断支援の研究が進んでいます。ただし、最終的な判断は医師が行うべきだという意見もあります。」Apa pendapat yang disebutkan?",
            listOf("Keputusan akhir tetap harus oleh dokter", "AI harus menggantikan dokter sepenuhnya", "Penelitian AI harus dihentikan", "Dokter tidak perlu belajar AI"), 0,
            "Teks menyebut keputusan akhir sebaiknya tetap oleh dokter."),
        PracticeQuestion(JlptLevel.N2, QuestionCategory.MEMBACA,
            "Bacaan: 「システムメンテナンスのため、明日午前2時から4時までサービスが利用できません。」Kapan layanan tidak bisa dipakai?",
            listOf("Besok 02.00–04.00", "Hari ini 02.00–04.00", "Besok sepanjang hari", "Minggu depan"), 0,
            "Disebutkan besok pukul 02.00–04.00 karena pemeliharaan sistem."),
        PracticeQuestion(JlptLevel.N2, QuestionCategory.MEMBACA,
            "Bacaan: 「キャッシュレス決済が増えていますが、高齢者の中には現金しか使えない人もいます。」Apa masalah yang disorot teks?",
            listOf("Sebagian lansia hanya bisa memakai uang tunai", "Uang tunai akan dilarang", "Semua orang sudah memakai cashless", "Bank menolak uang tunai"), 0,
            "Masalahnya: sebagian lansia hanya bisa memakai uang tunai.")
    ),
    JlptLevel.N1 to listOf(
        PracticeQuestion(JlptLevel.N1, QuestionCategory.MEMBACA,
            "Bacaan: 「言語は時代とともに変化する。変化を嘆く声もあるが、変化こそが言語の生命力であるという見方もできる。」Apa pandangan penulis?",
            listOf("Perubahan adalah bukti vitalitas bahasa", "Bahasa harus dijaga agar tidak berubah", "Perubahan bahasa selalu buruk", "Bahasa kuno lebih unggul"), 0,
            "Penulis berpendapat perubahan justru menunjukkan daya hidup bahasa."),
        PracticeQuestion(JlptLevel.N1, QuestionCategory.MEMBACA,
            "Bacaan: 「AIの判断が誤った場合、誰が責任を負うのか。開発者か、使用者か、それとも制度か。答えは一つではない。」Apa inti persoalan teks?",
            listOf("Siapa yang bertanggung jawab atas kesalahan AI", "Cara membuat AI yang sempurna", "Biaya pengembangan AI", "Sejarah AI"), 0,
            "Inti persoalannya adalah tanggung jawab atas kesalahan AI."),
        PracticeQuestion(JlptLevel.N1, QuestionCategory.MEMBACA,
            "Bacaan: 「伝統を守ることと、新しいものを受け入れることは対立するものではない。伝統は、変化の中でこそ生き続ける。」Apa pesan penulis?",
            listOf("Tradisi dan inovasi tidak bertentangan", "Tradisi harus ditinggalkan", "Inovasi merusak tradisi", "Tradisi tidak boleh berubah"), 0,
            "Pesan penulis: menjaga tradisi dan menerima hal baru tidak bertentangan."),
        PracticeQuestion(JlptLevel.N1, QuestionCategory.MEMBACA,
            "Bacaan: 「本契約において、乙は甲の事前の書面による承諾なく、権利を第三者に譲渡してはならない。」Apa yang dilarang dalam kontrak?",
            listOf("Mengalihkan hak ke pihak ketiga tanpa persetujuan tertulis", "Membaca kontrak", "Menandatangani kontrak", "Meminta persetujuan tertulis"), 0,
            "Dilarang mengalihkan hak tanpa persetujuan tertulis dari pihak A."),
        PracticeQuestion(JlptLevel.N1, QuestionCategory.MEMBACA,
            "Bacaan: 「睡眠不足は集中力の低下と関連していることが、複数の研究で示されている。ただし、個人差も大きい。」Apa kesimpulan penelitian?",
            listOf("Kurang tidur berkaitan dengan turunnya konsentrasi, dengan perbedaan individu", "Semua orang yang kurang tidur pasti gagal", "Tidur tidak berpengaruh pada konsentrasi", "Penelitian membuktikan tidur 8 jam wajib"), 0,
            "Kesimpulannya: ada kaitan, tetapi perbedaan individu juga besar.")
    )
)

// ---------------------------------------------------------------------------
// MENDENGARKAN — 3 soal asli per level. audioText dibacakan lewat TTS Jepang.
// ---------------------------------------------------------------------------

val listeningQuestions: Map<JlptLevel, List<PracticeQuestion>> = mapOf(
    JlptLevel.N5 to listOf(
        PracticeQuestion(JlptLevel.N5, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Di mana toilet?", "Di mana stasiun?", "Jam berapa sekarang?", "Apa ini?"), 0,
            "Kalimat yang dibacakan: 「すみません、トイレはどこですか。」= Permisi, di mana toilet?",
            audioText = "すみません、トイレはどこですか。"),
        PracticeQuestion(JlptLevel.N5, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Besok saya tidak pergi ke sekolah.", "Besok saya pergi ke sekolah.", "Kemarin saya pergi ke sekolah.", "Hari ini saya pergi ke sekolah."), 0,
            "Kalimat yang dibacakan: 「明日、学校に行きません。」= Besok saya tidak pergi ke sekolah.",
            audioText = "明日、学校に行きません。"),
        PracticeQuestion(JlptLevel.N5, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Buku ini 1.000 yen.", "Buku ini 100 yen.", "Buku ini 10.000 yen.", "Buku ini gratis."), 0,
            "Kalimat yang dibacakan: 「この本は千円です。」= Buku ini 1.000 yen.",
            audioText = "この本は千円です。")
    ),
    JlptLevel.N4 to listOf(
        PracticeQuestion(JlptLevel.N4, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Saya mau pesan ramen.", "Saya mau pesan sushi.", "Saya sudah makan ramen.", "Saya tidak suka ramen."), 0,
            "Kalimat yang dibacakan: 「ラーメンをお願いします。」= Saya mau pesan ramen.",
            audioText = "ラーメンをお願いします。"),
        PracticeQuestion(JlptLevel.N4, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Kereta terlambat 10 menit.", "Kereta datang tepat waktu.", "Kereta dibatalkan.", "Kereta berangkat 10 menit lagi."), 0,
            "Kalimat yang dibacakan: 「電車は十分遅れています。」= Kereta terlambat 10 menit.",
            audioText = "電車は十分遅れています。"),
        PracticeQuestion(JlptLevel.N4, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Besok akan hujan, bawa payung.", "Besok cerah, tidak perlu payung.", "Hari ini hujan.", "Kemarin hujan."), 0,
            "Kalimat yang dibacakan: 「明日は雨ですから、かさを持ってください。」= Besok hujan, jadi bawa payung.",
            audioText = "明日は雨ですから、かさを持ってください。")
    ),
    JlptLevel.N3 to listOf(
        PracticeQuestion(JlptLevel.N3, QuestionCategory.MENDENGARKAN,
            "Dengarkan pesan teleponnya, lalu pilih arti yang benar.", listOf("Rapat besok pindah ke pukul 14.00.", "Rapat besok dibatalkan.", "Rapat hari ini pindah ke pukul 14.00.", "Rapat besok tetap pukul 10.00."), 0,
            "Pesan yang dibacakan: 「明日の会議は午後二時に変更になりました。」= Rapat besok diubah ke pukul 14.00.",
            audioText = "明日の会議は午後二時に変更になりました。"),
        PracticeQuestion(JlptLevel.N3, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Saya sudah mencoba, tapi tidak bisa.", "Saya belum mencoba.", "Saya pasti bisa.", "Saya tidak mau mencoba."), 0,
            "Kalimat yang dibacakan: 「やってみましたが、できませんでした。」= Saya sudah mencoba, tapi tidak bisa.",
            audioText = "やってみましたが、できませんでした。"),
        PracticeQuestion(JlptLevel.N3, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Tolong hubungi saya setelah sampai.", "Jangan hubungi saya.", "Saya sudah sampai.", "Saya tidak akan pergi."), 0,
            "Kalimat yang dibacakan: 「着いたら、連絡してください。」= Setelah sampai, tolong hubungi saya.",
            audioText = "着いたら、連絡してください。")
    ),
    JlptLevel.N2 to listOf(
        PracticeQuestion(JlptLevel.N2, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Kami akan mempertimbangkan usulan itu.", "Kami menolak usulan itu.", "Usulan itu sudah disetujui.", "Usulan itu belum dibaca."), 0,
            "Kalimat yang dibacakan: 「ご提案については検討させていただきます。」= Kami akan mempertimbangkan usulan itu.",
            audioText = "ご提案については検討させていただきます。"),
        PracticeQuestion(JlptLevel.N2, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Penjualan meningkat karena penjualan online.", "Penjualan menurun karena penjualan online.", "Penjualan tidak berubah.", "Penjualan online dihentikan."), 0,
            "Kalimat yang dibacakan: 「オンライン販売の拡大により、売上が増加しました。」= Penjualan meningkat karena perluasan penjualan online.",
            audioText = "オンライン販売の拡大により、売上が増加しました。"),
        PracticeQuestion(JlptLevel.N2, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Saya sulit menjawab pertanyaan itu sekarang.", "Saya bisa menjawab dengan mudah.", "Saya sudah menjawabnya.", "Saya tidak mendengar pertanyaannya."), 0,
            "Kalimat yang dibacakan: 「その質問には今はお答えしかねます。」= Saya sulit menjawab pertanyaan itu sekarang.",
            audioText = "その質問には今はお答えしかねます。")
    ),
    JlptLevel.N1 to listOf(
        PracticeQuestion(JlptLevel.N1, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Mengingat keadaan, kami terpaksa membatalkannya.", "Kami membatalkannya dengan senang hati.", "Kami tidak jadi membatalkannya.", "Pembatalan ditunda."), 0,
            "Kalimat yang dibacakan: 「諸般の事情により、中止を余儀なくされました。」= Mengingat berbagai keadaan, kami terpaksa membatalkannya.",
            audioText = "諸般の事情により、中止を余儀なくされました。"),
        PracticeQuestion(JlptLevel.N1, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Budaya yang khas Jepang itu.", "Budaya yang umum di mana-mana.", "Budaya yang sudah punah.", "Budaya dari luar negeri."), 0,
            "Kalimat yang dibacakan: 「日本ならではの文化です。」= Budaya yang khas Jepang.",
            audioText = "日本ならではの文化です。"),
        PracticeQuestion(JlptLevel.N1, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Meskipun meminta maaf sekarang, sudah terlambat.", "Meminta maaf sekarang masih sempat.", "Tidak perlu meminta maaf.", "Maaf sudah diterima."), 0,
            "Kalimat yang dibacakan: 「今さら謝ったところで遅いです。」= Meskipun meminta maaf sekarang, sudah terlambat.",
            audioText = "今さら謝ったところで遅いです。")
    )
)
