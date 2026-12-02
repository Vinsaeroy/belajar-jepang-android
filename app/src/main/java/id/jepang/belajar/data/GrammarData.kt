package id.jepang.belajar.data

data class Grammar(
    val pattern: String,
    val meaning: String,
    val exampleJa: String,
    val exampleId: String
)

fun grammarForLevel(level: JlptLevel): List<Grammar> = when (level) {
    JlptLevel.N5 -> grammarN5
    JlptLevel.N4 -> grammarN4
    JlptLevel.N3 -> grammarN3
    JlptLevel.N2 -> grammarN2
    JlptLevel.N1 -> grammarN1
}

val grammarN5 = listOf(
    Grammar("～です", "adalah (sopan, kata benda / kata sifat -na)", "私は学生です。", "Saya adalah pelajar."),
    Grammar("～ます", "bentuk sopan kata kerja", "毎日勉強します。", "Saya belajar setiap hari."),
    Grammar("～は", "penanda topik", "これは本です。", "Ini adalah buku."),
    Grammar("～が", "penanda subjek", "雨が降ります。", "Hujan turun."),
    Grammar("～を", "penanda objek", "本を読みます。", "Saya membaca buku."),
    Grammar("～に", "ke / pada / di (waktu, tujuan)", "学校に行きます。", "Saya pergi ke sekolah."),
    Grammar("～へ", "ke (arah)", "日本へ行きます。", "Saya pergi ke Jepang."),
    Grammar("～で", "di / dengan (tempat, alat)", "図書館で勉強します。", "Saya belajar di perpustakaan."),
    Grammar("～と", "dan / dengan / bersama", "友達と話します。", "Saya berbicara dengan teman."),
    Grammar("～たいです", "ingin melakukan sesuatu", "日本に行きたいです。", "Saya ingin pergi ke Jepang.")
)

val grammarN4 = listOf(
    Grammar("～て形", "bentuk -te, untuk permintaan / menghubungkan", "本を読んでください。", "Tolong baca buku."),
    Grammar("～たことがあります", "pernah melakukan sesuatu", "日本に行ったことがあります。", "Saya pernah pergi ke Jepang."),
    Grammar("～なければなりません", "harus melakukan sesuatu", "勉強しなければなりません。", "Saya harus belajar."),
    Grammar("～てもいいです", "boleh melakukan sesuatu", "ここで写真を撮ってもいいです。", "Boleh mengambil foto di sini."),
    Grammar("～てはいけません", "tidak boleh melakukan sesuatu", "ここでタバコを吸ってはいけません。", "Tidak boleh merokok di sini."),
    Grammar("～たら", "jika / ketika (kondisional)", "雨が降ったら、行きません。", "Jika hujan, saya tidak pergi."),
    Grammar("～ので", "karena (alasan, sopan)", "疲れたので、寝ます。", "Karena lelah, saya tidur."),
    Grammar("～のに", "padahal / meskipun", "勉強したのに、試験に落ちました。", "Padahal sudah belajar, saya gagal ujian."),
    Grammar("～ように", "agar / supaya", "忘れないように書きます。", "Saya menulis agar tidak lupa."),
    Grammar("～そうです", "kelihatannya / katanya", "雨が降りそうです。", "Kelihatannya akan hujan.")
)

val grammarN3 = listOf(
    Grammar("～てしまう", "terlanjur / selesai tanpa sengaja", "宿題を忘れてしまいました。", "Saya terlanjur lupa PR."),
    Grammar("～てみる", "mencoba melakukan sesuatu", "食べてみてください。", "Coba makanlah."),
    Grammar("～ばかり", "hanya / baru saja", "今来たばかりです。", "Saya baru saja datang."),
    Grammar("～ところ", "sedang / baru saja / akan", "今食べているところです。", "Saya sedang makan."),
    Grammar("～わけ", "alasan / berarti", "行けないわけがあります。", "Ada alasan saya tidak bisa pergi."),
    Grammar("～はず", "seharusnya / pasti", "彼は来るはずです。", "Dia seharusnya datang."),
    Grammar("～べき", "seharusnya (kewajiban)", "約束を守るべきです。", "Kita seharusnya menepati janji."),
    Grammar("～つもり", "berniat / berencana", "日本に行くつもりです。", "Saya berniat pergi ke Jepang."),
    Grammar("～ため", "karena / untuk", "健康のために運動します。", "Saya berolahraga untuk kesehatan."),
    Grammar("～ことになる", "diputuskan / akhirnya menjadi", "来月引っ越すことになりました。", "Diputuskan saya pindah bulan depan.")
)

val grammarN2 = listOf(
    Grammar("～にすぎない", "hanyalah / tidak lebih dari", "これは意見にすぎません。", "Ini hanyalah pendapat."),
    Grammar("～に伴って", "seiring dengan", "成長に伴って、責任が増えます。", "Seiring pertumbuhan, tanggung jawab bertambah."),
    Grammar("～を問わず", "tanpa memandang / tidak peduli", "年齢を問わず参加できます。", "Bisa ikut tanpa memandang usia."),
    Grammar("～ざるを得ない", "terpaksa / tidak punya pilihan", "行かざるを得ません。", "Saya terpaksa pergi."),
    Grammar("～に越したことはない", "lebih baik ...", "早いことに越したことはありません。", "Lebih cepat lebih baik."),
    Grammar("～かねる", "sulit / tidak bisa", "お答えしかねます。", "Saya sulit menjawabnya."),
    Grammar("～得る", "bisa / mungkin", "起こり得ます。", "Mungkin terjadi."),
    Grammar("～に際して", "pada saat / ketika", "出発に際して、注意します。", "Pada saat berangkat, saya berhati-hati."),
    Grammar("～をめぐって", "seputar / mengenai", "問題をめぐって議論します。", "Kami berdiskusi seputar masalah itu."),
    Grammar("～に反して", "bertentangan dengan", "予想に反して、成功しました。", "Bertentangan dengan perkiraan, berhasil.")
)

val grammarN1 = listOf(
    Grammar("～を余儀なくされる", "terpaksa melakukan sesuatu", "中止を余儀なくされました。", "Saya terpaksa membatalkannya."),
    Grammar("～ならでは", "khas / hanya bisa ditemukan di", "日本ならではの文化です。", "Budaya yang khas Jepang."),
    Grammar("～にあたって", "ketika / dalam rangka", "新事業にあたって、調査します。", "Dalam rangka usaha baru, saya melakukan survei."),
    Grammar("～をもって", "dengan / pada saat", "本日をもって終了します。", "Berakhir pada hari ini."),
    Grammar("～に即して", "sesuai dengan / berdasarkan", "事実に即して判断します。", "Saya menilai berdasarkan fakta."),
    Grammar("～をよそに", "tanpa memedulikan", "批判をよそに進めました。", "Saya maju tanpa memedulikan kritik."),
    Grammar("～たところで", "meskipun ... pun", "謝ったところで遅いです。", "Meskipun meminta maaf, sudah terlambat."),
    Grammar("～にしては", "untuk ukuran ... / padahal", "初心者にしては上手です。", "Untuk ukuran pemula, dia pandai."),
    Grammar("～を皮切りに", "dimulai dengan ... sebagai awal", "東京を皮切りに全国を回ります。", "Dimulai dari Tokyo, kami berkeliling seluruh negeri."),
    Grammar("～に至っては", "sampai pada titik ...", "今に至っては遅いです。", "Sampai sekarang sudah terlambat.")
)

val jlptTargets = mapOf(
    JlptLevel.N5 to "Target JLPT N5: ~800 kata • ~100 kanji",
    JlptLevel.N4 to "Target JLPT N4: ~1.500 kata • ~300 kanji",
    JlptLevel.N3 to "Target JLPT N3: ~3.700 kata • ~650 kanji",
    JlptLevel.N2 to "Target JLPT N2: ~6.000 kata • ~1.000 kanji",
    JlptLevel.N1 to "Target JLPT N1: ~10.000 kata • ~2.000 kanji"
)

val scopeNote = "Materi inti terseleksi: aplikasi ini berisi 200 kosakata inti, 100+ kanji inti, dan 50 pola tata bahasa. Angka target JLPT di atas adalah target ujian secara keseluruhan, bukan isi aplikasi."
