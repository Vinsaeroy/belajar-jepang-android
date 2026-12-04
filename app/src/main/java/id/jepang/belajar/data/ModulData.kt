package id.jepang.belajar.data

/**
 * Isi 8 modul belajar bahasa Jepang (rangkuman by JEO FUCX).
 *
 * Materi di sini disusun setia pada isi file PDF modul: judul, urutan
 * bagian, aturan, dan contoh diambil dari PDF, lalu dipadatkan menjadi
 * bagian-bagian yang enak dibaca di HP. Bukan soal resmi JLPT — ini
 * rangkuman belajar mandiri. Setiap contoh Jepang ditulis dengan
 * hiragana/katakana + romaji + arti bahasa Indonesia, seperti di PDF.
 */

data class ModulSection(
    val title: String,
    val points: List<String>,
    val examples: List<String> = emptyList()
)

data class Modul(
    val id: Int,
    val title: String,
    val subtitle: String,
    val description: String,
    val sections: List<ModulSection>
)

val modulList = listOf(
    Modul(
        id = 1,
        title = "Modul 1: Rangkuman Belajar Bahasa Jepang",
        subtitle = "Hiragana • Katakana • Kotoba Dasar • Bab 1–25 • Setara N5",
        description = "Modul dasar untuk belajar mandiri dari nol: mengenal tulisan Jepang, hiragana, katakana, kotoba dasar, lalu tata bahasa Bab 1 sampai 25 (kira-kira setara JLPT N5).",
        sections = listOf(
            ModulSection(
                title = "Cara Memakai Modul Ini",
                points = listOf(
                    "Modul disusun untuk yang benar-benar mulai dari nol. Urutannya: huruf, lalu kata-kata dasar, lalu tata bahasa Bab 1 sampai 25.",
                    "Semua teks Jepang ditulis memakai hiragana dan katakana dengan spasi antarkata, ditambah romaji di bawahnya. Romaji hanyalah alat bantu: usahakan membaca hurufnya dulu, lalu cek romaji.",
                    "Setiap bab berisi: kosakata, pola kalimat dengan contoh, percakapan singkat, dan latihan. Kunci jawaban ada di Lampiran B.",
                    "Saran jadwal: Minggu 1 Hiragana; Minggu 2 Katakana + Kotoba Dasar; Minggu 3–6 Bab 1–12 (sekitar 3 bab per minggu); Minggu 7–11 Bab 13–25 (banyak latihan bentuk kata kerja); Minggu 12 Ulangan (ulangi latihan, kerjakan Lampiran A).",
                    "Singkatan yang dipakai: N = kata benda, V = kata kerja, い-adj = kata sifat berakhiran い (おおきい, たかい), な-adj = kata sifat yang memakai な (しずか, きれい), V-ます = kata kerja bentuk sopan, V-stem = bentuk ます tanpa ます (たべます menjadi たべ)."
                )
            ),
            ModulSection(
                title = "Mengenal Tulisan Jepang",
                points = listOf(
                    "Bahasa Jepang memakai tiga jenis tulisan sekaligus: hiragana untuk kata asli Jepang, partikel, dan akhiran kata kerja (わたし, です, たべます); katakana untuk kata serapan asing dan nama negara atau orang asing (コーヒー, インドネシア); kanji, huruf dari Tiongkok untuk makna (日本, 人) — dipelajari setelah dasar, tidak wajib di modul ini.",
                    "Hanya ada 5 vokal: a, i, u, e, o (dibaca seperti bahasa Indonesia; u bibir tidak terlalu maju).",
                    "Hampir setiap huruf kana sama dengan satu suku kata (ka, shi, tsu). Satu-satunya konsonan mandiri adalah ん (n).",
                    "Panjang-pendek bunyi membedakan arti: おばさん (obasan, bibi) berbeda dengan おばあさん (obaasan, nenek)."
                ),
                examples = listOf(
                    "私はコーヒーを飲みます。 (watashi wa koohii o nomimasu.) — Saya minum kopi."
                )
            ),
            ModulSection(
                title = "Hiragana",
                points = listOf(
                    "Hiragana terdiri dari 46 huruf dasar (gojuuon). Hafalkan baris per baris (あ, か, さ, dan seterusnya), sambil menulis setiap huruf berulang kali.",
                    "Dakuon dan handakuon: huruf dengan tenten dan maru, misalnya が (ga), ざ (za), だ (da), ば (ba), ぱ (pa).",
                    "Yoon (gabungan): huruf kecil ゃ, ゅ, ょ setelah huruf berbaris i, misalnya きゃ (kya), きゅ (kyu), きょ (kyo).",
                    "Aturan khusus membaca: っ kecil membuat konsonan berikutnya dibaca ganda, contoh きって (kitte); vokal panjang ditulis dua kali, contoh おかあさん (okaasan); vokal panjang o biasanya ditulis おう, contoh とうきょう (toukyou); vokal panjang e biasanya ditulis えい, contoh せんせい (sensei).",
                    "Partikel は dibaca wa, partikel へ dibaca e, partikel を dibaca o. Huruf ん dibaca n, m, atau ng tergantung huruf setelahnya, contoh せんぱい (senpai)."
                ),
                examples = listOf(
                    "おばさん (obasan) — bibi",
                    "おばあさん (obaasan) — nenek",
                    "わたしは (watashi wa) — saya (は dibaca wa)"
                )
            ),
            ModulSection(
                title = "Katakana",
                points = listOf(
                    "Katakana dipakai untuk kata serapan asing, nama negara, dan nama orang asing. Huruf dasarnya sama jumlahnya dengan hiragana.",
                    "Ada dakuon dan yoon seperti hiragana (misalnya ギャ, ギュ, ギョ).",
                    "Kombinasi khusus untuk bunyi asing memakai huruf vokal kecil (ァィゥェォ): ティ (ti), ディ (di), トゥ (tu), デュ (dyu), ファ (fa), フィ (fi), フェ (fe), フォ (fo), ウィ (wi), ウェ (we), ウォ (wo), シェ (she), ジェ (je), チェ (che), ヴァ (va), ヴィ (vi).",
                    "Bunyi panjang ditulis dengan garis ー, contoh コーヒー (koohii)."
                ),
                examples = listOf(
                    "コーヒー (koohii) — kopi",
                    "テレビ (terebi) — televisi",
                    "アイスクリーム (aisukuriimu) — es krim",
                    "コンピューター (konpyuutaa) — komputer"
                )
            ),
            ModulSection(
                title = "Kotoba Dasar: Salam dan Ungkapan Sehari-hari",
                points = listOf(
                    "Salam dipakai setiap hari; bentuk sopan dipakai ke orang yang lebih tua, guru, dan orang baru."
                ),
                examples = listOf(
                    "おはよう ございます (ohayou gozaimasu) — Selamat pagi (sopan)",
                    "こんにちは (konnichi wa) — Selamat siang / Halo",
                    "こんばんは (konban wa) — Selamat malam (sapaan)",
                    "おやすみなさい (oyasuminasai) — Selamat tidur",
                    "さようなら (sayounara) — Selamat tinggal",
                    "じゃ、また (ja, mata) — Sampai jumpa (santai)",
                    "ありがとう ございます (arigatou gozaimasu) — Terima kasih (sopan)",
                    "どう いたしまして (dou itashimashite) — Sama-sama",
                    "すみません (sumimasen) — Maaf / Permisi"
                )
            ),
            ModulSection(
                title = "Kotoba Dasar: Angka, Hari, Bulan dan Tanggal",
                points = listOf(
                    "Perhatikan bunyi khusus pada 300, 600, 800, 3.000, dan 8.000.",
                    "Angka 0 sampai 10: 0 ゼロ / れい (zero / rei), 1 いち (ichi), 2 に (ni), 3 さん (san), 4 よん / し (yon / shi), 5 ご (go), 6 ろく (roku), 7 なな / しち (nana / shichi), 8 はち (hachi), 9 きゅう (kyuu), 10 じゅう (juu).",
                    "Puluhan: 30 さんじゅう (sanjuu), 40 よんじゅう (yonjuu), 99 きゅうじゅうきゅう (kyuujuukyuu). Ratusan: 100 ひゃく (hyaku), 300 さんびゃく (sanbyaku), 600 ろっぴゃく (roppyaku), 800 はっぴゃく (happyaku). Ribuan: 1.000 せん (sen), 3.000 さんぜん (sanzen).",
                    "Hari: にちようび Minggu, げつようび Senin, かようび Selasa, すいようび Rabu, もくようび Kamis, きんようび Jumat, どようび Sabtu. Hari apa? なんようび (nan'youbi).",
                    "Bulan: いちがつ Januari, にがつ Februari, さんがつ Maret, しがつ April, ごがつ Mei, ろくがつ Juni, しちがつ Juli, はちがつ Agustus, くがつ September, じゅうがつ Oktober, じゅういちがつ November, じゅうにがつ Desember.",
                    "Tanggal punya bacaan khusus, antara lain: 1 ついたち (tsuitachi), 2 ふつか (futsuka), 3 みっか (mikka)."
                )
            ),
            ModulSection(
                title = "Kotoba Dasar: Keluarga dan Kata Tanya",
                points = listOf(
                    "Bahasa Jepang membedakan sebutan untuk keluarga sendiri (merendah) dan keluarga orang lain (hormat): かぞく / ごかぞく (keluarga), ちち / おとうさん (ayah), はは / おかあさん (ibu), あに / おにいさん (kakak laki-laki), あね / おねえさん (kakak perempuan), おとうと / おとうとさん (adik laki-laki), いもうと / いもうとさん (adik perempuan), そふ / おじいさん (kakek).",
                    "Kata tanya: なん / なに (nan / nani) apa; だれ / どなた (dare / donata) siapa; どこ / どちら (doko / dochira) di mana; いつ (itsu) kapan; いくら (ikura) berapa (harga); いくつ (ikutsu) berapa (buah / umur); なんじ (nanji) jam berapa; どう (dou) bagaimana; どんな (donna) seperti apa; どれ (dore) yang mana (dari 3 atau lebih); どちら (dochira) yang mana (dari 2); どうして (doushite) mengapa; どのくらい (donokurai) berapa lama / banyak."
                )
            ),
            ModulSection(
                title = "Tata Bahasa Bab 1–25",
                points = listOf(
                    "Bab 1 · Perkenalan Diri — わたしは せんせいです。 (watashi wa sensei desu.) Saya guru. Juga: たなかさんは いしゃ じゃ ありません。 (Tanaka-san bukan dokter.)",
                    "Bab 2 · Benda di Sekitar Kita — これは とけいです。 (kore wa tokei desu.) Ini jam. Juga kata tunjuk この dan pola だれのですか (milik siapa?).",
                    "Bab 3 · Tempat dan Harga — しょくどうは どこですか。 (shokudou wa doko desu ka.) Kantin di mana? Juga: この かばんは いくらですか。 (Tas ini berapa harganya?) dan はっぴゃくえん (800 yen).",
                    "Bab 4 · Waktu dan Kata Kerja ます — 11じに ねます。 (11ji ni nemasu.) Tidur jam 11. Juga bentuk lampau negatif はたらきませんでした dan くじ はん (jam 9.30).",
                    "Bab 5 · Pergi, Datang, Pulang — バスで かえります。 (basu de kaerimasu.) Pulang dengan bus. Juga partikel と / へ dan たんじょうびは いつですか。 (Ulang tahunmu kapan?)",
                    "Bab 6 · Kegiatan Sehari-hari (を) — コーヒーを のみます。 (koohii o nomimasu.) Minum kopi. Juga partikel で / を dan ajakan いっしょに ひるごはんを たべませんか。 (Makan siang bersama, yuk?)",
                    "Bab 7 · Alat, Memberi dan Menerima — はさみで かみを きります。 (hasami de kami o kirimasu.) Memotong kertas dengan gunting. Juga: ともだちに ほんを かりました。 (Meminjam buku dari teman.)",
                    "Bab 8 · Kata Sifat — さむくないです (tidak dingin), げんき じゃ ありません (tidak sehat). Juga: たなかさんは しんせつな ひとです。 (Tanaka-san orang yang baik hati.)",
                    "Bab 9 · Suka, Bisa, Punya — わたしは さかなが きらいです。 (watashi wa sakana ga kirai desu.) Saya tidak suka ikan. Juga partikel が dan alasan dengan から: いそがしいですから、いきません。 (Karena sibuk, saya tidak pergi.)",
                    "Bab 10 · Ada di Mana? (あります・います) — Menyatakan keberadaan dan posisi. あります untuk benda mati dan tumbuhan, います untuk manusia dan hewan. Posisi: うえ / した (atas / bawah), まえ / うしろ (depan / belakang), みぎ / ひだり (kanan / kiri), なか / そと (dalam / luar), となり (sebelah), あいだ (di antara).",
                    "Bab 11 · Bilangan dan Satuan — よにん (4 orang), ふたつ (2 buah), さんまい (3 lembar). Juga: りんごを ふたつ かいました。 (Membeli 2 apel.) dan 1かげつに 1かい くにへ かえります。 (Pulang ke negara asal 1 kali sebulan.)",
                    "Bab 12 · Lampau dan Perbandingan — しずかでした / おいしかったです (dulu tenang / dulu enak). Juga: でんしゃは バスより はやいです。 (Kereta lebih cepat daripada bus.) dan かぞくで だれが いちばん せが たかいですか。 (Di keluarga, siapa yang paling tinggi?)",
                    "Bab 13 · Keinginan dan Tujuan — ねたいです (ingin tidur), くるまが ほしいです (ingin mobil), うみへ およぎに いきます。 (Pergi ke laut untuk berenang.)",
                    "Bab 14 · Bentuk て (Meminta dan Sedang) — のんで、かいて、おきて、して (minumlah, tulislah, bangunlah, lakukanlah — bentuk て). Juga: でんきを けして ください。 (Tolong matikan lampu.) dan たなかさんは しんぶんを よんで います。 (Tanaka-san sedang membaca koran.)",
                    "Bab 15 · Boleh dan Tidak Boleh — まどを あけても いいですか。 (Boleh membuka jendela?) dan ここで しゃしんを とっては いけません。 (Tidak boleh mengambil foto di sini.) Juga: スラバヤに すんで います。 (Tinggal di Surabaya.)",
                    "Bab 16 · Menyambung Kalimat — うちへ かえって、ごはんを たべて、ねます。 (Pulang, makan, lalu tidur.) Juga: やすくて、おいしいです。 (Murah dan enak.) dan ごはんを たべてから、くすりを のみます。 (Setelah makan, minum obat.)",
                    "Bab 17 · Bentuk ない (Jangan, Harus) — いかない、おきない、こない (tidak pergi, tidak bangun, tidak datang). Juga: わすれないで ください。 (Tolong jangan lupa.) dan あした はたらかなければ なりません。 (Besok harus bekerja.)",
                    "Bab 18 · Bentuk Kamus (Bisa, Hobi, Sebelum) — よむ、ねる、する (membaca, tidur, melakukan — bentuk kamus). Juga: くるまを うんてんする ことが できます。 (Bisa menyetir mobil.) dan ねる まえに、シャワーを あびます。 (Sebelum tidur, mandi.)",
                    "Bab 19 · Bentuk た (Pengalaman) — のんだ、いった、おきた (sudah minum, sudah pergi, sudah bangun). Juga: すしを たべた ことが あります。 (Pernah makan sushi.) dan くらく なりました。 (Menjadi gelap.)",
                    "Bab 20 · Bentuk Biasa (Bahasa Santai) — Berbicara santai dengan teman dan keluarga. Kata santai: ぼく (aku, laki-laki), きみ (kamu), うん (ya), ううん (tidak), こっち / そっち / あっち (versi santai dari こちら / そちら / あちら), ～くん (panggilan anak laki-laki).",
                    "Bab 21 · Pendapat dan Kutipan — にほんごは おもしろいと おもいます。 (Saya pikir bahasa Jepang menarik.) Juga: たなかさんは あした いそがしいと いいました。 (Tanaka-san bilang besok dia sibuk.)",
                    "Bab 22 · Kalimat Penjelas Kata Benda — これは きのう わたしが かった ほんです。 (Ini buku yang kemarin saya beli.) Juga: ぼうしを かぶって いる ひとは わたしの せんせいです。 (Orang yang memakai topi itu guru saya.)",
                    "Bab 23 · Ketika dan Jika (とき・と) — びょうきの とき、びょういんへ いきます。 (Saat sakit, pergi ke rumah sakit.) Juga: これを まわすと、おとが おおきく なります。 (Kalau ini diputar, suaranya menjadi besar.)",
                    "Bab 24 · Memberi dan Menerima Bantuan — わたしは たなかさんに にほんごを おしえて もらいました。 (Saya diajari bahasa Jepang oleh Tanaka-san.) Juga: ともだちが コーヒーを いれて くれました。 (Teman membuatkan kopi untuk saya.)",
                    "Bab 25 · Jika dan Meskipun (たら・ても) — あした はれたら、うみへ いきましょう。 (Kalau besok cerah, ayo pergi ke laut.) Juga: たかくても、かいたいです。 (Meskipun mahal, saya ingin membelinya.) dan もし にほんへ いったら、ふじさんを みたいです。 (Kalau pergi ke Jepang, saya ingin melihat Gunung Fuji.)"
                )
            ),
            ModulSection(
                title = "Lampiran",
                points = listOf(
                    "Lampiran A · Rangkuman Bentuk Kata Kerja — ringkasan perubahan bentuk kata kerja untuk ulangan.",
                    "Lampiran B · Kunci Jawaban — kunci jawaban semua latihan di modul ini.",
                    "Lampiran C · Sumber Belajar Gratis dan Resmi — daftar sumber belajar tambahan."
                )
            )
        )
    ),
    Modul(
        id = 2,
        title = "Modul 2: Rangkuman Partikel, Perubahan Kata dan Pola",
        subtitle = "Partikel • Golongan dan Perubahan Kata Kerja • Kata Sifat • Pola Kalimat • Keigo • Setara N5–N4",
        description = "Pelengkap Modul 1: semua rumus bahasa Jepang dasar sampai menengah (N5–N4) di satu tempat — arti dan fungsi partikel, cara mengubah kata kerja dan kata sifat, serta pola kalimat beserta artinya.",
        sections = listOf(
            ModulSection(
                title = "Cara Memakai Rangkuman Ini",
                points = listOf(
                    "Pakai sebagai buku referensi: saat menemukan bentuk yang membingungkan, cari di Daftar Isi.",
                    "Setiap contoh ditulis dalam kana, romaji, dan arti bahasa Indonesia.",
                    "Singkatan: N = kata benda, V = kata kerja, い-adj / な-adj = kata sifat, V-stem = bentuk ます tanpa ます, V-る = bentuk kamus, biasa = bentuk santai (futsuu-kei).",
                    "Peta cepat dari bentuk ke pola: V-ます / stem (たべます / たべ) dipakai untuk ～ましょう, ～たい, ～ながら, ～に いく, ～すぎる; V-て (たべて) untuk ～ください, ～いる, ～もいい, ～から, ～みる, ～しまう; V-ない (たべない) untuk ～でください, ～なければ ならない, ～なくても いい; V-る / kamus (たべる) untuk ～ことが できる, ～まえに, ～つもり, ～ために; V-た (たべた) untuk ～ことが ある, ～たり, ～たら, ～ほうが いい; bentuk biasa (たべる / たべた) untuk ～と おもう, ～でしょう, ～かもしれない, ～んです."
                )
            ),
            ModulSection(
                title = "Partikel (じょし)",
                points = listOf(
                    "は (wa) — penanda topik, info yang sudah diketahui. Contoh: わたしは リナです。 (Saya Rina.)",
                    "が (ga) — penanda subjek: subjek baru, jawaban kata tanya, atau penekanan. Contoh: わたしが リナです。 (Sayalah Rina — menjawab pertanyaan Siapa Rina?)",
                    "を (o) — penanda objek. Contoh: パンを たべます。 (Makan roti.)",
                    "に (ni) — tujuan, tempat keberadaan, dan waktu. Contoh: とうきょうに いきます。 (Pergi ke Tokyo.) dan こうえんに います。 (Ada di taman.)",
                    "へ (e) — arah gerak, menekankan arah. Contoh: とうきょうへ いきます。 (Pergi ke Tokyo.)",
                    "で (de) — tempat kegiatan berlangsung dan alat. Contoh: こうえんで あそびます。 (Bermain di taman.)",
                    "と (to) — dan (daftar lengkap) dan bersama. Contoh: ペンと ノート (pulpen dan buku tulis — hanya itu).",
                    "も (mo) — juga, pun.",
                    "の (no) — penanda kepemilikan dan penghubung kata benda.",
                    "から (kara) — dari (waktu / tempat).",
                    "まで / までに (made / made ni) — sampai / hingga (batas waktu).",
                    "より (yori) — dari, untuk perbandingan (lebih ... daripada ...).",
                    "や (ya) — dan (beberapa contoh saja). Contoh: ペンや ノート (pulpen, buku tulis, dan sebagainya).",
                    "か (ka) — penanda pertanyaan.",
                    "ね / よ / よね (ne / yo / yone) — akhiran kalimat: mengajak setuju, memberi info, atau memastikan.",
                    "だけ / しか (dake / shika) — hanya. しか dipakai dengan bentuk negatif.",
                    "ぐらい / ごろ (gurai / goro) — sekitar (jumlah / waktu).",
                    "でも (demo) — bahkan, juga, tetapi (tergantung konteks).",
                    "ずつ / など / って (zutsu / nado / tte) — masing-masing, dan lain-lain, dan penanda kutipan santai."
                )
            ),
            ModulSection(
                title = "Perbandingan Partikel yang Sering Tertukar",
                points = listOf(
                    "は vs が: は menandai topik (info yang sudah diketahui), が menandai subjek baru, jawaban kata tanya, atau penekanan.",
                    "に vs で (tempat): に = tempat keberadaan atau tujuan, で = tempat kegiatan berlangsung.",
                    "に vs へ: keduanya bisa untuk arah gerak. へ menekankan arah, に menekankan titik tujuan. に lebih luas pemakaiannya.",
                    "と vs や: と = daftar lengkap, や = beberapa contoh saja."
                ),
                examples = listOf(
                    "わたしは リナです。 (watashi wa rina desu.) — Saya Rina. (memperkenalkan diri)",
                    "わたしが リナです。 (watashi ga rina desu.) — Sayalah Rina. (menjawab Siapa Rina?)",
                    "こうえんに います。 (kouen ni imasu.) — Ada di taman.",
                    "こうえんで あそびます。 (kouen de asobimasu.) — Bermain di taman.",
                    "とうきょうに / へ いきます。 (toukyou ni / he ikimasu.) — Pergi ke Tokyo.",
                    "ペンと ノート (pen to nooto) — pulpen dan buku tulis (hanya itu)",
                    "ペンや ノート (pen ya nooto) — pulpen, buku tulis, dan sebagainya"
                )
            ),
            ModulSection(
                title = "Golongan dan Perubahan Kata Kerja",
                points = listOf(
                    "Ada tiga golongan kata kerja (lihat Modul 4 untuk detail lengkap): Golongan 1 (godan), Golongan 2 (ichidan), Golongan 3 (tidak beraturan: する, くる).",
                    "Rumus perubahan setiap bentuk: bentuk ます, ない, て, た, kamus, dan bentuk lanjutan (bisa, ajakan, perintah, dan sebagainya).",
                    "Tabel perubahan 1: ます, ない, て, た. Tabel perubahan 2: bentuk lanjutan beserta arti dan contohnya."
                )
            ),
            ModulSection(
                title = "Perubahan Kata Sifat dan Kata Benda",
                points = listOf(
                    "Bentuk sopan vs bentuk biasa (kata kerja): bentuk ます dipakai dalam situasi sopan, bentuk biasa dipakai dengan teman dekat dan keluarga.",
                    "Kata sifat い berubah ujungnya (misalnya たかい menjadi たかくない, たかかった), kata sifat な dan kata benda berubah pada です / だ (misalnya しずかです menjadi しずかでした)."
                )
            ),
            ModulSection(
                title = "Pola Kalimat dan Artinya",
                points = listOf(
                    "Pola dengan V-ます / V-stem: ～ましょう (ayo), ～たい (ingin), ～ながら (sambil), ～に いく (pergi untuk ...), ～すぎる (terlalu ...).",
                    "Pola dengan bentuk て: ～ください (tolong), ～いる (sedang), ～もいい (boleh), ～から (setelah ...), ～みる (coba), ～しまう (terlanjur / selesai).",
                    "Pola dengan bentuk ない: ～でください (tolong jangan), ～なければ ならない (harus), ～なくても いい (tidak apa-apa kalau tidak ...).",
                    "Pola dengan bentuk kamus: ～ことが できる (bisa), ～まえに (sebelum), ～つもり (berniat), ～ために (untuk / karena).",
                    "Pola dengan bentuk た: ～ことが ある (pernah), ～たり (melakukan ini itu), ～たら (jika / ketika), ～ほうが いい (sebaiknya).",
                    "Pola dengan bentuk biasa (futsuu): ～と おもう (saya pikir), ～でしょう (mungkin), ～かもしれない (mungkin), ～んです (penjelasan).",
                    "Pola dengan kata sifat dan pola permintaan, keinginan, dan lain-lain juga ada di modul ini."
                )
            ),
            ModulSection(
                title = "Keigo, Kata Tunjuk dan Kata Sambung",
                points = listOf(
                    "Keigo (bahasa hormat): sonkeigo meninggikan tindakan orang lain (atasan, tamu), kenjoogo merendahkan tindakan diri sendiri.",
                    "Contoh keigo: いきます / きます menjadi いらっしゃいます (sonkeigo) dan まいります / うかがいます (kenjoogo) — pergi / datang; います menjadi いらっしゃいます / おります — ada; たべます / のみます menjadi めしあがります / いただきます — makan / minum; いいます menjadi おっしゃいます / もうします — berkata; みます menjadi ごらんに なります / はいけんします — melihat; します menjadi なさいます / いたします — melakukan; しって います menjadi ごぞんじ です / ぞんじて おります — tahu; もらいます menjadi いただきます — menerima; あげます menjadi さしあげます — memberi.",
                    "Pola umum sonkeigo: お + V-stem + に なります. Contoh: せんせいは もう おかえりに なりました。 (Guru sudah pulang.)",
                    "Pola umum kenjoogo: お / ご + V-stem + します.",
                    "Kata tunjuk こ・そ・あ・ど: benda これ / それ / あれ / どれ; + kata benda この / その / あの / どの; tempat ここ / そこ / あそこ / どこ; arah sopan こちら / そちら / あちら / どちら; arah santai こっち / そっち / あっち / どっち; jenis こんな / そんな / あんな / どんな; cara こう / そう / ああ / どう.",
                    "Kata sambung (setsuzokushi): kata penghubung antarkalimat seperti そして, でも, それから, dan sebagainya."
                )
            )
        )
    ),
    Modul(
        id = 3,
        title = "Modul 3: Rangkuman Pola Membentuk Kalimat",
        subtitle = "Kata Benda • Kata Sifat い / な • Kata Kerja • Sambungan • Menggabungkan Kalimat",
        description = "Cara mengubah kata menjadi kalimat: dari satu kata benda, kata sifat, atau kata kerja sampai kalimat panjang yang digabung dan dijelaskan langkah demi langkah.",
        sections = listOf(
            ModulSection(
                title = "Dasar Kalimat Bahasa Jepang",
                points = listOf(
                    "Semua kalimat bahasa Jepang berakhir dengan predikat. Ada 4 jenis kata yang bisa menjadi predikat.",
                    "Kata benda: (Topik は) N です. Contoh: わたしは がくせいです。 (Saya mahasiswa.)",
                    "Kata sifat い: (Topik は) い-adj です. Contoh: この ほんは たかいです。 (Buku ini mahal.)",
                    "Kata sifat な: (Topik は) な-adj です. Contoh: この まちは しずかです。 (Kota ini tenang.)",
                    "Kata kerja: (Subjek は) (objek を) V-ます. Contoh: わたしは パンを たべます。 (Saya makan roti.)"
                )
            ),
            ModulSection(
                title = "Kalimat dari Kata Benda",
                points = listOf(
                    "Kata benda menjadi predikat dengan です (sopan) atau だ (biasa). N です / N だ = adalah N.",
                    "N じゃ ありません / N じゃ ない = bukan N.",
                    "N でした / N だった = dulu / tadi N.",
                    "N じゃ ありませんでした = dulu bukan N.",
                    "N ですか = apakah N?",
                    "N1 の N2 = N2 milik / dari / tentang N1.",
                    "N1 で、N2 です = N1 dan N2 (menyambung).",
                    "N に なる = menjadi N. N に する = memilih / menjadikan N.",
                    "N が ある / いる = ada / punya N."
                ),
                examples = listOf(
                    "きょうは にちようびです。 (kyou wa nichiyoubi desu.) — Hari ini hari Minggu.",
                    "あれは ふじさんだ。 (are wa fujisan da.) — Itu Gunung Fuji. (biasa)",
                    "これは わたしの かさ じゃ ありません。 (kore wa watashi no kasa ja arimasen.) — Ini bukan payung saya.",
                    "きのうは あめでした。 (kinou wa ame deshita.) — Kemarin hujan.",
                    "あの ひとは せんせいですか。 (ano hito wa sensei desu ka.) — Apakah orang itu guru?",
                    "にほんごの ほんです。 (nihongo no hon desu.) — Ini buku bahasa Jepang.",
                    "リナさんは がくせいで、20さいです。 (rinasan wa gakusei de, 20sai desu.) — Rina-san mahasiswa dan berumur 20 tahun.",
                    "らいねん だいがくせいに なります。 (rainen daigakusei ni narimasu.) — Tahun depan menjadi mahasiswa.",
                    "のみものは おちゃに します。 (nomimono wa ocha ni shimasu.) — Minumannya saya pilih teh.",
                    "あした テストが あります。 (ashita tesuto ga arimasu.) — Besok ada ujian."
                )
            ),
            ModulSection(
                title = "Kalimat dari Kata Sifat い",
                points = listOf(
                    "Kata sifat い menjadi predikat dengan です (sopan) atau tanpa です (biasa). Pola: (Topik は) い-adj です.",
                    "Kata sifat い menerangkan kata benda dengan menempel langsung di depannya: たかい ほん (buku yang mahal).",
                    "Bentuk て kata sifat い: い menjadi くて, dipakai untuk menyambung — たかくて (mahal dan ...).",
                    "Kata sifat い + と おもう (saya pikir ...): たかい と おもう.",
                    "Kata sifat い + でしょう / かもしれない (mungkin): たかい でしょう."
                ),
                examples = listOf(
                    "この ほんは たかいです。 (kono hon wa takai desu.) — Buku ini mahal.",
                    "たかい ほんです。 — Buku yang mahal.",
                    "やすくて、おいしいです。 (yasukute, oishii desu.) — Murah dan enak."
                )
            ),
            ModulSection(
                title = "Kalimat dari Kata Sifat な",
                points = listOf(
                    "Kata sifat な menjadi predikat dengan です (sopan) atau だ (biasa). Pola: (Topik は) な-adj です.",
                    "Kata sifat な menerangkan kata benda dengan な di tengah: しずか な へや (kamar yang tenang).",
                    "Bentuk て kata sifat な memakai で: しずか で (tenang dan ...).",
                    "Sebelum と おもう, から, dan そうだ (katanya), kata sifat な memakai だ: しずか だ と おもう, しずか だ から, しずか だ そうだ."
                ),
                examples = listOf(
                    "この まちは しずかです。 (kono machi wa shizuka desu.) — Kota ini tenang.",
                    "しずか な へや — kamar yang tenang",
                    "しずか だ と おもう — saya pikir (dia) tenang"
                )
            ),
            ModulSection(
                title = "Kalimat dari Kata Kerja",
                points = listOf(
                    "Kata kerja menjadi predikat dengan bentuk ます (sopan) atau bentuk kamus / biasa. Pola: (Subjek は) (objek を) V-ます.",
                    "Kata kerja menerangkan kata benda dengan bentuk biasa di depannya: いく ひと (orang yang pergi).",
                    "Bentuk て kata kerja dipakai untuk menyambung dan meminta: いって (pergi dan ... / tolong pergi).",
                    "Kata kerja + と おもう (saya pikir ... akan ...): いく と おもう.",
                    "Kata kerja + でしょう / かもしれない (mungkin): いく でしょう."
                ),
                examples = listOf(
                    "わたしは パンを たべます。 (watashi wa pan o tabemasu.) — Saya makan roti.",
                    "いく ひと — orang yang pergi",
                    "いく と おもう — saya pikir (dia) akan pergi"
                )
            ),
            ModulSection(
                title = "Mengubah Jenis Kata",
                points = listOf(
                    "Satu kata bisa diubah menjadi jenis lain (kata keterangan, kata benda, kata kerja) supaya bisa dipakai di posisi berbeda dalam kalimat.",
                    "い-adj menjadi keterangan: ～い menjadi ～く. Contoh: はやい menjadi はやく (dengan cepat).",
                    "な-adj menjadi keterangan: tambah に. Contoh: しずか menjadi しずかに (dengan tenang).",
                    "い-adj menjadi kata benda: ～い menjadi ～さ / ～み. Contoh: ながい menjadi ながさ, たのしい menjadi たのしみ.",
                    "な-adj menjadi kata benda: tambah さ. Contoh: べんり menjadi べんりさ.",
                    "い-adj menjadi kata kerja: ～く なる / ～がる. Contoh: さむい menjadi さむく なる, さむがる.",
                    "な-adj menjadi kata kerja: ～に なる / ～に する. Contoh: きれい menjadi きれいに なる.",
                    "Kata benda menjadi kata kerja: tambah する. Contoh: べんきょう menjadi べんきょうする.",
                    "Kata benda menjadi kata sifat: tambah らしい / っぽい / てき な. Contoh: おとな menjadi おとなっぽい, こども menjadi こどもらしい.",
                    "Kata kerja menjadi kata benda: V-stem, V-る こと, atau V-る の. Contoh: およぐ menjadi およぎ, およぐ こと.",
                    "Kata kerja menjadi kata sifat: V-stem + たい / やすい / にくい. Contoh: よむ menjadi よみやすい.",
                    "Kata kerja menjadi penjelas kata benda: bentuk biasa + kata benda. Contoh: よむ ほん (buku yang dibaca)."
                )
            ),
            ModulSection(
                title = "Tabel Sambungan (Paling Penting)",
                points = listOf(
                    "Tabel ini menunjukkan bagaimana kata kerja, い-adj, な-adj, dan kata benda tersambung dengan ungkapan lain. Perhatikan kapan muncul だ, な, atau の.",
                    "です (sopan): いきます / たかい です / しずか です / あめ です.",
                    "+ kata benda: いく ひと / たかい ほん / しずか な へや / あめ の ひ.",
                    "て (dan): いって / たかくて / しずか で / あめ で.",
                    "と おもう: いく と おもう / たかい と おもう / しずか だ と おもう / あめ だ と おもう.",
                    "でしょう / かもしれない: いく でしょう / たかい でしょう / しずか でしょう / あめ でしょう.",
                    "から (karena): いく から / たかい から / しずか だ から / あめ だ から.",
                    "ので / のに: いく ので / たかい ので / しずか な ので / あめ な ので.",
                    "んです: いく んです / たかい んです / しずか な んです / あめ な んです.",
                    "とき: いく とき / たかい とき / しずか な とき / あめ の とき.",
                    "はず: いく はず / たかい はず / しずか な はず / あめ の はず.",
                    "ようだ / みたい / らしい: いく ようだ / たかい ようだ / しずか な ようだ / あめ の ようだ.",
                    "そうだ (katanya): いく そうだ / たかい そうだ / しずか だ そうだ / あめ だ そうだ.",
                    "そう (kelihatannya): いき そう / たか そう / しずか そう (kata benda tidak bisa).",
                    "すぎる (terlalu): いき すぎる / たか すぎる / しずか すぎる (kata benda tidak bisa).",
                    "なる (menjadi): いく ように なる / たかく なる / しずか に なる / あめ に なる.",
                    "ば / なら (jika): いけば / たかければ / しずか なら / あめ なら.",
                    "たら (jika): いったら / たかかったら / しずか だったら / あめ だったら.",
                    "ても (meskipun): いっても / たかくても / しずか でも / あめ でも."
                )
            ),
            ModulSection(
                title = "Menggabungkan Kalimat",
                points = listOf(
                    "Dua kalimat pendek bisa digabung menjadi satu kalimat panjang dengan kata sambung di akhir kalimat pertama.",
                    "～て / ～くて / ～で = dan / lalu.",
                    "～が / ～けど = tetapi.",
                    "～から / ～ので = karena.",
                    "～し、～し = lagi pula (menyebutkan beberapa alasan).",
                    "～のに = padahal.",
                    "～ながら = sambil."
                ),
                examples = listOf(
                    "ごはんを たべて、ねました。 (gohan o tabete, nemashita.) — Makan lalu tidur.",
                    "やすくて おいしいです。 (yasukute oishii desu.) — Murah dan enak.",
                    "たかいですが、べんりです。 (takai desu ga, benri desu.) — Mahal, tetapi praktis.",
                    "いきたいけど、じかんが ない。 (ikitai kedo, jikan ga nai.) — Ingin pergi, tapi tidak ada waktu.",
                    "つかれたから、やすみます。 (tsukareta kara, yasumimasu.) — Karena lelah, saya istirahat.",
                    "ひろいし、きれいだし、いい へやです。 (hiroi shi, kirei da shi, ii heya desu.) — Luas, bersih pula, kamar yang bagus.",
                    "やくそくしたのに、こなかった。 (yakusoku shita noni, konakatta.) — Padahal sudah janji, dia tidak datang."
                )
            ),
            ModulSection(
                title = "Membangun Kalimat Langkah demi Langkah",
                points = listOf(
                    "Mulai dari satu kata, lalu tambahkan penjelas satu per satu. Ingat: penjelas selalu di depan kata yang dijelaskan.",
                    "Contoh dari kata benda: ほん (hon — buku).",
                    "Tambah です: ほんです。 ((Ini) buku.)",
                    "Tambah kata sifat: あたらしい ほんです。 ((Ini) buku baru.)",
                    "Tambah topik: これは あたらしい ほんです。 (Ini buku baru.)",
                    "Tambah keterangan waktu dan penjelas: これは きのう かった あたらしい ほんです。 (Ini buku baru yang dibeli kemarin.)",
                    "Tambah tempat: これは きのう えきの まえの みせで かった あたらしい ほんです。 (Ini buku baru yang dibeli kemarin di toko depan stasiun.)"
                )
            ),
            ModulSection(
                title = "Kalimat Deskripsi dan Perbandingan",
                points = listOf(
                    "N1 は N2 が adj = N1 (topik) yang N2-nya ...",
                    "N1 は N2 より adj = N1 lebih ... daripada N2.",
                    "N1 は N2 ほど adj-negatif = N1 tidak se-... N2.",
                    "N1 と N2 と どちらが adj = mana yang lebih ..."
                ),
                examples = listOf(
                    "ぞうは はなが ながいです。 (zou wa hana ga nagai desu.) — Gajah, belalainya panjang.",
                    "リナさんは めが おおきいです。 (rinasan wa me ga ookii desu.) — Mata Rina-san besar.",
                    "きょうは きのうより さむいです。 (kyou wa kinou yori samui desu.) — Hari ini lebih dingin daripada kemarin.",
                    "バスは でんしゃほど はやくないです。 (basu wa densha hodo hayakunai desu.) — Bus tidak secepat kereta.",
                    "なつと ふゆと どちらが すきですか。 (natsu to fuyu to dochira ga suki desu ka.) — Musim panas dan musim dingin, mana yang lebih disukai?"
                )
            ),
            ModulSection(
                title = "Latihan Membuat Kalimat",
                points = listOf(
                    "1. Jadikan kalimat sopan: ゆうめい + レストラン + これ.",
                    "2. Ubah ke negatif lampau: あの えいがは こわいです.",
                    "3. Gabungkan dengan bentuk て: この へやは せまいです / くらいです.",
                    "4. Gabungkan: たなかさんは いしゃです / 40さいです.",
                    "5. Jadikan kata keterangan: Tolong bicara pelan (しずか).",
                    "6. Terjemahkan: Sudah menjadi hangat (あたたかい).",
                    "7. Terjemahkan: Kue yang dibuat ibu enak.",
                    "Kunci jawaban ada di halaman 19 modul ini."
                )
            )
        )
    ),
    Modul(
        id = 4,
        title = "Modul 4: Rangkuman Golongan Kata Kerja 1, 2, 3",
        subtitle = "Pengertian • Ciri • Daftar Contoh • Cara Menentukan Golongan • Perubahan Bentuk",
        description = "Semua tentang kata kerja golongan 1 (godan), golongan 2 (ichidan), dan golongan 3 (tidak beraturan): ciri, daftar contoh, cara menentukan golongan, tabel perubahan, dan pasangan transitif-intransitif.",
        sections = listOf(
            ModulSection(
                title = "Pengertian Kata Kerja dan Golongannya",
                points = listOf(
                    "Kata kerja bahasa Jepang terbagi menjadi tiga golongan. Golongan menentukan cara kata kerja berubah bentuk (ます, ない, て, た, dan seterusnya).",
                    "Golongan 1 (godan): golongan dengan anggota paling banyak.",
                    "Golongan 2 (ichidan): kata kerja berakhiran -iru / -eru.",
                    "Golongan 3 (tidak beraturan): hanya する, くる, dan kata benda + する."
                )
            ),
            ModulSection(
                title = "Golongan 1 (Godan)",
                points = listOf(
                    "Pengertian dan ciri: bentuk kamus berakhiran salah satu dari 9 bunyi: う・く・ぐ・す・つ・ぬ・ぶ・む・る.",
                    "Jika berakhiran る, bunyi sebelum る adalah a, u, atau o (とる, つくる, わかる).",
                    "Dalam bentuk ます, bunyi sebelum ます berakhiran -i: かきます, のみます, まちます.",
                    "Perubahan 5 baris bunyi: huruf terakhir berpindah baris sesuai bentuk yang dituju. Baris -a untuk bentuk ない, -i untuk ます, -u untuk kamus, -e untuk bisa / ば, -o untuk ajakan.",
                    "Contoh perubahan: う menjadi わ (かわない), い (かいます), う (かう), え (かえる), お (かおう); く menjadi か (かかない), き (かきます), く (かく), け (かける), こ (かこう); ぐ menjadi が (およがない), ぎ (およぎます), ぐ (およぐ), げ (およげる), ご (およごう); す menjadi さ (はなさない), し (はなします), す (はなす), せ (はなせる), そ (はなそう); つ menjadi た (またない), ち (まちます), つ (まつ), て (まてる), と (まとう); ぬ menjadi な (しなない), に (しにます), ぬ (しぬ), ね (しねる), の (しのう); ぶ menjadi ば (あそばない), び (あそびます), ぶ (あそぶ), べ (あそべる), ぼ (あそぼう); む menjadi ま (のまない), み (のみます), む (のむ), め (のめる), も (のもう); る menjadi ら (とらない), り (とります), る (とる), れ (とれる), ろ (とろう).",
                    "Catatan: akhiran う berubah menjadi わ (bukan あ) pada bentuk ない: かう menjadi かわない.",
                    "Ada pengecualian: beberapa kata kerja berakhiran -iru / -eru tetap masuk Golongan 1, bukan Golongan 2 — lihat daftar pengecualian di modul ini."
                ),
                examples = listOf(
                    "かう / かいます — membeli",
                    "あう / あいます — bertemu",
                    "つかう / つかいます — memakai",
                    "あらう / あらいます — mencuci",
                    "うたう / うたいます — menyanyi",
                    "かく / かきます — menulis",
                    "のむ / のみます — minum",
                    "まつ / まちます — menunggu",
                    "およぐ / およぎます — berenang",
                    "はなす / はなします — berbicara"
                )
            ),
            ModulSection(
                title = "Golongan 2 (Ichidan)",
                points = listOf(
                    "Pengertian dan ciri: kata kerja berakhiran -iru atau -eru dengan bunyi i atau e sebelum る. Cara mengubahnya paling mudah: buang る, lalu tambah akhiran bentuk yang dituju.",
                    "Daftar contoh -eru dan -iru ada di modul ini.",
                    "Contoh kalimat dengan kata kerja Golongan 2 juga ada di modul ini."
                ),
                examples = listOf(
                    "たべる / たべます — makan",
                    "みる / みます — melihat",
                    "ねる / ねます — tidur",
                    "おきる / おきます — bangun"
                )
            ),
            ModulSection(
                title = "Golongan 3 (Tidak Beraturan)",
                points = listOf(
                    "Pengertian dan ciri: hanya する (melakukan), くる (datang), dan kata benda + する (misalnya べんきょうする, belajar). Bentuknya tidak mengikuti pola Golongan 1 atau 2.",
                    "Daftar contoh dan contoh kalimat ada di modul ini."
                ),
                examples = listOf(
                    "する / します — melakukan",
                    "くる / きます — datang",
                    "べんきょうする / べんきょうします — belajar"
                )
            ),
            ModulSection(
                title = "Cara Menentukan Golongan",
                points = listOf(
                    "Dari bentuk kamus: 1) Apakah する, くる, atau kata benda + する? Ya, berarti Golongan 3.",
                    "2) Apakah akhirannya BUKAN る (う く ぐ す つ ぬ ぶ む)? Ya, berarti Golongan 1.",
                    "3) Berakhiran る. Bunyi sebelum る adalah a / u / o (-aru, -uru, -oru)? Ya, berarti Golongan 1.",
                    "4) Bunyi sebelum る adalah i / e (-iru, -eru)? Berarti Golongan 2, kecuali kata yang ada di daftar pengecualian (masuk Golongan 1).",
                    "Dari bentuk ます: 1) Apakah します, きます (datang), atau kata benda + します? Ya, berarti Golongan 3.",
                    "2) Bunyi sebelum ます berakhiran -e (たべます, みます)? Ya, berarti Golongan 2.",
                    "3) Bunyi sebelum ます berakhiran -i? Berarti Golongan 1."
                )
            ),
            ModulSection(
                title = "Tabel Perubahan Lengkap per Golongan",
                points = listOf(
                    "Tabel perubahan lengkap per golongan ada di modul ini, termasuk rumus bentuk て / た Golongan 1.",
                    "Bentuk lampau biasa (た) dibuat dengan aturan yang sama seperti bentuk て: かいて menjadi かいた, のんで menjadi のんだ."
                )
            ),
            ModulSection(
                title = "Pasangan Transitif dan Intransitif",
                points = listOf(
                    "Banyak kata kerja punya pasangan: intransitif (terjadi sendiri, memakai が) dan transitif (dilakukan seseorang, memakai を). Pasangan ini sering berbeda golongan.",
                    "ドアが あく (Golongan 1) — ドアを あける (Golongan 2): terbuka / membuka.",
                    "ドアが しまる (Golongan 1) — ドアを しめる (Golongan 2): tertutup / menutup.",
                    "でんきが つく (Golongan 1) — でんきを つける (Golongan 2): menyala / menyalakan.",
                    "でんきが きえる (Golongan 2) — でんきを けす (Golongan 1): padam / mematikan.",
                    "じゅぎょうが はじまる (Golongan 1) — じゅぎょうを はじめる (Golongan 2): dimulai / memulai.",
                    "パソコンが こわれる (Golongan 2) — パソコンを こわす (Golongan 1): rusak / merusak.",
                    "びょうきが なおる (Golongan 1) — びょうきを なおす (Golongan 1): sembuh / menyembuhkan.",
                    "ひとが でる (Golongan 2) — ごみを だす (Golongan 1): keluar / mengeluarkan.",
                    "ひとが はいる (Golongan 1) — ものを いれる (Golongan 2): masuk / memasukkan."
                )
            ),
            ModulSection(
                title = "Latihan",
                points = listOf(
                    "Latihan menentukan golongan dan mengubah bentuk kata kerja ada di halaman 16 modul ini."
                )
            )
        )
    ),
    Modul(
        id = 5,
        title = "Modul 5: Rangkuman Ungkapan Singkat Sehari-hari",
        subtitle = "Salam • Respon • Perasaan • Toko • Kantor • Bahasa Gaul • Peribahasa • 200+ Ungkapan",
        description = "Lebih dari 200 ungkapan singkat bahasa Jepang yang paling sering dipakai sehari-hari, dikelompokkan berdasarkan situasi. Setiap ungkapan dilengkapi romaji, arti, kapan dipakai, dan tingkat kesopanannya.",
        sections = listOf(
            ModulSection(
                title = "Cara Memakai Rangkuman Ini",
                points = listOf(
                    "Ungkapan dikelompokkan berdasarkan situasi, supaya mudah dicari saat dibutuhkan.",
                    "Setiap ungkapan dilengkapi romaji, arti, kapan dipakai, dan tingkat kesopanannya.",
                    "Label kesopanan: Sopan dipakai ke orang baru, atasan, guru, dan pelanggan; Biasa aman di hampir semua situasi; Santai hanya untuk teman dekat dan keluarga."
                )
            ),
            ModulSection(
                title = "Salam dan Sapaan",
                points = listOf(
                    "Dipakai setiap hari. Ganti ke bentuk santai hanya dengan teman dekat dan keluarga."
                ),
                examples = listOf(
                    "おはよう ございます (ohayou gozaimasu) — Selamat pagi (sopan, pagi sampai sekitar jam 10, juga saat mulai kerja)",
                    "おはよう (ohayou) — Pagi! (santai, ke teman / keluarga)",
                    "こんにちは (konnichi wa) — Selamat siang / Halo (biasa, siang sampai sore)",
                    "こんばんは (konban wa) — Selamat malam (biasa, sapaan malam hari)",
                    "おやすみなさい (oyasuminasai) — Selamat tidur (sopan, sebelum tidur / berpisah malam)",
                    "おやすみ (oyasumi) — Met tidur (santai)",
                    "さようなら (sayounara) — Selamat tinggal (biasa, berpisah lama / formal di sekolah)",
                    "じゃ、また (ja, mata) — Sampai jumpa (santai, berpisah dengan teman)",
                    "また あした (mata ashita) — Sampai besok (santai)",
                    "じゃあね / またね (jaane / matane) — Dah! / Sampai nanti (sangat santai)",
                    "おひさしぶりです (ohisashiburi desu) — Lama tidak bertemu (sopan)",
                    "ひさしぶり！ (hisashiburi!) — Lama nggak ketemu! (santai, ke teman)",
                    "おげんきですか (ogenki desu ka) — Apa kabar? (sopan)",
                    "げんき？ (genki?) — Sehat? (santai, ke teman)",
                    "おかげさまで (okagesamade) — Berkat doa Anda, saya baik (sopan, menjawab kabar)"
                )
            ),
            ModulSection(
                title = "Perkenalan",
                points = listOf(
                    "Ungkapan untuk pertemuan pertama dan memperkenalkan diri."
                ),
                examples = listOf(
                    "はじめまして (hajimemashite) — Salam kenal (sopan, pertemuan pertama)",
                    "～と もうします (~ to moushimasu) — Nama saya ~ (sopan, sangat sopan)",
                    "～です (~ desu) — Saya ~ (biasa, memperkenalkan diri)",
                    "～から きました (~ kara kimashita) — Saya datang dari ~ (biasa, menyebut asal)",
                    "よろしく おねがいします (yoroshiku onegaishimasu) — Mohon bantuannya / Senang berkenalan (sopan, akhir perkenalan)"
                )
            ),
            ModulSection(
                title = "Terima Kasih dan Maaf",
                points = listOf(
                    "Ungkapan terima kasih dan permintaan maaf, dari yang paling sopan sampai santai."
                ),
                examples = listOf(
                    "ありがとう ございます (arigatou gozaimasu) — Terima kasih (sopan)",
                    "もうしわけ ありません (moushiwake arimasen) — Mohon maaf sebesar-besarnya (sopan, bisnis / kesalahan serius)",
                    "しつれいします (shitsureishimasu) — Permisi (sopan, masuk / keluar ruangan)",
                    "ごめん (gomen) — Sori (santai)"
                )
            ),
            ModulSection(
                title = "Jawaban dan Respon Singkat (Aizuchi)",
                points = listOf(
                    "Respon singkat untuk menanggapi lawan bicara."
                ),
                examples = listOf(
                    "しょうち しました (shouchi shimashita) — Baik, dimengerti (sopan, bisnis)",
                    "かしこまりました (kashikomarimashita) — Baik, akan saya lakukan (sopan, pelayan ke tamu / sangat sopan)",
                    "わかった (wakatta) — Oke, ngerti (santai)"
                )
            ),
            ModulSection(
                title = "Permintaan, Tawaran dan Izin",
                points = listOf(
                    "Ungkapan untuk meminta, menawarkan, dan meminta izin dengan sopan."
                ),
                examples = listOf(
                    "いっしょに どうですか (issho ni dou desu ka) — Bagaimana kalau bersama? (sopan, mengajak)",
                    "～を ひとつ おねがいします (~ o hitotsu onegaishimasu) — ~ satu, tolong (sopan, memesan)",
                    "おねがいします (onegaishimasu) — Tolong / mohon bantuannya (sopan)"
                )
            ),
            ModulSection(
                title = "Perasaan dan Emosi",
                points = listOf(
                    "Ungkapan perasaan sehari-hari, dari senang sampai marah dan lelah."
                ),
                examples = listOf(
                    "うれしい！ (ureshii!) — Senang! (santai, gembira)",
                    "たのしい！ (tanoshii!) — Seru! / Menyenangkan! (santai)",
                    "つかれた (tsukareta) — Capek (santai)",
                    "ねむい (nemui) — Ngantuk (santai)",
                    "むかつく (mukatsuku) — Nyebelin (santai, marah, kasar)"
                )
            ),
            ModulSection(
                title = "Semangat, Doa dan Ucapan Selamat",
                points = listOf(
                    "Ucapan selamat dan penyemangat untuk berbagai momen."
                ),
                examples = listOf(
                    "あけまして おめでとう ございます (akemashite omedetou gozaimasu) — Selamat Tahun Baru (sopan, awal Januari)",
                    "ごけっこん おめでとう ございます (gokekkon omedetou gozaimasu) — Selamat menikah (sopan)",
                    "ごうかく おめでとう (goukaku omedetou) — Selamat atas kelulusan ujian (santai)",
                    "ドンマイ (donmai) — Nggak apa-apa (santai, menghibur setelah gagal)"
                )
            ),
            ModulSection(
                title = "Di Rumah",
                points = listOf(
                    "Ungkapan rutin dalam keluarga Jepang saat keluar dan pulang rumah."
                ),
                examples = listOf(
                    "いってきます (ittekimasu) — Saya berangkat (biasa, keluar rumah)",
                    "いってらっしゃい (itterasshai) — Hati-hati di jalan (biasa, yang di rumah menjawab)",
                    "ただいま (tadaima) — Saya pulang (biasa, masuk rumah)"
                )
            ),
            ModulSection(
                title = "Di Toko dan Restoran",
                points = listOf(
                    "Ungkapan yang dipakai saat berbelanja dan makan di luar."
                ),
                examples = listOf(
                    "いらっしゃいませ (irasshaimase) — Selamat datang (sopan, diucapkan pegawai, tidak perlu dijawab)",
                    "すみません！ (sumimasen!) — Permisi! (sopan, memanggil pelayan)",
                    "これを ください (kore o kudasai) — Saya mau ini (biasa)",
                    "メニューを ください (menyuu o kudasai) — Minta menunya (biasa)",
                    "おすすめは なんですか (osusume wa nan desu ka) — Rekomendasinya apa? (sopan)",
                    "いくらですか (ikura desu ka) — Berapa harganya? (biasa)",
                    "おかいけい おねがいします (okaikei onegaishimasu) — Tolong bonnya / Minta bayar (sopan)",
                    "カードで いいですか (kaado de ii desu ka) — Boleh pakai kartu? (sopan)"
                )
            ),
            ModulSection(
                title = "Bertanya Jalan dan Keadaan Darurat",
                points = listOf(
                    "Ungkapan penting saat tersesat atau butuh bantuan di jalan."
                ),
                examples = listOf(
                    "～は どこですか (~ wa doko desu ka) — ~ di mana? (biasa)",
                    "トイレは どこですか (toire wa doko desu ka) — Toilet di mana? (biasa)",
                    "みちに まよいました (michi ni mayoimashita) — Saya tersesat (biasa)"
                )
            ),
            ModulSection(
                title = "Di Kantor, Sekolah dan Telepon",
                points = listOf(
                    "Ungkapan sopan untuk dunia kerja, sekolah, dan telepon."
                ),
                examples = listOf(
                    "しつれいします (shitsureishimasu) — Permisi, masuk ruangan (sopan)",
                    "おさきに しつれいします (osaki ni shitsureishimasu) — Saya pulang duluan (sopan, pulang kantor lebih dulu)",
                    "おせわに なって おります (osewa ni natte orimasu) — Terima kasih atas kerja samanya (sopan, pembuka email / telepon bisnis)",
                    "おつかれさまです (otsukaresama desu) — Terima kasih atas kerja kerasnya (sopan, di kantor)"
                )
            ),
            ModulSection(
                title = "Bahasa Santai Anak Muda",
                points = listOf(
                    "Hanya untuk teman sebaya. Jangan dipakai ke atasan, guru, atau orang yang baru dikenal."
                ),
                examples = listOf(
                    "まじ / まじで (maji / majide) — Serius / Beneran (santai)",
                    "めっちゃ (metcha) — Banget (santai, contoh: めっちゃ おいしい = enak banget)",
                    "ガチ (gachi) — Beneran / Serius banget (santai)"
                )
            ),
            ModulSection(
                title = "Cinta dan Persahabatan",
                points = listOf(
                    "Ungkapan perasaan sayang dan persahabatan."
                ),
                examples = listOf(
                    "すきです (suki desu) — Saya suka kamu (biasa, menyatakan perasaan)",
                    "だいすき (daisuki) — Sayang banget / Suka banget (santai)",
                    "あいして いる (aishite iru) — Aku cinta kamu (santai, sangat dalam, jarang dipakai)"
                )
            ),
            ModulSection(
                title = "Kata Seru dan Kata Pengisi",
                points = listOf(
                    "Kata pendek untuk reaksi spontan atau mengisi jeda saat berpikir."
                ),
                examples = listOf(
                    "あっ (a) — Ah! (santai, sadar sesuatu)",
                    "えっ？ (e?) — Hah? / Eh? (santai, terkejut / tidak dengar)",
                    "おっ (o) — Oh! (santai, terkejut)"
                )
            ),
            ModulSection(
                title = "Peribahasa Pendek Populer (ことわざ)",
                points = listOf(
                    "Peribahasa Jepang yang singkat dan sering dikutip, cocok untuk motivasi."
                ),
                examples = listOf(
                    "ななころび やおき (nanakorobi yaoki) — Jatuh tujuh kali, bangkit delapan kali. Makna: jangan pernah menyerah.",
                    "さるも きから おちる (saru mo ki kara ochiru) — Monyet pun bisa jatuh dari pohon. Makna: ahli pun bisa salah.",
                    "いそがば まわれ (isogaba maware) — Kalau terburu-buru, ambillah jalan memutar. Makna: cara yang pelan tapi aman lebih cepat sampai."
                )
            )
        )
    ),
    Modul(
        id = 6,
        title = "Modul 6: Kumpulan Hafalan Kosakata Lengkap",
        subtitle = "Kata Kerja • Kata Sifat い / な • Kata Benda • Kata Keterangan • 627 Kata",
        description = "Kumpulan hafalan kosakata dasar (setara JLPT N5–N4) yang paling sering dipakai, lengkap dengan romaji dan arti bahasa Indonesia: 627 kata total.",
        sections = listOf(
            ModulSection(
                title = "Cara Menghafal dengan Modul Ini",
                points = listOf(
                    "Modul ini berisi kosakata dasar (setara JLPT N5–N4) yang paling sering dipakai, lengkap dengan romaji dan arti bahasa Indonesia.",
                    "Isi modul: kata kerja 183 kata (bentuk ます + bentuk kamus + golongan), kata sifat 113 kata (い-adjektiva dan な-adjektiva), kata benda 307 kata (16 kategori tema), kata keterangan 24 kata. Total 627 kata.",
                    "Tips menghafal: hafalkan 10–15 kata per hari. Ulangi kata kemarin sebelum menambah kata baru.",
                    "Tutup kolom arti dengan kertas, baca kata Jepangnya, tebak artinya, lalu cek. Setelah lancar, lakukan sebaliknya.",
                    "Beri tanda centang pada kata yang sudah hafal."
                )
            ),
            ModulSection(
                title = "Kata Kerja (183 kata)",
                points = listOf(
                    "Kolom pertama adalah bentuk ます (sopan), kolom kedua bentuk kamus. Golongan menentukan cara mengubah kata kerja (lihat Modul 4).",
                    "Golongan 1: 96 kata. Golongan 2: 54 kata. Golongan 3: 33 kata."
                ),
                examples = listOf(
                    "あいます / あう (aimasu / au) — bertemu",
                    "あきます / あく (akimasu / aku) — terbuka",
                    "あそびます / あそぶ (asobimasu / asobu) — bermain",
                    "あらいます / あらう (araimasu / arau) — mencuci",
                    "あります / ある (arimasu / aru) — ada (benda)",
                    "あるきます / あるく (arukimasu / aruku) — berjalan",
                    "たべます / たべる (tabemasu / taberu) — makan",
                    "みます / みる (mimasu / miru) — melihat",
                    "します / する (shimasu / suru) — melakukan",
                    "きます / くる (kimasu / kuru) — datang"
                )
            ),
            ModulSection(
                title = "Kata Sifat (113 kata)",
                points = listOf(
                    "Kata sifat い: 73 kata. Berakhiran い. Negatif: い menjadi くない (たかい menjadi たかくない). Pengecualian: いい menjadi よくない.",
                    "Kata sifat な: 40 kata. Memakai な sebelum kata benda dan です / だ sebagai predikat."
                ),
                examples = listOf(
                    "あおい (aoi) — biru",
                    "あかい (akai) — merah",
                    "あかるい (akarui) — terang / ceria",
                    "あたたかい (atatakai) — hangat",
                    "あたらしい (atarashii) — baru",
                    "すごい (sugoi) — hebat",
                    "すずしい (suzushii) — sejuk",
                    "すっぱい (suppai) — asam",
                    "すばらしい (subarashii) — luar biasa",
                    "せまい (semai) — sempit",
                    "しずか (shizuka) — tenang",
                    "きれい (kirei) — cantik / bersih"
                )
            ),
            ModulSection(
                title = "Kata Benda (307 kata, 16 kategori)",
                points = listOf(
                    "Kata benda dikelompokkan dalam 16 kategori tema: Orang dan Pekerjaan; Keluarga; Anggota Tubuh dan Kesehatan; Makanan dan Minuman; Rumah dan Benda Sehari-hari; Pakaian; Tempat dan Bangunan; Transportasi dan Jalan; Alam, Cuaca dan Musim; Hewan; Waktu; Sekolah dan Pekerjaan; Hobi dan Kegiatan; Warna; Arah dan Posisi; Lain-lain."
                )
            ),
            ModulSection(
                title = "Kata Keterangan (24 kata)",
                points = listOf(
                    "Kata keterangan yang sering dipakai untuk menjelaskan cara, waktu, dan jumlah."
                ),
                examples = listOf(
                    "とても (totemo) — sangat",
                    "すこし / ちょっと (sukoshi / chotto) — sedikit",
                    "たくさん (takusan) — banyak",
                    "よく (yoku) — sering / dengan baik",
                    "いつも (itsumo) — selalu",
                    "ときどき (tokidoki) — kadang-kadang",
                    "ゆっくり (yukkuri) — pelan-pelan",
                    "はやく (hayaku) — cepat-cepat",
                    "いっしょに (issho ni) — bersama",
                    "ひとりで (hitori de) — sendirian",
                    "たぶん (tabun) — mungkin",
                    "きっと (kitto) — pasti"
                )
            )
        )
    ),
    Modul(
        id = 7,
        title = "Modul 7: Kumpulan Kanji JLPT N5 dan N4",
        subtitle = "Onyomi • Kunyomi • Arti • Contoh Kata • Latihan Membaca • 283 Kanji",
        description = "Kanji level N5 dan N4 beserta cara baca dan artinya: N5 101 kanji dan N4 182 kanji tambahan, total 283 kanji, lengkap dengan contoh kata dan latihan membaca.",
        sections = listOf(
            ModulSection(
                title = "Mengenal Kanji",
                points = listOf(
                    "Kanji adalah huruf yang berasal dari Tiongkok. Setiap kanji punya makna, tidak hanya bunyi. Contoh: 山 = gunung, 川 = sungai.",
                    "Kebanyakan kanji punya dua cara baca. On'yomi (おんよみ): bunyi Tiongkok, biasanya dipakai di kata gabungan 2 kanji, ditulis di modul ini dengan katakana. Contoh: 水 dibaca スイ dalam 水曜日 (すいようび).",
                    "Kun'yomi (くんよみ): bunyi asli Jepang, biasanya saat kanji berdiri sendiri, ditulis dengan hiragana. Contoh: 水 dibaca みず saat berdiri sendiri.",
                    "Huruf dalam kurung pada kun'yomi adalah okurigana (hiragana yang ditulis setelah kanji): た(べる) menjadi 食べる.",
                    "Tanda — berarti tidak ada bacaan yang umum dipakai di level ini.",
                    "Daftar ini mengikuti daftar kanji N5 dan N4 yang umum dipakai untuk persiapan JLPT. Sejak 2010 JLPT tidak lagi menerbitkan daftar resmi, jadi isi antar-sumber bisa sedikit berbeda.",
                    "Cara belajar: hafalkan arti dan contoh kata-nya dulu. Kata lebih mudah diingat daripada bacaan kanji satu per satu."
                ),
                examples = listOf(
                    "山 (yama) — gunung",
                    "川 (kawa) — sungai",
                    "水 — みず (mizu, air) / スイ (sui, dalam 水曜日 suiyoubi)"
                )
            ),
            ModulSection(
                title = "Kanji N5 (101 kanji)",
                points = listOf(
                    "Kanji N5 di modul ini berjumlah 101, dikelompokkan dalam 8 tema: Angka dan Uang; Hari dan Waktu; Orang dan Sekolah; Arah dan Posisi; Alam dan Tempat; Kata Kerja; Kata Sifat; Anggota Tubuh.",
                    "Setiap kanji dilengkapi on'yomi, kun'yomi, arti, dan contoh kata."
                ),
                examples = listOf(
                    "一 — イチ、イツ / ひと(つ) — satu. Contoh: 一つ ひとつ (hitotsu) — satu buah",
                    "二 — ニ / ふた(つ) — dua. Contoh: 二人 ふたり (futari) — dua orang",
                    "三 — サン / みっ(つ) — tiga. Contoh: 三月 さんがつ (sangatsu) — Maret",
                    "四 — シ / よん、よ、よっ(つ) — empat. Contoh: 四時 よじ (yoji) — jam 4"
                )
            ),
            ModulSection(
                title = "Kanji N4 (182 kanji tambahan)",
                points = listOf(
                    "Kanji N4 di modul ini berjumlah 182 kanji tambahan, sehingga total dengan N5 menjadi 283 kanji.",
                    "Dikelompokkan dalam 8 tema: Keluarga dan Orang; Tubuh dan Kesehatan; Waktu dan Musim; Tempat dan Bangunan; Makanan dan Benda; Belajar dan Budaya; Kata Kerja; Kata Sifat dan Lainnya.",
                    "Setiap kanji dilengkapi on'yomi, kun'yomi, arti, dan contoh kata, sama seperti bagian N5."
                )
            ),
            ModulSection(
                title = "Latihan Membaca Kanji",
                points = listOf(
                    "Latihan membaca kanji ada di halaman 20 modul ini. Kerjakan tanpa melihat daftar, lalu cek dengan kunci jawaban.",
                    "Kunci jawaban ada di halaman 21 modul ini."
                )
            )
        )
    ),
    Modul(
        id = 8,
        title = "Modul 8: Bentuk Waktu — Sekarang, Lampau dan Akan Datang",
        subtitle = "Kata Kerja • Kata Sifat い / な • Kata Benda • Keterangan Waktu • Latihan",
        description = "Cara mengubah kalimat ke sekarang, lampau, dan akan datang: bentuk sopan dan biasa untuk kata kerja, kata sifat, dan kata benda, plus keterangan waktu.",
        sections = listOf(
            ModulSection(
                title = "Konsep Waktu dalam Bahasa Jepang",
                points = listOf(
                    "Bahasa Jepang hanya punya 2 bentuk waktu pada kata: non-lampau (dipakai untuk sekarang dan akan datang) dan lampau.",
                    "Tidak ada bentuk khusus 'akan' seperti will dalam bahasa Inggris. Masa depan ditunjukkan oleh keterangan waktu (あした, らいしゅう, dan sebagainya) atau konteks.",
                    "Perubahan waktu terjadi di akhir kalimat: pada kata kerja, kata sifat, atau です.",
                    "Bentuk non-lampau (～ます / kamus) dipakai untuk sekarang (kebiasaan / fakta) DAN akan datang. Bentuk lampau (～ました / ～た) dipakai untuk yang sudah terjadi."
                )
            ),
            ModulSection(
                title = "Kata Kerja",
                points = listOf(
                    "Bentuk sopan (～ます): sekarang / akan — かきます, のみます, たべます, みます, します, きます; negatif — かきません, のみません, たべません, みません, しません, きません; lampau — かきました, のみました, たべました, みました, しました, きました; lampau negatif — かきませんでした, のみませんでした, たべませんでした, みませんでした, しませんでした, きませんでした.",
                    "Bentuk biasa (santai): sekarang / akan — かく, のむ, たべる, みる, する, くる; negatif — かかない, のまない, たべない, みない, しない, こない; lampau — かいた, のんだ, たべた, みた, した, きた; lampau negatif — かかなかった, のまなかった, たべなかった, みなかった, しなかった, こなかった.",
                    "Contoh kata kerja per golongan: かく (Golongan 1), のむ (Golongan 1), たべる (Golongan 2), みる (Golongan 2), する (Golongan 3), くる (Golongan 3).",
                    "Bentuk lampau biasa (た) dibuat dengan aturan yang sama seperti bentuk て: かいて menjadi かいた, のんで menjadi のんだ.",
                    "Pemakaian: sekarang untuk kebiasaan / fakta memakai V-ます / V-る."
                ),
                examples = listOf(
                    "まいあさ コーヒーを のみます。 (maiasa koohii o nomimasu.) — Setiap pagi saya minum kopi. (sekarang / kebiasaan)"
                )
            ),
            ModulSection(
                title = "Kata Sifat い",
                points = listOf(
                    "Cara mengubah: い menjadi くない (negatif), い menjadi かった (lampau). Pengecualian: いい menjadi よくない dan よかった.",
                    "Sekarang / akan (sopan): たかい です. Biasa: たかい. Arti: mahal.",
                    "Sekarang / akan negatif (sopan): たかくない です. Biasa: たかくない. Arti: tidak mahal.",
                    "Lampau (sopan): たかかった です. Biasa: たかかった. Arti: dulu mahal.",
                    "Lampau negatif (sopan): たかくなかった です. Biasa: たかくなかった. Arti: dulu tidak mahal.",
                    "Akan menjadi (sopan): たかく なります. Biasa: たかく なる. Arti: akan menjadi mahal.",
                    "Sudah menjadi (sopan): たかく なりました. Biasa: たかく なった. Arti: sudah menjadi mahal.",
                    "Perkiraan (sopan): たかい でしょう. Biasa: たかい だろう. Arti: mungkin mahal."
                ),
                examples = listOf(
                    "きょうは あついです。 (kyou wa atsui desu.) — Hari ini panas. (sekarang)",
                    "あしたも あついでしょう。 (ashita mo atsui deshou.) — Besok mungkin juga panas. (akan)",
                    "きのうは あつかったです。 (kinou wa atsukatta desu.) — Kemarin panas. (lampau)",
                    "せんしゅうは さむくなかったです。 (senshuu wa samukunakatta desu.) — Minggu lalu tidak dingin. (lampau negatif)",
                    "だんだん すずしく なります。 (dandan suzushiku narimasu.) — Akan berangsur-angsur menjadi sejuk.",
                    "いい / よい menjadi よかったです。 — Pengecualian: いい menjadi よかった (bagus, lampau)"
                )
            ),
            ModulSection(
                title = "Kata Sifat な",
                points = listOf(
                    "Berubah seperti kata benda: です menjadi でした, じゃ ありません menjadi じゃ ありませんでした.",
                    "Sekarang / akan (sopan): しずか です. Biasa: しずか だ. Arti: tenang.",
                    "Sekarang / akan negatif (sopan): しずか じゃ ありません. Biasa: しずか じゃ ない. Arti: tidak tenang.",
                    "Lampau (sopan): しずか でした. Biasa: しずか だった. Arti: dulu tenang.",
                    "Lampau negatif (sopan): しずか じゃ ありませんでした. Biasa: しずか じゃ なかった. Arti: dulu tidak tenang.",
                    "Akan menjadi (sopan): しずか に なります. Biasa: しずか に なる. Arti: akan menjadi tenang.",
                    "Sudah menjadi (sopan): しずか に なりました. Biasa: しずか に なった. Arti: sudah menjadi tenang."
                )
            ),
            ModulSection(
                title = "Kata Benda",
                points = listOf(
                    "Kata benda berubah pada です / だ, sama seperti kata sifat な: sekarang です, lampau でした, negatif じゃ ありません, lampau negatif じゃ ありませんでした.",
                    "Perkiraan masa depan memakai でしょう: あしたは あめでしょう (besok mungkin hujan)."
                ),
                examples = listOf(
                    "きのうは あめでした。 (kinou wa ame deshita.) — Kemarin hujan. (lampau)",
                    "きょうは あめです。 (kyou wa ame desu.) — Hari ini hujan. (sekarang)",
                    "あしたは あめでしょう。 (ashita wa ame deshou.) — Besok mungkin hujan. (akan datang)"
                )
            ),
            ModulSection(
                title = "Keterangan Waktu",
                points = listOf(
                    "Keterangan waktu menentukan apakah kalimat non-lampau berarti sekarang atau akan datang.",
                    "Hari: lampau きのう (kemarin), おととい (kemarin lusa); sekarang きょう (hari ini); akan datang あした (besok), あさって (lusa).",
                    "Pagi: lampau きのうの あさ (kemarin pagi); sekarang けさ (tadi pagi); akan datang あしたの あさ (besok pagi).",
                    "Malam: lampau ゆうべ (tadi malam); sekarang こんばん (malam ini); akan datang あしたの ばん (besok malam).",
                    "Minggu: lampau せんしゅう (minggu lalu); sekarang こんしゅう (minggu ini); akan datang らいしゅう (minggu depan).",
                    "Bulan: lampau せんげつ (bulan lalu); sekarang こんげつ (bulan ini); akan datang らいげつ (bulan depan).",
                    "Tahun: lampau きょねん (tahun lalu), おととし (2 tahun lalu); sekarang ことし (tahun ini); akan datang らいねん (tahun depan), さらいねん (2 tahun lagi).",
                    "Setiap: まいにち / まいしゅう / まいつき / まいとし (setiap hari / minggu / bulan / tahun).",
                    "Modul ini juga membahas keterangan waktu lainnya dan kapan memakai partikel に (halaman 10–11)."
                )
            ),
            ModulSection(
                title = "Satu Kalimat dalam 3 Waktu",
                points = listOf(
                    "Bandingkan bagaimana kalimat yang sama berubah dari lampau ke sekarang ke akan datang.",
                    "Kata kerja: きのう べんきょうしました。 (Kemarin belajar.) — いま べんきょうして います。 (Sekarang sedang belajar.) — あした べんきょうします。 (Besok akan belajar.)",
                    "Kata sifat い: きのうは さむかったです。 (Kemarin dingin.) — きょうは さむいです。 (Hari ini dingin.) — あしたは さむいでしょう。 (Besok mungkin dingin.)",
                    "Kata sifat な: せんしゅうは ひまでした。 (Minggu lalu senggang.) — こんしゅうは ひまです。 (Minggu ini senggang.) — らいしゅうは ひまに なります。 (Minggu depan akan senggang.)",
                    "Kata benda: きのうは あめでした。 (Kemarin hujan.) — きょうは あめです。 (Hari ini hujan.) — あしたは あめでしょう。 (Besok mungkin hujan.)"
                )
            ),
            ModulSection(
                title = "Latihan",
                points = listOf(
                    "Latihan mengubah kalimat ke sekarang, lampau, dan akan datang ada di halaman 13 modul ini.",
                    "Kunci jawaban ada di halaman 14 modul ini."
                )
            )
        )
    )
)
