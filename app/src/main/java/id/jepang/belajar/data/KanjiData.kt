package id.jepang.belajar.data

data class Kanji(
    val kanji: String,
    val meaning: String,
    val onReading: String,
    val kunReading: String,
    val exampleWord: String,
    val exampleReading: String,
    val exampleMeaning: String
)

fun kanjiForLevel(level: JlptLevel): List<Kanji> = when (level) {
    JlptLevel.N5 -> kanjiN5
    JlptLevel.N4 -> kanjiN4
    JlptLevel.N3 -> kanjiN3
    JlptLevel.N2 -> kanjiN2
    JlptLevel.N1 -> kanjiN1
}

val kanjiN5 = listOf(
    Kanji("日", "hari / matahari", "ニチ・ジツ", "ひ・か", "日本", "にほん", "Jepang"),
    Kanji("月", "bulan", "ゲツ・ガツ", "つき", "月曜日", "げつようび", "Senin"),
    Kanji("火", "api", "カ", "ひ", "火曜日", "かようび", "Selasa"),
    Kanji("水", "air", "スイ", "みず", "水曜日", "すいようび", "Rabu"),
    Kanji("木", "pohon", "モク・ボク", "き", "木曜日", "もくようび", "Kamis"),
    Kanji("金", "emas / uang", "キン・コン", "かね", "お金", "おかね", "uang"),
    Kanji("土", "tanah", "ド・ト", "つち", "土曜日", "どようび", "Sabtu"),
    Kanji("山", "gunung", "サン", "やま", "山", "やま", "gunung"),
    Kanji("川", "sungai", "セン", "かわ", "川", "かわ", "sungai"),
    Kanji("田", "sawah", "デン", "た", "田んぼ", "たんぼ", "sawah"),
    Kanji("人", "orang", "ジン・ニン", "ひと", "日本人", "にほんじん", "orang Jepang"),
    Kanji("口", "mulut", "コウ・ク", "くち", "口", "くち", "mulut"),
    Kanji("手", "tangan", "シュ", "て", "手紙", "てがみ", "surat"),
    Kanji("足", "kaki", "ソク", "あし", "足", "あし", "kaki"),
    Kanji("目", "mata", "モク", "め", "目", "め", "mata"),
    Kanji("耳", "telinga", "ジ", "みみ", "耳", "みみ", "telinga"),
    Kanji("大", "besar", "ダイ・タイ", "おお", "大きい", "おおきい", "besar"),
    Kanji("小", "kecil", "ショウ", "ちい", "小さい", "ちいさい", "kecil"),
    Kanji("中", "tengah / dalam", "チュウ", "なか", "中国", "ちゅうごく", "Tiongkok"),
    Kanji("上", "atas", "ジョウ", "うえ", "上手", "じょうず", "pintar")
)

val kanjiN4 = listOf(
    Kanji("会", "bertemu", "カイ", "あ", "会社", "かいしゃ", "perusahaan"),
    Kanji("社", "perusahaan", "シャ", "やしろ", "社会", "しゃかい", "masyarakat"),
    Kanji("電", "listrik", "デン", "-", "電車", "でんしゃ", "kereta"),
    Kanji("車", "kendaraan", "シャ", "くるま", "車", "くるま", "mobil"),
    Kanji("駅", "stasiun", "エキ", "-", "駅", "えき", "stasiun"),
    Kanji("店", "toko", "テン", "みせ", "店", "みせ", "toko"),
    Kanji("買", "membeli", "バイ", "か", "買う", "かう", "membeli"),
    Kanji("売", "menjual", "バイ", "う", "売る", "うる", "menjual"),
    Kanji("食", "makan", "ショク", "た・く", "食べる", "たべる", "makan"),
    Kanji("飲", "minum", "イン", "の", "飲む", "のむ", "minum"),
    Kanji("行", "pergi", "コウ・ギョウ", "い・ゆ", "行く", "いく", "pergi"),
    Kanji("来", "datang", "ライ", "く・こ", "来る", "くる", "datang"),
    Kanji("見", "melihat", "ケン", "み", "見る", "みる", "melihat"),
    Kanji("聞", "mendengar", "ブン・モン", "き", "聞く", "きく", "mendengar"),
    Kanji("話", "bicara", "ワ", "はな", "話す", "はなす", "berbicara"),
    Kanji("読", "membaca", "ドク", "よ", "読む", "よむ", "membaca"),
    Kanji("書", "menulis", "ショ", "か", "書く", "かく", "menulis"),
    Kanji("時", "waktu", "ジ", "とき", "時間", "じかん", "waktu"),
    Kanji("間", "antara", "カン・ケン", "あいだ", "時間", "じかん", "waktu"),
    Kanji("今", "sekarang", "コン・キン", "いま", "今", "いま", "sekarang")
)

val kanjiN3 = listOf(
    Kanji("経", "melalui / pengalaman", "ケイ・キョウ", "へ", "経験", "けいけん", "pengalaman"),
    Kanji("験", "percobaan / ujian", "ケン", "-", "経験", "けいけん", "pengalaman"),
    Kanji("問", "tanya / masalah", "モン", "と", "問題", "もんだい", "masalah"),
    Kanji("題", "topik", "ダイ", "-", "問題", "もんだい", "masalah"),
    Kanji("決", "memutuskan", "ケツ", "き", "決める", "きめる", "memutuskan"),
    Kanji("定", "menetapkan", "テイ・ジョウ", "さだ", "予定", "よてい", "rencana"),
    Kanji("予", "sebelumnya", "ヨ", "あらかじ", "予定", "よてい", "rencana"),
    Kanji("約", "janji / kira-kira", "ヤク", "-", "約束", "やくそく", "janji"),
    Kanji("束", "ikat", "ソク", "たば", "約束", "やくそく", "janji"),
    Kanji("連", "menghubungkan", "レン", "つら", "連絡", "れんらく", "menghubungi"),
    Kanji("絡", "melilit", "ラク", "から", "連絡", "れんらく", "menghubungi"),
    Kanji("相", "saling", "ソウ・ショウ", "あい", "相談", "そうだん", "konsultasi"),
    Kanji("談", "berbicara", "ダン", "-", "相談", "そうだん", "konsultasi"),
    Kanji("計", "mengukur / rencana", "ケイ", "はか", "計画", "けいかく", "rencana"),
    Kanji("画", "gambar / rencana", "ガ・カク", "-", "計画", "けいかく", "rencana"),
    Kanji("努", "berusaha", "ド", "つと", "努力", "どりょく", "usaha"),
    Kanji("力", "kekuatan", "リョク・リキ", "ちから", "努力", "どりょく", "usaha"),
    Kanji("成", "menjadi / berhasil", "セイ・ジョウ", "な", "成功", "せいこう", "keberhasilan"),
    Kanji("功", "prestasi", "コウ・ク", "-", "成功", "せいこう", "keberhasilan"),
    Kanji("失", "kehilangan / gagal", "シツ", "うしな", "失敗", "しっぱい", "kegagalan")
)

val kanjiN2 = listOf(
    Kanji("実", "nyata / melaksanakan", "ジツ", "みの", "実施", "じっし", "pelaksanaan"),
    Kanji("施", "melaksanakan", "シ・セ", "ほどこ", "実施", "じっし", "pelaksanaan"),
    Kanji("検", "memeriksa", "ケン", "-", "検討", "けんとう", "pertimbangan"),
    Kanji("討", "membahas", "トウ", "う", "検討", "けんとう", "pertimbangan"),
    Kanji("提", "mengajukan", "テイ", "さ", "提案", "ていあん", "usulan"),
    Kanji("案", "rencana / usulan", "アン", "-", "提案", "ていあん", "usulan"),
    Kanji("報", "melaporkan", "ホウ", "-", "報告", "ほうこく", "laporan"),
    Kanji("告", "memberitahu", "コク", "つ", "報告", "ほうこく", "laporan"),
    Kanji("契", "kontrak", "ケイ", "ちぎ", "契約", "けいやく", "kontrak"),
    Kanji("約", "janji", "ヤク", "-", "契約", "けいやく", "kontrak"),
    Kanji("責", "tanggung jawab", "セキ", "せ", "責任", "せきにん", "tanggung jawab"),
    Kanji("任", "tugas", "ニン", "まか", "責任", "せきにん", "tanggung jawab"),
    Kanji("義", "kewajiban / kebenaran", "ギ", "-", "義務", "ぎむ", "kewajiban"),
    Kanji("務", "tugas", "ム", "つと", "義務", "ぎむ", "kewajiban"),
    Kanji("権", "hak / kekuasaan", "ケン・ゴン", "-", "権利", "けんり", "hak"),
    Kanji("利", "keuntungan", "リ", "き", "権利", "けんり", "hak"),
    Kanji("法", "hukum", "ホウ", "-", "法律", "ほうりつ", "hukum"),
    Kanji("律", "aturan", "リツ", "-", "法律", "ほうりつ", "hukum"),
    Kanji("経", "ekonomi / melalui", "ケイ", "へ", "経済", "けいざい", "ekonomi"),
    Kanji("済", "selesai / ekonomi", "サイ・セイ", "す", "経済", "けいざい", "ekonomi")
)

val kanjiN1 = listOf(
    Kanji("曖", "ambigu", "アイ", "-", "曖昧", "あいまい", "ambigu"),
    Kanji("昧", "gelap / tidak jelas", "マイ", "-", "曖昧", "あいまい", "ambigu"),
    Kanji("顕", "nyata", "ケン", "あらわ", "顕著", "けんちょ", "nyata"),
    Kanji("著", "terkenal / nyata", "チョ", "あらわ", "顕著", "けんちょ", "nyata"),
    Kanji("懸", "menggantung / khawatir", "ケン", "か", "懸念", "けねん", "kekhawatiran"),
    Kanji("念", "pikiran", "ネン", "-", "懸念", "けねん", "kekhawatiran"),
    Kanji("促", "mendorong", "ソク", "うなが", "促進", "そくしん", "mendorong"),
    Kanji("進", "maju", "シン", "すす", "促進", "そくしん", "mendorong"),
    Kanji("抑", "menahan", "ヨク", "おさ", "抑制", "よくせい", "menahan"),
    Kanji("制", "mengatur", "セイ", "-", "抑制", "よくせい", "menahan"),
    Kanji("履", "melaksanakan / memakai", "リ", "は", "履行", "りこう", "melaksanakan"),
    Kanji("行", "pergi / melaksanakan", "コウ", "い", "履行", "りこう", "melaksanakan"),
    Kanji("承", "menerima / menyetujui", "ショウ", "うけたまわ", "承諾", "しょうだく", "persetujuan"),
    Kanji("諾", "menyetujui", "ダク", "-", "承諾", "しょうだく", "persetujuan"),
    Kanji("妥", "kompromi / sesuai", "ダ", "-", "妥協", "だきょう", "kompromi"),
    Kanji("協", "kerja sama", "キョウ", "-", "妥協", "だきょう", "kompromi"),
    Kanji("矛", "tombak", "ム・ボウ", "ほこ", "矛盾", "むじゅん", "kontradiksi"),
    Kanji("盾", "perisai", "ジュン", "たて", "矛盾", "むじゅん", "kontradiksi"),
    Kanji("偏", "condong / berat sebelah", "ヘン", "かたよ", "偏見", "へんけん", "prasangka"),
    Kanji("見", "melihat", "ケン", "み", "偏見", "へんけん", "prasangka")
)
