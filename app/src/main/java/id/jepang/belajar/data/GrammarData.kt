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
    Grammar("～たいです", "ingin melakukan sesuatu", "日本に行きたいです。", "Saya ingin pergi ke Jepang."),
    Grammar("～ない", "bentuk negatif kata kerja (kasual)", "私は肉を食べない。", "Saya tidak makan daging."),
    Grammar("～ません", "bentuk negatif sopan kata kerja", "肉を食べません。", "Saya tidak makan daging."),
    Grammar("～ました", "bentuk lampau sopan kata kerja", "昨日映画を見ました。", "Kemarin saya menonton film."),
    Grammar("～ではありません", "bukan (sopan, negatif dari ～です)", "私は学生ではありません。", "Saya bukan pelajar."),
    Grammar("～の", "penanda kepemilikan / penghubung kata benda", "これは私の本です。", "Ini buku saya."),
    Grammar("～も", "juga / pun", "私も行きます。", "Saya juga pergi."),
    Grammar("～から", "dari (waktu / tempat)", "学校は九時から始まります。", "Sekolah dimulai dari jam sembilan."),
    Grammar("～まで", "sampai / hingga", "九時まで勉強します。", "Saya belajar sampai jam sembilan."),
    Grammar("～が好き", "suka", "私は猫が好きです。", "Saya suka kucing."),
    Grammar("～てください", "tolong ... (permintaan sopan)", "待ってください。", "Tolong tunggu.")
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
    Grammar("～そうです", "kelihatannya / katanya", "雨が降りそうです。", "Kelihatannya akan hujan."),
    Grammar("～ておく", "melakukan sesuatu sebagai persiapan", "旅行の前にチケットを買っておきます。", "Sebelum perjalanan, saya membeli tiket dulu sebagai persiapan."),
    Grammar("～てあげる", "melakukan sesuatu untuk orang lain", "友達に本を貸してあげました。", "Saya meminjamkan buku kepada teman."),
    Grammar("～てもらう", "mendapat bantuan / meminta orang lain melakukan sesuatu", "友達に教えてもらいました。", "Saya diajari oleh teman."),
    Grammar("～てくれる", "seseorang melakukan sesuatu untuk saya", "友達が手伝ってくれました。", "Teman membantu saya."),
    Grammar("～ながら", "sambil melakukan sesuatu", "音楽を聞きながら勉強します。", "Saya belajar sambil mendengarkan musik."),
    Grammar("～し", "… dan … (menyebutkan alasan atau daftar)", "安いし、おいしいです。", "Murah dan enak."),
    Grammar("～ば", "jika (kondisional -ba)", "行けば分かります。", "Jika pergi, kamu akan paham."),
    Grammar("～んです", "penjelasan / penekanan (bentuk kasual ～のです)", "頭が痛いんです。", "Kepala saya sakit."),
    Grammar("～すぎる", "terlalu …", "食べすぎました。", "Saya makan terlalu banyak."),
    Grammar("～やすい", "mudah untuk …", "この本は読みやすいです。", "Buku ini mudah dibaca.")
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
    Grammar("～ことになる", "diputuskan / akhirnya menjadi", "来月引っ越すことになりました。", "Diputuskan saya pindah bulan depan."),
    Grammar("～ようにする", "berusaha / membiasakan agar …", "毎日運動するようにしています。", "Saya berusaha berolahraga setiap hari."),
    Grammar("～ことにする", "memutuskan untuk …", "来年日本に行くことにしました。", "Saya memutuskan pergi ke Jepang tahun depan."),
    Grammar("～わけではない", "bukan berarti …", "嫌いなわけではありません。", "Bukan berarti saya tidak suka."),
    Grammar("～とは限らない", "belum tentu …", "安いものがいいとは限りません。", "Barang murah belum tentu bagus."),
    Grammar("～おかげで", "berkat …", "先生のおかげで合格しました。", "Berkat guru, saya lulus."),
    Grammar("～せいで", "gara-gara / karena (bernada negatif)", "雨のせいで遅れました。", "Gara-gara hujan, saya terlambat."),
    Grammar("～くせに", "padahal … (bernada mengeluh)", "知っているくせに教えてくれません。", "Padahal tahu, dia tidak memberitahu saya."),
    Grammar("～うちに", "selagi / sebelum … berubah", "若いうちに勉強してください。", "Belajarlah selagi masih muda."),
    Grammar("～たびに", "setiap kali …", "会うたびに元気になります。", "Setiap kali bertemu, saya menjadi semangat."),
    Grammar("～っぽい", "seperti / terkesan …", "彼は怒りっぽいです。", "Dia mudah marah.")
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
    Grammar("～に反して", "bertentangan dengan", "予想に反して、成功しました。", "Bertentangan dengan perkiraan, berhasil."),
    Grammar("～にしたがって", "seiring dengan / sesuai dengan …", "計画にしたがって進めます。", "Kami maju sesuai rencana."),
    Grammar("～をきっかけに", "berawal dari / dipicu oleh …", "旅行をきっかけに日本語を勉強し始めました。", "Berawal dari perjalanan itu, saya mulai belajar bahasa Jepang."),
    Grammar("～に先立って", "sebelum … / mendahului …", "会議に先立って資料を配ります。", "Sebelum rapat, kami membagikan materi."),
    Grammar("～を中心に", "berpusat pada …", "東京を中心に活動しています。", "Kami beraktivitas berpusat di Tokyo."),
    Grammar("～にわたって", "selama / meliputi (jangka waktu atau wilayah)", "三か月にわたって調査しました。", "Kami melakukan survei selama tiga bulan."),
    Grammar("～にかけて", "menjelang / selama periode menuju …", "夜にかけて寒くなります。", "Menjelang malam, udara menjadi dingin."),
    Grammar("～をもとに", "berdasarkan …", "データをもとに報告します。", "Saya melaporkan berdasarkan data."),
    Grammar("～に応じて", "sesuai dengan / menanggapi …", "年齢に応じて内容を変えます。", "Kami mengubah isi sesuai usia."),
    Grammar("～にほかならない", "tidak lain adalah …", "これは努力の結果にほかなりません。", "Ini tidak lain adalah hasil usaha."),
    Grammar("～かねない", "bisa saja (terjadi hal yang tidak diinginkan)", "失敗しかねません。", "Bisa saja gagal.")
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
    Grammar("～に至っては", "sampai pada titik ...", "今に至っては遅いです。", "Sampai sekarang sudah terlambat."),
    Grammar("～すら", "bahkan … pun", "彼は名前すら知りません。", "Dia bahkan tidak tahu namanya."),
    Grammar("～さえ", "bahkan … pun", "子どもさえ知っています。", "Bahkan anak-anak pun tahu."),
    Grammar("～といっても", "walaupun dikatakan … / meskipun …", "日本語が話せるといっても、少しだけです。", "Meskipun dikatakan bisa berbahasa Jepang, hanya sedikit."),
    Grammar("～ものか", "mana mungkin … (penolakan retoris yang kuat)", "そんなものが信じられるものか。", "Mana mungkin hal seperti itu bisa dipercaya."),
    Grammar("～んばかり", "seolah-olah akan …", "彼は泣かんばかりに頼みました。", "Dia memohon seolah-olah akan menangis."),
    Grammar("～なり", "begitu … langsung …", "家に帰るなり寝ました。", "Begitu sampai di rumah, saya langsung tidur."),
    Grammar("～いかん", "tergantung pada …", "成功は努力いかんだ。", "Keberhasilan tergantung pada usaha."),
    Grammar("～ともあれ", "bagaimanapun juga", "ともあれ、やってみましょう。", "Bagaimanapun juga, mari kita coba."),
    Grammar("～てはじめて", "baru setelah …", "日本に来てはじめて分かりました。", "Baru setelah datang ke Jepang saya memahaminya."),
    Grammar("～にせよ", "baik … maupun … / sekalipun …", "行くにせよ行かないにせよ、連絡してください。", "Baik pergi maupun tidak, tolong beri kabar.")
)

val jlptTargets = mapOf(
    JlptLevel.N5 to "Target JLPT N5: ~800 kata • ~100 kanji",
    JlptLevel.N4 to "Target JLPT N4: ~1.500 kata • ~300 kanji",
    JlptLevel.N3 to "Target JLPT N3: ~3.700 kata • ~650 kanji",
    JlptLevel.N2 to "Target JLPT N2: ~6.000 kata • ~1.000 kanji",
    JlptLevel.N1 to "Target JLPT N1: ~10.000 kata • ~2.000 kanji"
)

val scopeNote = "Materi inti terseleksi: aplikasi ini berisi 400 kosakata inti, 200 kanji inti, dan 100 pola tata bahasa. Angka target JLPT di atas adalah target ujian secara keseluruhan, bukan isi aplikasi."
