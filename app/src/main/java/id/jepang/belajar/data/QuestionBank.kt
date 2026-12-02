package id.jepang.belajar.data

/**
 * Bank soal latihan gaya JLPT — ORIGINAL, dibuat sendiri untuk aplikasi ini.
 * Bukan salinan soal ujian resmi. Format dan tingkat kesulitan mengikuti
 * JLPT terbaru, dengan kosakata dan situasi sehari-hari yang relevan
 * sekarang (belanja online, ponsel, kerja remote, dll).
 *
 * Per level: 50 soal = Kosakata 12 + Kanji 10 + Tata Bahasa 10 + Membaca 10
 * + Mendengarkan 8. Total 250 soal (N5–N1).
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
    return vocab.shuffled().take(12).map { v ->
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
    return kanji.shuffled().take(10).map { k ->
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
    return grammar.shuffled().take(10).map { g ->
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
// MEMBACA — 10 bacaan asli per level, situasi modern.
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
            "Disebutkan ayah, ibu, adik perempuan, dan saya = 4 orang."),
        PracticeQuestion(JlptLevel.N5, QuestionCategory.MEMBACA,
            "Bacaan: 「田中さんは毎日八時に起きます。朝ごはんを食べます。それから学校に行きます。」田中さんは朝ごはんの後、何をしますか。",
            listOf("学校に行く", "もう一度寝る", "家に帰る", "買い物に行く"), 0,
            "「それから学校に行きます」= lalu pergi ke sekolah."),
        PracticeQuestion(JlptLevel.N5, QuestionCategory.MEMBACA,
            "Bacaan: 「佐藤さんは犬が好きです。犬の名前はポチです。ポチは白いです。」ポチは何色ですか。",
            listOf("白い", "黒い", "茶色い", "黄色い"), 0,
            "「ポチは白いです」= Pochi berwarna putih."),
        PracticeQuestion(JlptLevel.N5, QuestionCategory.MEMBACA,
            "Bacaan: 「今日は土曜日です。図書館は休みです。日曜日も休みです。」図書館はいつ休みですか。",
            listOf("土曜日と日曜日", "月曜日と火曜日", "土曜日だけ", "日曜日だけ"), 0,
            "Disebutkan Sabtu libur, dan Minggu juga libur."),
        PracticeQuestion(JlptLevel.N5, QuestionCategory.MEMBACA,
            "Bacaan: 「りんごが三つあります。みかんが二つあります。全部でいくつですか。」くだものは全部でいくつですか。",
            listOf("五つ", "三つ", "二つ", "六つ"), 0,
            "りんご三つとみかん二つで、全部で五つです。"),
        PracticeQuestion(JlptLevel.N5, QuestionCategory.MEMBACA,
            "Bacaan: 「駅の前に新しい店があります。その店は九時に開きます。」その店は何時に開きますか。",
            listOf("九時", "八時", "十時", "七時"), 0,
            "「九時に開きます」= buka pukul 9.")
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
            "「駅の近く」= dekat stasiun."),
        PracticeQuestion(JlptLevel.N4, QuestionCategory.MEMBACA,
            "Bacaan: 「先週、家族で海に行きました。天気はよくて、海で泳ぎました。とても楽しかったです。」彼らは海で何をしましたか。",
            listOf("泳いだ", "寝た", "本を読んだ", "買い物をした"), 0,
            "「海で泳ぎました」= berenang di laut."),
        PracticeQuestion(JlptLevel.N4, QuestionCategory.MEMBACA,
            "Bacaan: 「鈴木さんは毎週日曜日にテニスをします。友達と公園で練習します。来月、大会があります。」大会はいつありますか。",
            listOf("来月", "来週", "昨日", "来年"), 0,
            "「来月、大会があります」= bulan depan ada pertandingan."),
        PracticeQuestion(JlptLevel.N4, QuestionCategory.MEMBACA,
            "Bacaan: 「この映画は二時間です。午後三時から始まります。」映画は何時に終わりますか。",
            listOf("午後五時", "午後三時", "午後四時", "午後六時"), 0,
            "Mulai pukul 15.00, durasi 2 jam, jadi selesai pukul 17.00."),
        PracticeQuestion(JlptLevel.N4, QuestionCategory.MEMBACA,
            "Bacaan: 「山田さんは風邪をひきました。今日は会社を休みます。明日、病院に行きます。」山田さんはいつ病院に行きますか。",
            listOf("明日", "今日", "昨日", "来週"), 0,
            "「明日、病院に行きます」= besok pergi ke rumah sakit."),
        PracticeQuestion(JlptLevel.N4, QuestionCategory.MEMBACA,
            "Bacaan: 「新しいカフェが駅の近くにできました。コーヒーは三百円です。ケーキもおいしいそうです。」コーヒーはいくらですか。",
            listOf("三百円", "二百円", "五百円", "百円"), 0,
            "「コーヒーは三百円です」= kopi 300 yen.")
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
            "Penulis berpendapat: pakai sedikit demi sedikit setiap hari."),
        PracticeQuestion(JlptLevel.N3, QuestionCategory.MEMBACA,
            "Bacaan: 「最近、オンラインで買い物をする人が増えています。家にいながら注文できて便利ですが、商品を手に取って確かめられないという問題もあります。」オンラインショッピングの問題は何ですか。",
            listOf("商品を手に取って確かめられない", "値段がいつも高い", "配達がいつも遅い", "支払いができない"), 0,
            "Masalahnya: tidak bisa memeriksa barang secara langsung."),
        PracticeQuestion(JlptLevel.N3, QuestionCategory.MEMBACA,
            "Bacaan: 「日本の学校では、給食の時間に子どもたちが自分で配膳をします。これは、協力を学ぶためだと言われています。」子どもたちが自分で配膳をするのはなぜですか。",
            listOf("協力を学ぶため", "先生がいないから", "食べ物が少ないから", "お金を節約するため"), 0,
            "Tujuannya adalah belajar bekerja sama."),
        PracticeQuestion(JlptLevel.N3, QuestionCategory.MEMBACA,
            "Bacaan: 「明日の遠足は雨の場合は中止です。行く場合は、午前八時に学校に集まってください。」遠足に行く場合、何時にどこに集まりますか。",
            listOf("午前八時に学校", "午前九時に駅", "午前八時に家", "午前十時に学校"), 0,
            "Jika jadi berangkat, berkumpul pukul 08.00 di sekolah."),
        PracticeQuestion(JlptLevel.N3, QuestionCategory.MEMBACA,
            "Bacaan: 「このアプリは無料ですが、特別な機能を使うには月額五百円が必要です。」特別な機能を使うにはいくらかかりますか。",
            listOf("月額五百円", "無料", "月額五千円", "月額百円"), 0,
            "Fitur khusus memerlukan biaya 500 yen per bulan."),
        PracticeQuestion(JlptLevel.N3, QuestionCategory.MEMBACA,
            "Bacaan: 「引っ越しのとき、近所の人にあいさつをするのが日本の習慣です。簡単なお菓子を持っていく人も多いです。」日本では、引っ越しのとき何をしますか。",
            listOf("近所の人にあいさつをし、簡単なお菓子を持っていくことが多い", "近所の人と話さない", "夜にこっそり引っ越す", "近所の人にお金をあげる"), 0,
            "Kebiasaannya: menyapa tetangga, sering membawa kue sederhana.")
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
            "Masalahnya: sebagian lansia hanya bisa memakai uang tunai."),
        PracticeQuestion(JlptLevel.N2, QuestionCategory.MEMBACA,
            "Bacaan: 「リモートワークの普及により、地方に住みながら都市部の企業で働く人が増えている。地元経済への好影響が期待される一方、通信環境の整備が課題となっている。」何が課題となっていますか。",
            listOf("通信環境の整備", "人手不足", "家賃の高さ", "交通渋滞"), 0,
            "Tantangannya adalah penataan lingkungan komunikasi."),
        PracticeQuestion(JlptLevel.N2, QuestionCategory.MEMBACA,
            "Bacaan: 「食品ロスを減らすため、賞味期限が近い商品を割引する店が増えている。消費者にとっても、店にとっても利益がある取り組みだ。」店が割引をするのはなぜですか。",
            listOf("食品ロスを減らすためで、消費者にも店にも利益がある", "商品が壊れているから", "店が閉まるから", "政府に強制されたから"), 0,
            "Tujuannya mengurangi food loss, menguntungkan toko dan konsumen."),
        PracticeQuestion(JlptLevel.N2, QuestionCategory.MEMBACA,
            "Bacaan: 「会議では、反対意見が出ることを恐れてはいけない。異なる視点こそが、より良い結論につながると筆者は述べている。」筆者によると、会議で大切なのは何ですか。",
            listOf("異なる視点がより良い結論につながること", "全員が賛成すること", "会議を短くすること", "反対意見を避けること"), 0,
            "Menurut penulis, sudut pandang yang berbeda justru mengarah ke kesimpulan yang lebih baik."),
        PracticeQuestion(JlptLevel.N2, QuestionCategory.MEMBACA,
            "Bacaan: 「本調査では、睡眠時間が6時間未満の人は、7時間以上の人に比べて、集中力の低下を訴える割合が高かった。」調査の結果は何でしたか。",
            listOf("睡眠6時間未満の人は集中力の低下を訴える割合が高かった", "長く寝る人ほど疲れやすい", "違いはなかった", "全員が7時間寝ていた"), 0,
            "Hasilnya: orang yang tidur kurang dari 6 jam lebih banyak mengeluh turunnya konsentrasi."),
        PracticeQuestion(JlptLevel.N2, QuestionCategory.MEMBACA,
            "Bacaan: 「この地域では、高齢化が進み、バスの利用者が減っている。そのため、来月から本数が減ることになった。」来月からバスの本数が減るのはなぜですか。",
            listOf("高齢化でバスの利用者が減ったから", "バスが壊れたから", "運転手がストライキをしたから", "道路が閉鎖されたから"), 0,
            "Karena pengguna bus berkurang seiring penuaan penduduk.")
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
            "Kesimpulannya: ada kaitan, tetapi perbedaan individu juga besar."),
        PracticeQuestion(JlptLevel.N1, QuestionCategory.MEMBACA,
            "Bacaan: 「デジタル化が進むほど、情報へのアクセスは容易になる。しかし、情報の真偽を見極める力、いわゆるメディアリテラシーの重要性もまた高まっている。」デジタル化とともに何がますます重要になっていますか。",
            listOf("情報の真偽を見極める力（メディアリテラシー）", "インターネットの速度", "機器の数", "データの値段"), 0,
            "Yang makin penting adalah kemampuan menilai benar-tidaknya informasi, yaitu literasi media."),
        PracticeQuestion(JlptLevel.N1, QuestionCategory.MEMBACA,
            "Bacaan: 「企業が社会的責任を果たすことは、もはや美徳ではなく、存続の条件である。消費者は、企業の姿勢を厳しく見ている。」筆者によると、企業の社会的責任は今や何ですか。",
            listOf("存続の条件であり、美徳だけではない", "無視できる選択肢", "不要な負担", "単なる法的義務"), 0,
            "Menurut teks, CSR kini adalah syarat untuk bertahan, bukan sekadar kebajikan."),
        PracticeQuestion(JlptLevel.N1, QuestionCategory.MEMBACA,
            "Bacaan: 「本論文は、従来の説に疑問を投げかけるものである。ただし、データの不足を認めており、結論は暫定的なものにとどまる。」筆者は結論をどう位置づけていますか。",
            listOf("データ不足のため暫定的なもの", "確定的で最終的なもの", "先行研究をすべて否定するもの", "データにまったく裏づけられないもの"), 0,
            "Penulis mengakui kekurangan data, sehingga kesimpulannya bersifat sementara."),
        PracticeQuestion(JlptLevel.N1, QuestionCategory.MEMBACA,
            "Bacaan: 「人口減少が進むなか、自治体間の競争は激しさを増している。移住者を呼び込むため、各自治体は独自の支援策を打ち出している。」自治体は移住者を呼び込むために何をしていますか。",
            listOf("独自の支援策を打ち出している", "公共サービスを閉鎖している", "税金を上げている", "移住者を制限している"), 0,
            "Setiap pemerintah daerah menawarkan program dukungan khas masing-masing."),
        PracticeQuestion(JlptLevel.N1, QuestionCategory.MEMBACA,
            "Bacaan: 「翻訳は、単なる言葉の置き換えではない。文化の背景を理解し、読み手に伝わる表現を選ぶ作業である。」筆者によると、翻訳とは何ですか。",
            listOf("文化の背景を理解し、読み手に伝わる表現を選ぶ作業", "単に言葉を置き換えること", "機械だけでできる作業", "原文をそのまま写すこと"), 0,
            "Terjemahan adalah pekerjaan memahami latar budaya dan memilih ungkapan yang sampai ke pembaca.")
    )
)

// ---------------------------------------------------------------------------
// MENDENGARKAN — 8 soal asli per level. audioText dibacakan lewat TTS Jepang.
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
            audioText = "この本は千円です。"),
        PracticeQuestion(JlptLevel.N5, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Hari ini panas ya.", "Hari ini dingin ya.", "Hari ini hujan ya.", "Hari ini berangin ya."), 0,
            "Kalimat yang dibacakan: 「今日は暑いですね。」= Hari ini panas ya.",
            audioText = "今日は暑いですね。"),
        PracticeQuestion(JlptLevel.N5, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Permisi, di mana stasiun?", "Permisi, di mana toilet?", "Permisi, di mana sekolah?", "Permisi, di mana toko?"), 0,
            "Kalimat yang dibacakan: 「すみません、駅はどこですか。」= Permisi, di mana stasiun?",
            audioText = "すみません、駅はどこですか。"),
        PracticeQuestion(JlptLevel.N5, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Setiap pagi saya makan roti.", "Setiap pagi saya makan nasi.", "Setiap malam saya makan roti.", "Setiap pagi saya minum susu."), 0,
            "Kalimat yang dibacakan: 「私は毎朝パンを食べます。」= Setiap pagi saya makan roti.",
            audioText = "私は毎朝パンを食べます。"),
        PracticeQuestion(JlptLevel.N5, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Pena ini 500 yen.", "Pena ini 100 yen.", "Pena ini 1.000 yen.", "Pena ini 50 yen."), 0,
            "Kalimat yang dibacakan: 「このペンは五百円です。」= Pena ini 500 yen.",
            audioText = "このペンは五百円です。"),
        PracticeQuestion(JlptLevel.N5, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Permisi, tolong katakan sekali lagi.", "Permisi, tolong tulis.", "Permisi, tolong diam.", "Permisi, tolong datang lagi besok."), 0,
            "Kalimat yang dibacakan: 「すみません、もう一度言ってください。」= Permisi, tolong katakan sekali lagi.",
            audioText = "すみません、もう一度言ってください。")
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
            audioText = "明日は雨ですから、かさを持ってください。"),
        PracticeQuestion(JlptLevel.N4, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Permisi, tolong bicara sedikit lebih pelan.", "Permisi, tolong bicara lebih cepat.", "Permisi, tolong bicara lebih keras.", "Permisi, jangan bicara."), 0,
            "Kalimat yang dibacakan: 「すみません、もう少しゆっくり話してください。」= Permisi, tolong bicara sedikit lebih pelan.",
            audioText = "すみません、もう少しゆっくり話してください。"),
        PracticeQuestion(JlptLevel.N4, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Kereta terlambat 30 menit.", "Kereta terlambat 10 menit.", "Kereta datang tepat waktu.", "Kereta dibatalkan."), 0,
            "Kalimat yang dibacakan: 「電車は三十分遅れています。」= Kereta terlambat 30 menit.",
            audioText = "電車は三十分遅れています。"),
        PracticeQuestion(JlptLevel.N4, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Besok mungkin hujan.", "Besok pasti hujan.", "Besok pasti cerah.", "Kemarin hujan."), 0,
            "Kalimat yang dibacakan: 「明日、雨が降るかもしれません。」= Besok mungkin hujan.",
            audioText = "明日、雨が降るかもしれません。"),
        PracticeQuestion(JlptLevel.N4, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Tas ini berat ya.", "Tas ini ringan ya.", "Tas ini mahal ya.", "Tas ini murah ya."), 0,
            "Kalimat yang dibacakan: 「このかばんは重いですね。」= Tas ini berat ya.",
            audioText = "このかばんは重いですね。"),
        PracticeQuestion(JlptLevel.N4, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Hobi saya memotret.", "Hobi saya bernyanyi.", "Hobi saya memasak.", "Hobi saya berenang."), 0,
            "Kalimat yang dibacakan: 「私の趣味は写真を撮ることです。」= Hobi saya memotret.",
            audioText = "私の趣味は写真を撮ることです。")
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
            audioText = "着いたら、連絡してください。"),
        PracticeQuestion(JlptLevel.N3, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Sebentar lagi sampai di stasiun.", "Baru saja berangkat dari stasiun.", "Sudah melewati stasiun.", "Stasiun masih jauh."), 0,
            "Kalimat yang dibacakan: 「もう少しで駅に着きます。」= Sebentar lagi sampai di stasiun.",
            audioText = "もう少しで駅に着きます。"),
        PracticeQuestion(JlptLevel.N3, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Buku ini terlalu sulit, saya baru membaca setengahnya.", "Buku ini mudah, saya sudah selesai membacanya.", "Buku ini membosankan.", "Saya belum membeli buku ini."), 0,
            "Kalimat yang dibacakan: 「この本は難しすぎて、まだ半分しか読んでいません。」= Buku ini terlalu sulit, saya baru membaca setengahnya.",
            audioText = "この本は難しすぎて、まだ半分しか読んでいません。"),
        PracticeQuestion(JlptLevel.N3, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Tolong serahkan dokumen ini paling lambat besok pagi.", "Tolong serahkan dokumen ini minggu depan.", "Dokumen ini sudah diserahkan.", "Jangan serahkan dokumen ini."), 0,
            "Kalimat yang dibacakan: 「明日の朝までにこの書類を出してください。」= Tolong serahkan dokumen ini paling lambat besok pagi.",
            audioText = "明日の朝までにこの書類を出してください。"),
        PracticeQuestion(JlptLevel.N3, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Akhir-akhir ini mata saya lelah, jadi saya mengurangi waktu memakai komputer.", "Mata saya sehat, saya memakai komputer lebih lama.", "Saya berhenti memakai komputer.", "Saya membeli komputer baru."), 0,
            "Kalimat yang dibacakan: 「最近、目が疲れるので、パソコンを使う時間を減らしています。」= Akhir-akhir ini mata saya lelah, jadi saya mengurangi waktu memakai komputer.",
            audioText = "最近、目が疲れるので、パソコンを使う時間を減らしています。"),
        PracticeQuestion(JlptLevel.N3, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Lurus di jalan ini, kantor pos ada di sebelah kanan.", "Lurus di jalan ini, kantor pos ada di sebelah kiri.", "Belok kiri, ada kantor pos.", "Kantor pos ada di belakang."), 0,
            "Kalimat yang dibacakan: 「この道をまっすぐ行くと、右側に郵便局があります。」= Lurus di jalan ini, kantor pos ada di sebelah kanan.",
            audioText = "この道をまっすぐ行くと、右側に郵便局があります。")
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
            audioText = "その質問には今はお答えしかねます。"),
        PracticeQuestion(JlptLevel.N2, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Maaf merepotkan, bisakah menghubungi saya sekali lagi?", "Jangan hubungi saya lagi.", "Saya akan menghubungi Anda besok pagi.", "Tidak perlu menghubungi saya."), 0,
            "Kalimat yang dibacakan: 「お手数ですが、もう一度ご連絡いただけますか。」= Maaf merepotkan, bisakah menghubungi saya sekali lagi?",
            audioText = "お手数ですが、もう一度ご連絡いただけますか。"),
        PracticeQuestion(JlptLevel.N2, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Saya akan menyiapkan materi sebelum rapat minggu depan.", "Saya sudah menyiapkan materi untuk rapat kemarin.", "Rapat minggu depan dibatalkan.", "Saya tidak akan menyiapkan materi."), 0,
            "Kalimat yang dibacakan: 「来週の会議までに資料を準備しておきます。」= Saya akan menyiapkan materi sebelum rapat minggu depan.",
            audioText = "来週の会議までに資料を準備しておきます。"),
        PracticeQuestion(JlptLevel.N2, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Produk ini masih tahap prototipe, diperkirakan dirilis tahun depan.", "Produk ini sudah dijual.", "Produk ini gagal dibuat.", "Produk ini dirilis bulan ini."), 0,
            "Kalimat yang dibacakan: 「この製品はまだ試作段階で、発売は来年になる見込みです。」= Produk ini masih tahap prototipe, diperkirakan dirilis tahun depan.",
            audioText = "この製品はまだ試作段階で、発売は来年になる見込みです。"),
        PracticeQuestion(JlptLevel.N2, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Meskipun cuaca buruk, banyak orang berkumpul.", "Karena cuaca buruk, tidak ada yang datang.", "Cuaca bagus, banyak orang datang.", "Acara dibatalkan karena cuaca."), 0,
            "Kalimat yang dibacakan: 「天気が悪かったにもかかわらず、多くの人が集まりました。」= Meskipun cuaca buruk, banyak orang berkumpul.",
            audioText = "天気が悪かったにもかかわらず、多くの人が集まりました。"),
        PracticeQuestion(JlptLevel.N2, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Jika ada pertanyaan, jangan ragu untuk memberi tahu kami.", "Jangan bertanya.", "Pertanyaan tidak akan dijawab.", "Silakan tanyakan besok."), 0,
            "Kalimat yang dibacakan: 「ご質問がございましたら、遠慮なくお知らせください。」= Jika ada pertanyaan, jangan ragu untuk memberi tahu kami.",
            audioText = "ご質問がございましたら、遠慮なくお知らせください。")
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
            audioText = "今さら謝ったところで遅いです。"),
        PracticeQuestion(JlptLevel.N1, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Soal itu, saya akan menjelaskannya kembali nanti.", "Soal itu sudah saya jelaskan.", "Soal itu tidak perlu dijelaskan.", "Soal itu tidak bisa dijelaskan."), 0,
            "Kalimat yang dibacakan: 「その件については、後ほど改めてご説明申し上げます。」= Soal itu, saya akan menjelaskannya kembali nanti.",
            audioText = "その件については、後ほど改めてご説明申し上げます。"),
        PracticeQuestion(JlptLevel.N1, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Pendapat Anda benar, tetapi karena anggaran, kali ini terpaksa ditunda.", "Pendapat Anda salah.", "Anggaran cukup, jadi akan dilaksanakan.", "Sudah diputuskan untuk dilaksanakan."), 0,
            "Kalimat yang dibacakan: 「おっしゃることはごもっともですが、予算の都合上、今回は見送らざるを得ません。」= Pendapat Anda benar, tetapi karena anggaran, kali ini terpaksa ditunda.",
            audioText = "おっしゃることはごもっともですが、予算の都合上、今回は見送らざるを得ません。"),
        PracticeQuestion(JlptLevel.N1, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Mohon pengertiannya.", "Saya tidak mengerti.", "Tolong jelaskan lagi.", "Saya menolak."), 0,
            "Kalimat yang dibacakan: 「何卒ご理解のほど、よろしくお願い申し上げます。」= Mohon pengertiannya.",
            audioText = "何卒ご理解のほど、よろしくお願い申し上げます。"),
        PracticeQuestion(JlptLevel.N1, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Rencana ini sekilas menarik, tetapi kelayakannya masih diragukan.", "Rencana ini pasti berhasil.", "Rencana ini tidak menarik sama sekali.", "Rencana ini sudah dilaksanakan."), 0,
            "Kalimat yang dibacakan: 「この案は一見すると魅力的だが、実現可能性に疑問が残る。」= Rencana ini sekilas menarik, tetapi kelayakannya masih diragukan.",
            audioText = "この案は一見すると魅力的だが、実現可能性に疑問が残る。"),
        PracticeQuestion(JlptLevel.N1, QuestionCategory.MENDENGARKAN,
            "Dengarkan kalimatnya, lalu pilih arti yang benar.", listOf("Jangan terburu-buru menyimpulkan; perlu berdiskusi lebih lanjut.", "Segera simpulkan sekarang.", "Diskusi sudah cukup.", "Tidak perlu berdiskusi."), 0,
            "Kalimat yang dibacakan: 「結論を急ぐべきではない。もう少し議論を尽くす必要がある。」= Jangan terburu-buru menyimpulkan; perlu berdiskusi lebih lanjut.",
            audioText = "結論を急ぐべきではない。もう少し議論を尽くす必要がある。")
    )
)
