package id.jepang.belajar.data

import kotlin.math.roundToInt

/**
 * Mode "Ujian JFT-Basic" — SIMULASI Japan Foundation Test for Basic
 * Japanese (JFT-Basic), bukan ujian resmi.
 *
 * JUJUR SOAL SUMBER SOAL — baca sebelum mengubah file ini:
 * - Soal asli JFT-Basic berhak cipta dan TIDAK PERNAH dipublikasikan
 *   bebas; soal asli TIDAK BOLEH disalin ke aplikasi ini.
 * - SEMUA soal di file ini adalah "Simulasi JFT-Basic": soal original
 *   yang dibuat untuk aplikasi ini, mengikuti format, kategori, dan
 *   tingkat kesulitan JFT-Basic. Tidak ada satu pun yang dilabeli sebagai
 *   soal asli / soal contoh resmi / past paper.
 *
 * FORMAT RESMI (sumber: jpf.go.jp/jft-basic — Japan Foundation,
 * dicek 2026-12-03):
 * - CBT (ujian di komputer), SATU jam total 60 menit untuk SEMUA bagian
 *   — TIDAK ada batas waktu per bagian.
 * - Sekitar 50 soal, 4 bagian dengan urutan tetap:
 *   1. 文字と語彙 (Huruf & Kosakata): Word meaning, Word usage,
 *      Kanji reading, Kanji meaning and usage.
 *   2. 会話と表現 (Percakapan & Ekspresi): Grammar, Expression.
 *   3. 聴解 (Menyimak): Comprehending content — percakapan, komunikasi
 *      di toko/tempat umum, pengumuman & instruksi.
 *   4. 読解 (Membaca): Comprehending content (surat/pesan pendek),
 *      Information search (cari info di jadwal/brosur/daftar harga).
 * - Skor resmi 10–250, lulus bila >= 200 (setara A2.2 / setara JLPT N4).
 *   TIDAK ada nilai minimum per bagian (beda dengan JLPT). Sejak
 *   Agustus 2026 hasil resmi juga menyebut band CEFR (A1, A2.1, A2.2).
 * - JFT-Basic diterima sebagai syarat bahasa SSW 1 (pengganti JLPT N4).
 *
 * SKOR SIMULASI (bukan skor resmi): skor resmi memakai penskalaan yang
 * tidak bisa ditiru persis, jadi aplikasi memakai rumus jujur:
 * skor = 10 + (benar / 48 x 240), dibulatkan. Lulus bila skor >= 200
 * (perlu minimal 38 benar dari 48). Layar hasil menulis JELAS bahwa ini
 * perkiraan skala 10–250, BUKAN skor resmi.
 * Band perkiraan: >= 200 -> A2.2; 175–199 -> A2.1; < 175 -> Di bawah A2.1.
 *
 * PERBEDAAN DENGAN UJIAN ASLI (jujur, ditulis di layar):
 * - Soal di aplikasi ini 48 soal (12 per bagian); ujian asli sekitar 50.
 * - Pilihan jawaban: ujian asli sebagian besar memakai 3 pilihan — di
 *   aplikasi ini semua soal memakai 3 pilihan.
 * - Menyimak: di ujian asli sebagian soal TIDAK mencetak pilihan jawaban
 *   (hanya suara) dan TIDAK bisa kembali ke soal sebelumnya. Di aplikasi
 *   ini pilihan tetap ditampilkan dan jawaban masih bisa diubah sebelum
 *   lanjut, supaya bisa belajar dari pembahasan.
 * - Audio menyimak di aplikasi ini adalah narasi TTS satu suara, bukan
 *   audio resmi JFT-Basic (percakapan asli memakai beberapa pembicara).
 */

enum class JftSection(val titleJp: String, val titleId: String) {
    MOJI_GOI("文字と語彙", "Huruf & Kosakata"),
    KAIWA("会話と表現", "Percakapan & Ekspresi"),
    CHOUKAI("聴解", "Menyimak"),
    DOKKAI("読解", "Membaca")
}

data class JftQuestion(
    val section: JftSection,
    /** Label kategori resmi, mis. "Bacaan kanji". Ditampilkan di layar. */
    val typeLabel: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    /** Teks yang dibacakan TTS untuk soal menyimak; null untuk soal lain. */
    val audioText: String? = null
)

val JFT_TOTAL_MINUTES = 60
val JFT_PASS_SCORE = 200
val JFT_QUESTIONS_PER_SECTION = 12

/** Skor simulasi skala 10–250. BUKAN skor resmi JFT-Basic. */
fun jftScaledScore(correct: Int): Int =
    (10 + correct.toDouble() / jftQuestions.size * 240).roundToInt()

/** Band CEFR perkiraan dari skor simulasi. */
fun jftBand(score: Int): String = when {
    score >= 200 -> "A2.2"
    score >= 175 -> "A2.1"
    else -> "Di bawah A2.1"
}

/** Acak urutan pilihan jawaban dan sesuaikan correctIndex. */
fun jftShuffled(q: JftQuestion): JftQuestion {
    val paired = q.options.mapIndexed { i, text -> text to (i == q.correctIndex) }
    val shuffled = paired.shuffled()
    return q.copy(
        options = shuffled.map { it.first },
        correctIndex = shuffled.indexOfFirst { it.second }
    )
}

private fun q(
    section: JftSection,
    typeLabel: String,
    question: String,
    options: List<String>,
    correctIndex: Int,
    explanation: String,
    audioText: String? = null
): JftQuestion = JftQuestion(section, typeLabel, question, options, correctIndex, explanation, audioText)

// ---------------------------------------------------------------------------
// BAGIAN 1 — 文字と語彙 (Huruf & Kosakata): 12 soal
// Word meaning 3 + Word usage 3 + Kanji reading 3 + Kanji meaning & usage 3
// ---------------------------------------------------------------------------
private val jftMojiGoi: List<JftQuestion> = listOf(
    // --- Word meaning (arti kata) ---
    q(JftSection.MOJI_GOI, "Arti kata",
        "「あの人（ひと）はとても親切（しんせつ）です。」\n下線部（かせんぶ）の「親切」の意味（いみ）はどれですか。",
        listOf("やさしい", "きびしい", "うるさい"), 0,
        "「親切」 artinya baik hati, suka menolong — sama dengan 「やさしい」. 「きびしい」= tegas/keras, 「うるさい」= berisik."),
    q(JftSection.MOJI_GOI, "Arti kata",
        "「このかばんはとても便利（べんり）です。」\n「便利」の意味はどれですか。",
        listOf("役（やく）に立（た）つ", "高（たか）い", "重（おも）い"), 0,
        "「便利」= praktis / berguna — sama dengan 「役に立つ」. 「高い」= mahal/tinggi, 「重い」= berat."),
    q(JftSection.MOJI_GOI, "Arti kata",
        "「毎日（まいにち）、忙（いそが）しいです。」\n「忙しい」の意味はどれですか。",
        listOf("時間（じかん）がない", "時間（じかん）がたくさんある", "とても元気（げんき）だ"), 0,
        "「忙しい」= sibuk, tidak punya waktu luang. Lawannya: 「ひま」 (senggang)."),
    // --- Word usage (pemakaian kata) ---
    q(JftSection.MOJI_GOI, "Pemakaian kata",
        "「貸（か）す」を正（ただ）しく使（つか）っている文（ぶん）はどれですか。",
        listOf("本（ほん）を友（とも）だちに貸（か）しました。", "友（とも）だちから本（ほん）を貸（か）しました。", "図書館（としょかん）で本（ほん）を貸（か）しました。"), 0,
        "「貸す」= meminjamkan (memberi pinjaman). Menerima pinjaman adalah 「借りる」: 友だちから本を借りました。"),
    q(JftSection.MOJI_GOI, "Pemakaian kata",
        "「約束（やくそく）」を正（ただ）しく使（つか）っている文（ぶん）はどれですか。",
        listOf("友（とも）だちと映画（えいが）を見（み）る約束（やくそく）をしました。", "電車（でんしゃ）の約束（やくそく）をしました。", "約束（やくそく）を食（た）べました。"), 0,
        "「約束」= janji; janji dibuat (約束をする) dengan seseorang. Janji tidak bisa dibuat dengan kereta atau dimakan."),
    q(JftSection.MOJI_GOI, "Pemakaian kata",
        "「間（ま）に合（あ）う」を正（ただ）しく使（つか）っている文（ぶん）はどれですか。",
        listOf("急（いそ）いで、電車（でんしゃ）に間（ま）に合（あ）いました。", "宿題（しゅくだい）に間（ま）に合（あ）いました。", "友（とも）だちに間（ま）に合（あ）いました。"), 0,
        "「間に合う」= keburu / tepat waktu — untuk kereta, tenggat, atau acara. Bukan untuk orang atau PR."),
    // --- Kanji reading (bacaan kanji) ---
    q(JftSection.MOJI_GOI, "Bacaan kanji",
        "「駅（えき）の前（まえ）で友（とも）だちを待（ま）ちました。」\n下線部（かせんぶ）の「待（ま）ちました」の読（よ）み方（かた）はどれですか。",
        listOf("まちました", "もちました", "たちました"), 0,
        "「待つ」 dibaca 「まつ」: 待（ま）ちました = まちました. 「持つ」= もつ, 「立つ」= たつ — hati-hati, mirip bentuknya."),
    q(JftSection.MOJI_GOI, "Bacaan kanji",
        "「明日（あした）、新（あたら）しい仕事（しごと）が始（はじ）まります。」\n下線部（かせんぶ）の「始（はじ）まります」の読（よ）み方（かた）はどれですか。",
        listOf("はじまります", "はじめます", "はしります"), 0,
        "「始まる」 dibaca 「はじまる」. 「始める」 (はじめる) artinya memulai sesuatu (transitif), 「走る」 (はしる) artinya berlari."),
    q(JftSection.MOJI_GOI, "Bacaan kanji",
        "「この道（みち）をまっすぐ行（い）ってください。」\n下線部（かせんぶ）の「行（い）って」の読（よ）み方（かた）はどれですか。",
        listOf("いって", "おこなって", "ゆって"), 0,
        "「行く」 dibaca 「いく」: 行（い）って = いって. 「行う」 (おこなう) artinya melaksanakan, bentuk -te-nya 「行って」 juga tapi bacanya 「おこなって」 — di kalimat arah jalan, yang benar 「いって」."),
    // --- Kanji meaning and usage (arti & pemakaian kanji) ---
    q(JftSection.MOJI_GOI, "Arti & pemakaian kanji",
        "「きのう、あたらしい くつを かいました。」\n下線部（かせんぶ）の「あたらしい」を漢字（かんじ）で書（か）くとどれですか。",
        listOf("新（あたら）しい", "古（ふる）い", "安（やす）い"), 0,
        "「あたらしい」= baru → 新しい. 「古い」= lama/bekas, 「安い」= murah."),
    q(JftSection.MOJI_GOI, "Arti & pemakaian kanji",
        "「この へやは あかるいです。」\n下線部（かせんぶ）の「あかるい」を漢字（かんじ）で書（か）くとどれですか。",
        listOf("明（あか）るい", "暗（くら）い", "赤（あか）い"), 0,
        "「あかるい」= terang → 明るい. Lawannya 「暗い」 (くらい = gelap). 「赤い」= merah."),
    q(JftSection.MOJI_GOI, "Arti & pemakaian kanji",
        "「やすみの日（ひ）に、ともだちと あそびます。」\n下線部（かせんぶ）の「あそびます」を漢字（かんじ）で書（か）くとどれですか。",
        listOf("遊（あそ）びます", "働（はたら）きます", "休（やす）みます"), 0,
        "「あそぶ」= bermain → 遊ぶ. 「働く」= bekerja, 「休む」= beristirahat — ketiganya beda arti.")
)

// ---------------------------------------------------------------------------
// BAGIAN 2 — 会話と表現 (Percakapan & Ekspresi): 12 soal
// Grammar 6 + Expression 6
// ---------------------------------------------------------------------------
private val jftKaiwa: List<JftQuestion> = listOf(
    // --- Grammar (tata bahasa) ---
    q(JftSection.KAIWA, "Tata bahasa",
        "わたしは 毎朝（まいあさ） 6時（じ）に（　　）。",
        listOf("起（お）きます", "起（お）きました", "起（お）きませんでした"), 0,
        "Kebiasaan setiap hari memakai bentuk sekarang: 「起きます」. Bentuk lampau dipakai untuk kejadian yang sudah selesai."),
    q(JftSection.KAIWA, "Tata bahasa",
        "すみません、ここで しゃしんを（　　）もいいですか。",
        listOf("とって", "とります", "とった"), 0,
        "Meminta izin memakai pola ～てもいいですか, jadi kata kerja harus bentuk -te: 「とって」."),
    q(JftSection.KAIWA, "Tata bahasa",
        "雨（あめ）が ふっている（　　）、出（で）かけました。",
        listOf("のに", "ので", "から"), 0,
        "「のに」= meskipun: meskipun hujan, tetap pergi. 「ので」「から」= karena — artinya berlawanan dengan maksud kalimat."),
    q(JftSection.KAIWA, "Tata bahasa",
        "この りょうりは（　　）おいしいです。",
        listOf("とても", "あまり", "ぜんぜん"), 0,
        "「とても」= sangat (dipakai dengan kalimat positif). 「あまり」「ぜんぜん」 dipakai dengan bentuk negatif."),
    q(JftSection.KAIWA, "Tata bahasa",
        "日本語（にほんご）が 上手（じょうず）に なる（　　）、毎日（まいにち） 練習（れんしゅう）しています。",
        listOf("ように", "ために", "はずに"), 0,
        "「ように」= agar / supaya: berlatih setiap hari agar bahasa Jepang lancar. 「ために」 dipakai untuk tujuan yang sudah pasti, bukan harapan."),
    q(JftSection.KAIWA, "Tata bahasa",
        "かれは びょうき（　　）、会社（かいしゃ）を 休（やす）みました。",
        listOf("なので", "のに", "ために"), 0,
        "「なので」= karena: karena sakit, dia libur kerja. 「のに」= meskipun (artinya terbalik), 「ために」= demi/untuk (tidak cocok di sini)."),
    // --- Expression (ekspresi) ---
    q(JftSection.KAIWA, "Ekspresi",
        "お店（みせ）で 値段（ねだん）を聞（き）きたいです。何（なに）と言（い）いますか。",
        listOf("すみません、いくらですか。", "すみません、どこですか。", "すみません、だれですか。"), 0,
        "Menanyakan harga: 「いくらですか」. 「どこですか」= di mana, 「だれですか」= siapa."),
    q(JftSection.KAIWA, "Ekspresi",
        "歩（ある）いていて、人（ひと）にぶつかってしまいました。何（なに）と言（い）いますか。",
        listOf("すみません。", "おめでとうございます。", "いらっしゃいませ。"), 0,
        "Saat menabrak orang, ucapkan permintaan maaf: 「すみません」. 「おめでとうございます」= selamat (untuk perayaan), 「いらっしゃいませ」= selamat datang (ucapan penjual)."),
    q(JftSection.KAIWA, "Ekspresi",
        "体調（たいちょう）が悪（わる）くて、早（はや）く帰（かえ）りたいです。上司（じょうし）に何（なに）と言（い）いますか。",
        listOf("体調（たいちょう）が悪（わる）いので、早（はや）く帰（かえ）ってもいいですか。", "元気（げんき）がいいので、早（はや）く帰（かえ）ってもいいですか。", "体調（たいちょう）が悪（わる）いので、早（はや）く来（き）てもいいですか。"), 0,
        "Minta izin pulang cepat: sebut alasannya (体調が悪い) + 「～てもいいですか」. Alasan harus cocok (bukan 「元気がいい」), dan tujuannya pulang (帰る), bukan datang (来る)."),
    q(JftSection.KAIWA, "Ekspresi",
        "人（ひと）に「ありがとうございました。」と言（い）われました。何（なに）と返（かえ）しますか。",
        listOf("どういたしまして。", "すみません。", "おつかれさまです。"), 0,
        "Balasan standar untuk terima kasih: 「どういたしまして」 (sama-sama). 「おつかれさまです」 dipakai untuk rekan yang selesai bekerja."),
    q(JftSection.KAIWA, "Ekspresi",
        "レストランで、店員（てんいん）が「いらっしゃいませ。」と言（い）いました。二人（ふたり）で来（き）ました。何（なに）と言（い）いますか。",
        listOf("二人（ふたり）です。", "一人（ひとり）です。", "二（ふた）つです。"), 0,
        "Menyatakan jumlah orang: 「二人です」. 「一人です」= satu orang (salah jumlah), 「二つです」= dua buah (counter untuk benda, bukan orang)."),
    q(JftSection.KAIWA, "Ekspresi",
        "友（とも）だちが「明日（あした）、一緒（いっしょ）に出（で）かけませんか。」と誘（さそ）いました。行（い）けません。何（なに）と言（い）いますか。",
        listOf("すみません、明日（あした）は行（い）けません。", "すみません、明日（あした）は行（い）けます。", "すみません、昨日（きのう）は行（い）けません。"), 0,
        "Menolak ajakan dengan sopan: 「すみません、～は行けません」. 「行けます」 artinya bisa pergi (kebalikan), 「昨日」= kemarin (waktu salah).")
)

// ---------------------------------------------------------------------------
// BAGIAN 3 — 聴解 (Menyimak): 12 soal
// Percakapan 4 + Komunikasi di toko/tempat umum 4 + Pengumuman & instruksi 4
// Audio di aplikasi ini adalah narasi TTS satu suara, bukan audio resmi.
// ---------------------------------------------------------------------------
private val jftChoukai: List<JftQuestion> = listOf(
    // --- Percakapan ---
    q(JftSection.CHOUKAI, "Menyimak — Percakapan",
        "Dengarkan percakapannya, lalu pilih jawaban yang benar.\n「明日、一緒に映画を見に行きませんか。」「いいですね。何時に会いましょうか。」「10時に駅で会いましょう。」\nDua orang itu akan melakukan apa besok?",
        listOf("Menonton film bersama", "Pergi ke stasiun saja", "Makan siang bersama"), 0,
        "Mereka berencana menonton film bersama besok; stasiun jam 10 hanya tempat bertemu, bukan kegiatannya.",
        audioText = "明日、一緒に映画を見に行きませんか。いいですね。何時に会いましょうか。10時に駅で会いましょう。"),
    q(JftSection.CHOUKAI, "Menyimak — Percakapan",
        "Dengarkan percakapannya, lalu pilih jawaban yang benar.\n「すみません、この電車は新宿に行きますか。」「いいえ、この電車は行きません。次の電車に乗ってください。」\nApa yang harus dilakukan penanya?",
        listOf("Naik kereta berikutnya", "Turun di stasiun ini", "Naik kereta ini"), 0,
        "Kereta ini TIDAK pergi ke Shinjuku — penanya disuruh naik kereta berikutnya."",
        audioText = "すみません、この電車は新宿に行きますか。いいえ、この電車は行きません。次の電車に乗ってください。"),
    q(JftSection.CHOUKAI, "Menyimak — Percakapan",
        "Dengarkan percakapannya, lalu pilih jawaban yang benar.\n「田中さん、会議の資料をコピーしておいてください。」「はい、わかりました。何部必要ですか。」「10部お願いします。」\nApa yang diminta kepada Tanaka?",
        listOf("Memfotokopi 10 rangkap materi rapat", "Menulis materi rapat", "Membaca materi rapat"), 0,
        "Yang diminta: fotokopi (コピーする) materi rapat sebanyak 10 rangkap (10部)."",
        audioText = "田中さん、会議の資料をコピーしておいてください。はい、わかりました。何部必要ですか。10部お願いします。"),
    q(JftSection.CHOUKAI, "Menyimak — Percakapan",
        "Dengarkan percakapannya, lalu pilih jawaban yang benar.\n「おはようございます。今日は暑いですね。」「そうですね。午後から雨が降るそうですよ。」\nBagaimana cuaca siang ini menurut percakapan?",
        listOf("Akan hujan", "Akan cerah", "Akan turun salju"), 0,
        "Pembicara kedua berkata: 午後から雨が降るそうです — siang nanti akan hujan."",
        audioText = "おはようございます。今日は暑いですね。そうですね。午後から雨が降るそうですよ。"),
    // --- Komunikasi di toko / tempat umum ---
    q(JftSection.CHOUKAI, "Menyimak — Toko / tempat umum",
        "Dengarkan percakapannya, lalu pilih jawaban yang benar.\n「いらっしゃいませ。何名様ですか。」「二人です。」「こちらへどうぞ。」\nDi mana percakapan ini terjadi dan berapa orang?",
        listOf("Di restoran, dua orang", "Di hotel, dua orang", "Di restoran, satu orang"), 0,
        "「何名様ですか」 dan 「こちらへどうぞ」 adalah sapaan restoran; tamunya dua orang (二人です)."",
        audioText = "いらっしゃいませ。何名様ですか。二人です。こちらへどうぞ。"),
    q(JftSection.CHOUKAI, "Menyimak — Toko / tempat umum",
        "Dengarkan percakapannya, lalu pilih jawaban yang benar.\n「すみません、このシャツ、もう少し小さいサイズはありますか。」「はい、こちらです。試着室はあちらです。」\nApa yang diminta pelanggan?",
        listOf("Ukuran kemeja yang lebih kecil", "Kemeja yang lebih besar", "Ruang ganti yang lebih besar"), 0,
        "Pelanggan meminta ukuran yang lebih kecil (もう少し小さいサイズ). Ruang ganti (試着室) hanya ditunjukkan letaknya."",
        audioText = "すみません、このシャツ、もう少し小さいサイズはありますか。はい、こちらです。試着室はあちらです。"),
    q(JftSection.CHOUKAI, "Menyimak — Toko / tempat umum",
        "Dengarkan percakapannya, lalu pilih jawaban yang benar.\n「お会計は1200円です。」「2000円お預かりします。800円のおつりです。」\nBerapa kembaliannya?",
        listOf("800 yen", "1200 yen", "2000 yen"), 0,
        "Bayar 2000 yen untuk belanja 1200 yen, kembaliannya 800 yen (2000 − 1200)."",
        audioText = "お会計は1200円です。2000円お預かりします。800円のおつりです。"),
    q(JftSection.CHOUKAI, "Menyimak — Toko / tempat umum",
        "Dengarkan percakapannya, lalu pilih jawaban yang benar.\n「すみません、トイレはどこですか。」「2階にあります。エレベーターはあちらです。」\nDi mana toilet?",
        listOf("Di lantai 2", "Di lantai 1", "Di sebelah lift"), 0,
        "Toilet ada di lantai 2 (2階にあります). Lift hanya ditunjukkan letaknya, bukan lokasi toilet."",
        audioText = "すみません、トイレはどこですか。2階にあります。エレベーターはあちらです。"),
    // --- Pengumuman & instruksi ---
    q(JftSection.CHOUKAI, "Menyimak — Pengumuman & instruksi",
        "Dengarkan pengumumannya, lalu pilih jawaban yang benar.\n「まもなく、3番線に新宿行きの電車がまいります。危ないですから、黄色い線の内側にお下がりください。」\nApa isi pengumuman itu?",
        listOf("Kereta ke Shinjuku akan tiba di peron 3, mundurlah ke dalam garis kuning", "Kereta ke Shinjuku sudah berangkat", "Kereta berhenti di peron 3"), 0,
        "Pengumuman: kereta ke Shinjuku SEGERA tiba (まもなく…まいります) di peron 3, dan penumpang diminta mundur ke dalam garis kuning karena berbahaya."",
        audioText = "まもなく、3番線に新宿行きの電車がまいります。危ないですから、黄色い線の内側にお下がりください。"),
    q(JftSection.CHOUKAI, "Menyimak — Pengumuman & instruksi",
        "Dengarkan pengumumannya, lalu pilih jawaban yang benar.\n「本日は休館日です。図書館は明日9時に開きます。」\nKapan perpustakaan buka?",
        listOf("Besok jam 9", "Hari ini jam 9", "Besok jam 3"), 0,
        "Hari ini perpustakaan tutup (休館日); buka lagi besok jam 9 (明日9時に開きます)."",
        audioText = "本日は休館日です。図書館は明日9時に開きます。"),
    q(JftSection.CHOUKAI, "Menyimak — Pengumuman & instruksi",
        "Dengarkan pengumumannya, lalu pilih jawaban yang benar.\n「お客様へ。ただいま、エレベーターが故障しております。階段をご利用ください。」\nApa yang harus dilakukan pengunjung?",
        listOf("Memakai tangga", "Memakai lift", "Menunggu lift diperbaiki"), 0,
        "Lift sedang rusak (故障しております), pengunjung diminta memakai tangga (階段をご利用ください)."",
        audioText = "お客様へ。ただいま、エレベーターが故障しております。階段をご利用ください。"),
    q(JftSection.CHOUKAI, "Menyimak — Pengumuman & instruksi",
        "Dengarkan instruksinya, lalu pilih jawaban yang benar.\n「仕事が終わったら、机の上を片付けて、電気を消してください。」\nApa yang harus dilakukan setelah selesai bekerja?",
        listOf("Merapikan meja dan mematikan lampu", "Menyalakan lampu dan merapikan meja", "Membersihkan meja dan menyalakan lampu"), 0,
        "Instruksi: setelah kerja, rapikan (片付けて) meja lalu matikan (消して) lampu. Lampu dimatikan, bukan dinyalakan.",
        audioText = "仕事が終わったら、机の上を片付けて、電気を消してください。")
)

// ---------------------------------------------------------------------------
// BAGIAN 4 — 読解 (Membaca): 12 soal
// Comprehending content (surat/pesan pendek) 6 + Information search 6
// ---------------------------------------------------------------------------
private val jftDokkai: List<JftQuestion> = listOf(
    // --- Comprehending content (surat / pesan pendek) ---
    q(JftSection.DOKKAI, "Membaca — Isi pesan",
        "Baca pesan ini.\n「田中さんへ。明日の会議は10時からです。資料を持ってきてください。山田」\nApa isi pesan itu?",
        listOf("Rapat besok jam 10, bawa materi", "Rapat hari ini jam 10", "Rapat besok jam 11 tanpa materi"), 0,
        "Pesan: rapat besok (明日) jam 10 (10時から) dan diminta membawa materi (資料を持ってきてください)."),
    q(JftSection.DOKKAI, "Membaca — Isi pesan",
        "Baca email ini.\n「山田さん、来週の月曜日に出張に行きます。金曜日までに報告書を出してください。」\nApa yang diminta?",
        listOf("Menyerahkan laporan sebelum hari Jumat", "Pergi dinas hari Jumat", "Menyerahkan laporan hari Senin"), 0,
        "Yang diminta: serahkan laporan SEBELUM hari Jumat (金曜日までに). Dinasnya hari Senin minggu depan — itu info, bukan permintaan."),
    q(JftSection.DOKKAI, "Membaca — Isi pesan",
        "Baca catatan ini.\n「冷蔵庫の牛乳は今日までです。飲まないでください。」\nApa maksud catatan itu?",
        listOf("Jangan minum susu di kulkas karena sudah lewat batas hari ini", "Minumlah susu hari ini", "Susu baru dibeli hari ini"), 0,
        "「今日までです」= batasnya hari ini (sudah kedaluwarsa), jadi 「飲まないでください」= jangan diminum."),
    q(JftSection.DOKKAI, "Membaca — Isi pesan",
        "Baca pesan ini.\n「ごめんね、今日は熱があるから、遊びに行けない。来週行こう。」\nMengapa dia tidak bisa pergi hari ini?",
        listOf("Karena demam", "Karena sibuk bekerja", "Karena hujan"), 0,
        "Alasannya: 「熱がある」= demam. Dia mengajak pergi minggu depan (来週行こう)."),
    q(JftSection.DOKKAI, "Membaca — Isi pesan",
        "Baca pengumuman ini.\n「この部屋は月曜日から水曜日まで使えません。掃除をします。」\nKapan ruangan tidak bisa dipakai?",
        listOf("Senin sampai Rabu", "Senin saja", "Rabu sampai Jumat"), 0,
        "「月曜日から水曜日まで」= dari Senin sampai Rabu. Alasannya: dibersihkan (掃除をします)."),
    q(JftSection.DOKKAI, "Membaca — Isi pesan",
        "Baca surat ini.\n「日本に来て、もう1年になりました。仕事も日本語も少しずつ上手になりました。」\nApa yang dikatakan penulis?",
        listOf("Sudah setahun di Jepang, pekerjaan dan bahasa Jepangnya makin baik", "Baru tiba di Jepang", "Bahasa Jepangnya belum membaik"), 0,
        "Penulis sudah 1 tahun di Jepang (もう1年) dan pekerjaan serta bahasa Jepangnya sedikit demi sedikit membaik (少しずつ上手になりました)."),
    // --- Information search (cari informasi) ---
    q(JftSection.DOKKAI, "Membaca — Cari informasi",
        "Baca daftar harga ini.\n「ランチセット：800円、ディナーセット：1500円、ドリンク：200円」\nBerapa harga makan siang set + minuman?",
        listOf("1000 yen", "800 yen", "1700 yen"), 0,
        "Makan siang set 800 yen + minuman 200 yen = 1000 yen. 1700 yen itu makan malam set + minuman."),
    q(JftSection.DOKKAI, "Membaca — Cari informasi",
        "Baca jadwal bus ini.\n「バス：9:00、10:30、12:00、14:00 — 駅前発」\nBus berangkat jam berapa SETELAH jam 10?",
        listOf("10:30", "9:00", "12:00"), 0,
        "Setelah jam 10, bus berikutnya berangkat jam 10:30. Jam 9:00 sudah lewat, jam 12:00 bukan yang pertama setelah jam 10."),
    q(JftSection.DOKKAI, "Membaca — Cari informasi",
        "Baca brosur ini.\n「プール：大人500円、子ども200円。営業時間：9時～18時。月曜日休み。」\nBerapa harga tiket anak?",
        listOf("200 yen", "500 yen", "300 yen"), 0,
        "Tiket anak (子ども) 200 yen; dewasa (大人) 500 yen."),
    q(JftSection.DOKKAI, "Membaca — Cari informasi",
        "Baca jadwal ini.\n「図書館：月～金 9:00～20:00、土 10:00～17:00、日 休み」\nHari apa perpustakaan tutup?",
        listOf("Minggu", "Sabtu", "Senin"), 0,
        "「日 休み」= hari Minggu tutup. Sabtu buka 10:00–17:00, Senin–Jumat buka 9:00–20:00."),
    q(JftSection.DOKKAI, "Membaca — Cari informasi",
        "Baca menu ini.\n「カレー 700円、ラーメン 800円、うどん 600円、サラダ 400円」\nMenu yang paling murah?",
        listOf("Salad 400 yen", "Udon 600 yen", "Kari 700 yen"), 0,
        "Harga termurah: salad 400 yen. Udon 600 yen, kari 700 yen, ramen 800 yen."),
    q(JftSection.DOKKAI, "Membaca — Cari informasi",
        "Baca jadwal kelas ini.\n「日本語クラス：火曜日と木曜日、19:00～20:30、月謝 5000円」\nKapan kelas bahasa Jepang?",
        listOf("Selasa dan Kamis jam 19:00–20:30", "Senin dan Rabu", "Selasa dan Kamis jam 9:00"), 0,
        "Kelas: hari Selasa dan Kamis (火曜日と木曜日), jam 19:00–20:30. Biaya bulanan (月謝) 5000 yen.")
)

/** Semua soal JFT-Basic: 48 soal, urutan bagian sesuai ujian resmi. */
val jftQuestions: List<JftQuestion> = jftMojiGoi + jftKaiwa + jftChoukai + jftDokkai
