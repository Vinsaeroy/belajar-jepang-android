package id.jepang.belajar.data

data class Kana(val kana: String, val romaji: String)

val hiraganaBasic = listOf(
    Kana("あ", "a"), Kana("い", "i"), Kana("う", "u"), Kana("え", "e"), Kana("お", "o"),
    Kana("か", "ka"), Kana("き", "ki"), Kana("く", "ku"), Kana("け", "ke"), Kana("こ", "ko"),
    Kana("さ", "sa"), Kana("し", "shi"), Kana("す", "su"), Kana("せ", "se"), Kana("そ", "so"),
    Kana("た", "ta"), Kana("ち", "chi"), Kana("つ", "tsu"), Kana("て", "te"), Kana("と", "to"),
    Kana("な", "na"), Kana("に", "ni"), Kana("ぬ", "nu"), Kana("ね", "ne"), Kana("の", "no"),
    Kana("は", "ha"), Kana("ひ", "hi"), Kana("ふ", "fu"), Kana("へ", "he"), Kana("ほ", "ho"),
    Kana("ま", "ma"), Kana("み", "mi"), Kana("む", "mu"), Kana("め", "me"), Kana("も", "mo"),
    Kana("や", "ya"), Kana("ゆ", "yu"), Kana("よ", "yo"),
    Kana("ら", "ra"), Kana("り", "ri"), Kana("る", "ru"), Kana("れ", "re"), Kana("ろ", "ro"),
    Kana("わ", "wa"), Kana("を", "wo"), Kana("ん", "n")
)

val hiraganaDakuten = listOf(
    Kana("が", "ga"), Kana("ぎ", "gi"), Kana("ぐ", "gu"), Kana("げ", "ge"), Kana("ご", "go"),
    Kana("ざ", "za"), Kana("じ", "ji"), Kana("ず", "zu"), Kana("ぜ", "ze"), Kana("ぞ", "zo"),
    Kana("だ", "da"), Kana("ぢ", "ji"), Kana("づ", "zu"), Kana("で", "de"), Kana("ど", "do"),
    Kana("ば", "ba"), Kana("び", "bi"), Kana("ぶ", "bu"), Kana("べ", "be"), Kana("ぼ", "bo"),
    Kana("ぱ", "pa"), Kana("ぴ", "pi"), Kana("ぷ", "pu"), Kana("ぺ", "pe"), Kana("ぽ", "po")
)

val hiraganaYouon = listOf(
    Kana("きゃ", "kya"), Kana("きゅ", "kyu"), Kana("きょ", "kyo"),
    Kana("しゃ", "sha"), Kana("しゅ", "shu"), Kana("しょ", "sho"),
    Kana("ちゃ", "cha"), Kana("ちゅ", "chu"), Kana("ちょ", "cho"),
    Kana("にゃ", "nya"), Kana("にゅ", "nyu"), Kana("にょ", "nyo"),
    Kana("ひゃ", "hya"), Kana("ひゅ", "hyu"), Kana("ひょ", "hyo"),
    Kana("みゃ", "mya"), Kana("みゅ", "myu"), Kana("みょ", "myo"),
    Kana("りゃ", "rya"), Kana("りゅ", "ryu"), Kana("りょ", "ryo"),
    Kana("ぎゃ", "gya"), Kana("ぎゅ", "gyu"), Kana("ぎょ", "gyo"),
    Kana("じゃ", "ja"), Kana("じゅ", "ju"), Kana("じょ", "jo"),
    Kana("ぢゃ", "ja"), Kana("ぢゅ", "ju"), Kana("ぢょ", "jo"),
    Kana("びゃ", "bya"), Kana("びゅ", "byu"), Kana("びょ", "byo"),
    Kana("ぴゃ", "pya"), Kana("ぴゅ", "pyu"), Kana("ぴょ", "pyo")
)

val katakanaBasic = listOf(
    Kana("ア", "a"), Kana("イ", "i"), Kana("ウ", "u"), Kana("エ", "e"), Kana("オ", "o"),
    Kana("カ", "ka"), Kana("キ", "ki"), Kana("ク", "ku"), Kana("ケ", "ke"), Kana("コ", "ko"),
    Kana("サ", "sa"), Kana("シ", "shi"), Kana("ス", "su"), Kana("セ", "se"), Kana("ソ", "so"),
    Kana("タ", "ta"), Kana("チ", "chi"), Kana("ツ", "tsu"), Kana("テ", "te"), Kana("ト", "to"),
    Kana("ナ", "na"), Kana("ニ", "ni"), Kana("ヌ", "nu"), Kana("ネ", "ne"), Kana("ノ", "no"),
    Kana("ハ", "ha"), Kana("ヒ", "hi"), Kana("フ", "fu"), Kana("ヘ", "he"), Kana("ホ", "ho"),
    Kana("マ", "ma"), Kana("ミ", "mi"), Kana("ム", "mu"), Kana("メ", "me"), Kana("モ", "mo"),
    Kana("ヤ", "ya"), Kana("ユ", "yu"), Kana("ヨ", "yo"),
    Kana("ラ", "ra"), Kana("リ", "ri"), Kana("ル", "ru"), Kana("レ", "re"), Kana("ロ", "ro"),
    Kana("ワ", "wa"), Kana("ヲ", "wo"), Kana("ン", "n")
)

val katakanaDakuten = listOf(
    Kana("ガ", "ga"), Kana("ギ", "gi"), Kana("グ", "gu"), Kana("ゲ", "ge"), Kana("ゴ", "go"),
    Kana("ザ", "za"), Kana("ジ", "ji"), Kana("ズ", "zu"), Kana("ゼ", "ze"), Kana("ゾ", "zo"),
    Kana("ダ", "da"), Kana("ヂ", "ji"), Kana("ヅ", "zu"), Kana("デ", "de"), Kana("ド", "do"),
    Kana("バ", "ba"), Kana("ビ", "bi"), Kana("ブ", "bu"), Kana("ベ", "be"), Kana("ボ", "bo"),
    Kana("パ", "pa"), Kana("ピ", "pi"), Kana("プ", "pu"), Kana("ペ", "pe"), Kana("ポ", "po")
)

val katakanaYouon = listOf(
    Kana("キャ", "kya"), Kana("キュ", "kyu"), Kana("キョ", "kyo"),
    Kana("シャ", "sha"), Kana("シュ", "shu"), Kana("ショ", "sho"),
    Kana("チャ", "cha"), Kana("チュ", "chu"), Kana("チョ", "cho"),
    Kana("ニャ", "nya"), Kana("ニュ", "nyu"), Kana("ニョ", "nyo"),
    Kana("ヒャ", "hya"), Kana("ヒュ", "hyu"), Kana("ヒョ", "hyo"),
    Kana("ミャ", "mya"), Kana("ミュ", "myu"), Kana("ミョ", "myo"),
    Kana("リャ", "rya"), Kana("リュ", "ryu"), Kana("リョ", "ryo"),
    Kana("ギャ", "gya"), Kana("ギュ", "gyu"), Kana("ギョ", "gyo"),
    Kana("ジャ", "ja"), Kana("ジュ", "ju"), Kana("ジョ", "jo"),
    Kana("ヂャ", "ja"), Kana("ヂュ", "ju"), Kana("ヂョ", "jo"),
    Kana("ビャ", "bya"), Kana("ビュ", "byu"), Kana("ビョ", "byo"),
    Kana("ピャ", "pya"), Kana("ピュ", "pyu"), Kana("ピョ", "pyo")
)

// ---------------------------------------------------------------------------
// Tabel Gojuuon — urutan WAJIB, per baris a-i-u-e-o.
// Baris = konsonan (a, ka, sa, ta, na, ha, ma, ya, ra, wa), kolom = vokal.
// Sel kosong = null (mis. baris ya: i dan e kosong; baris wa: i, u, e kosong).
// Dakuten dan youon dipisah dari tabel utama dan mengikuti pola baris yang sama.
// ---------------------------------------------------------------------------

val hiraganaGojuonRows: List<List<Kana?>> = listOf(
    listOf(Kana("あ", "a"), Kana("い", "i"), Kana("う", "u"), Kana("え", "e"), Kana("お", "o")),
    listOf(Kana("か", "ka"), Kana("き", "ki"), Kana("く", "ku"), Kana("け", "ke"), Kana("こ", "ko")),
    listOf(Kana("さ", "sa"), Kana("し", "shi"), Kana("す", "su"), Kana("せ", "se"), Kana("そ", "so")),
    listOf(Kana("た", "ta"), Kana("ち", "chi"), Kana("つ", "tsu"), Kana("て", "te"), Kana("と", "to")),
    listOf(Kana("な", "na"), Kana("に", "ni"), Kana("ぬ", "nu"), Kana("ね", "ne"), Kana("の", "no")),
    listOf(Kana("は", "ha"), Kana("ひ", "hi"), Kana("ふ", "fu"), Kana("へ", "he"), Kana("ほ", "ho")),
    listOf(Kana("ま", "ma"), Kana("み", "mi"), Kana("む", "mu"), Kana("め", "me"), Kana("も", "mo")),
    listOf(Kana("や", "ya"), null, Kana("ゆ", "yu"), null, Kana("よ", "yo")),
    listOf(Kana("ら", "ra"), Kana("り", "ri"), Kana("る", "ru"), Kana("れ", "re"), Kana("ろ", "ro")),
    listOf(Kana("わ", "wa"), null, null, null, Kana("を", "wo"))
)
val hiraganaGojuonRowLabels = listOf("a", "ka", "sa", "ta", "na", "ha", "ma", "ya", "ra", "wa")
val hiraganaN = Kana("ん", "n")

val katakanaGojuonRows: List<List<Kana?>> = listOf(
    listOf(Kana("ア", "a"), Kana("イ", "i"), Kana("ウ", "u"), Kana("エ", "e"), Kana("オ", "o")),
    listOf(Kana("カ", "ka"), Kana("キ", "ki"), Kana("ク", "ku"), Kana("ケ", "ke"), Kana("コ", "ko")),
    listOf(Kana("サ", "sa"), Kana("シ", "shi"), Kana("ス", "su"), Kana("セ", "se"), Kana("ソ", "so")),
    listOf(Kana("タ", "ta"), Kana("チ", "chi"), Kana("ツ", "tsu"), Kana("テ", "te"), Kana("ト", "to")),
    listOf(Kana("ナ", "na"), Kana("ニ", "ni"), Kana("ヌ", "nu"), Kana("ネ", "ne"), Kana("ノ", "no")),
    listOf(Kana("ハ", "ha"), Kana("ヒ", "hi"), Kana("フ", "fu"), Kana("ヘ", "he"), Kana("ホ", "ho")),
    listOf(Kana("マ", "ma"), Kana("ミ", "mi"), Kana("ム", "mu"), Kana("メ", "me"), Kana("モ", "mo")),
    listOf(Kana("ヤ", "ya"), null, Kana("ユ", "yu"), null, Kana("ヨ", "yo")),
    listOf(Kana("ラ", "ra"), Kana("リ", "ri"), Kana("ル", "ru"), Kana("レ", "re"), Kana("ロ", "ro")),
    listOf(Kana("ワ", "wa"), null, null, null, Kana("ヲ", "wo"))
)
val katakanaN = Kana("ン", "n")

val hiraganaDakutenRows: List<List<Kana?>> = listOf(
    listOf(Kana("が", "ga"), Kana("ぎ", "gi"), Kana("ぐ", "gu"), Kana("げ", "ge"), Kana("ご", "go")),
    listOf(Kana("ざ", "za"), Kana("じ", "ji"), Kana("ず", "zu"), Kana("ぜ", "ze"), Kana("ぞ", "zo")),
    listOf(Kana("だ", "da"), Kana("ぢ", "ji"), Kana("づ", "zu"), Kana("で", "de"), Kana("ど", "do")),
    listOf(Kana("ば", "ba"), Kana("び", "bi"), Kana("ぶ", "bu"), Kana("べ", "be"), Kana("ぼ", "bo")),
    listOf(Kana("ぱ", "pa"), Kana("ぴ", "pi"), Kana("ぷ", "pu"), Kana("ぺ", "pe"), Kana("ぽ", "po"))
)
val dakutenRowLabels = listOf("ga", "za", "da", "ba", "pa")

val katakanaDakutenRows: List<List<Kana?>> = listOf(
    listOf(Kana("ガ", "ga"), Kana("ギ", "gi"), Kana("グ", "gu"), Kana("ゲ", "ge"), Kana("ゴ", "go")),
    listOf(Kana("ザ", "za"), Kana("ジ", "ji"), Kana("ズ", "zu"), Kana("ゼ", "ze"), Kana("ゾ", "zo")),
    listOf(Kana("ダ", "da"), Kana("ヂ", "ji"), Kana("ヅ", "zu"), Kana("デ", "de"), Kana("ド", "do")),
    listOf(Kana("バ", "ba"), Kana("ビ", "bi"), Kana("ブ", "bu"), Kana("ベ", "be"), Kana("ボ", "bo")),
    listOf(Kana("パ", "pa"), Kana("ピ", "pi"), Kana("プ", "pu"), Kana("ペ", "pe"), Kana("ポ", "po"))
)

val hiraganaYouonRows: List<List<Kana?>> = listOf(
    listOf(Kana("きゃ", "kya"), null, Kana("きゅ", "kyu"), null, Kana("きょ", "kyo")),
    listOf(Kana("しゃ", "sha"), null, Kana("しゅ", "shu"), null, Kana("しょ", "sho")),
    listOf(Kana("ちゃ", "cha"), null, Kana("ちゅ", "chu"), null, Kana("ちょ", "cho")),
    listOf(Kana("にゃ", "nya"), null, Kana("にゅ", "nyu"), null, Kana("にょ", "nyo")),
    listOf(Kana("ひゃ", "hya"), null, Kana("ひゅ", "hyu"), null, Kana("ひょ", "hyo")),
    listOf(Kana("みゃ", "mya"), null, Kana("みゅ", "myu"), null, Kana("みょ", "myo")),
    listOf(Kana("りゃ", "rya"), null, Kana("りゅ", "ryu"), null, Kana("りょ", "ryo")),
    listOf(Kana("ぎゃ", "gya"), null, Kana("ぎゅ", "gyu"), null, Kana("ぎょ", "gyo")),
    listOf(Kana("じゃ", "ja"), null, Kana("じゅ", "ju"), null, Kana("じょ", "jo")),
    listOf(Kana("ぢゃ", "ja"), null, Kana("ぢゅ", "ju"), null, Kana("ぢょ", "jo")),
    listOf(Kana("びゃ", "bya"), null, Kana("びゅ", "byu"), null, Kana("びょ", "byo")),
    listOf(Kana("ぴゃ", "pya"), null, Kana("ぴゅ", "pyu"), null, Kana("ぴょ", "pyo"))
)
val youonRowLabels = listOf("kya", "sha", "cha", "nya", "hya", "mya", "rya", "gya", "ja", "ja (ぢ)", "bya", "pya")

val katakanaYouonRows: List<List<Kana?>> = listOf(
    listOf(Kana("キャ", "kya"), null, Kana("キュ", "kyu"), null, Kana("キョ", "kyo")),
    listOf(Kana("シャ", "sha"), null, Kana("シュ", "shu"), null, Kana("ショ", "sho")),
    listOf(Kana("チャ", "cha"), null, Kana("チュ", "chu"), null, Kana("チョ", "cho")),
    listOf(Kana("ニャ", "nya"), null, Kana("ニュ", "nyu"), null, Kana("ニョ", "nyo")),
    listOf(Kana("ヒャ", "hya"), null, Kana("ヒュ", "hyu"), null, Kana("ヒョ", "hyo")),
    listOf(Kana("ミャ", "mya"), null, Kana("ミュ", "myu"), null, Kana("ミョ", "myo")),
    listOf(Kana("リャ", "rya"), null, Kana("リュ", "ryu"), null, Kana("リョ", "ryo")),
    listOf(Kana("ギャ", "gya"), null, Kana("ギュ", "gyu"), null, Kana("ギョ", "gyo")),
    listOf(Kana("ジャ", "ja"), null, Kana("ジュ", "ju"), null, Kana("ジョ", "jo")),
    listOf(Kana("ヂャ", "ja"), null, Kana("ヂュ", "ju"), null, Kana("ヂョ", "jo")),
    listOf(Kana("ビャ", "bya"), null, Kana("ビュ", "byu"), null, Kana("ビョ", "byo")),
    listOf(Kana("ピャ", "pya"), null, Kana("ピュ", "pyu"), null, Kana("ピョ", "pyo"))
)

// ---------------------------------------------------------------------------
// Kana khusus — BUKAN bagian tabel gojuuon, jadi ditampilkan terpisah
// (bukan sebagai sel tabel dengan romaji yang menyesatkan).
// っ tidak punya bunyi sendiri: ia menggandakan konsonan berikutnya.
// ー memanjangkan vokal sebelumnya (terutama katakana).
// ---------------------------------------------------------------------------

data class SpecialKana(
    val kana: String,
    val name: String,
    val explanation: String,
    val example: String,
    val exampleReading: String,
    val speakText: String
)

val specialKanaList = listOf(
    SpecialKana(
        kana = "っ",
        name = "Tsu kecil (sokuon)",
        explanation = "Tidak berbunyi sendiri. Menggandakan konsonan berikutnya (jeda singkat sebelum konsonan).",
        example = "がっこう",
        exampleReading = "gakkō — sekolah",
        speakText = "がっこう"
    ),
    SpecialKana(
        kana = "ー",
        name = "Chōonpu (garis panjang)",
        explanation = "Memanjangkan vokal sebelumnya, terutama pada katakana.",
        example = "コーヒー",
        exampleReading = "kōhī — kopi",
        speakText = "コーヒー"
    ),
    SpecialKana(
        kana = "ゃ ゅ ょ",
        name = "Ya / yu / yo kecil",
        explanation = "Ditulis kecil setelah huruf -i untuk membentuk bunyi youon (lihat tabel Youon di atas).",
        example = "きゃ / しゅ / ちょ",
        exampleReading = "kya / shu / cho",
        speakText = "きゃ"
    )
)
