# Audit kana + kuis — Belajar Jepang Android (native)
Tanggal audit: 2026-12-02, 15:11 WIB (08:11 UTC). APK belum ada (`app/build` belum terbentuk, belum ada file `.apk`); Gradle masih disiapkan main agent saat audit ini dibuat. Perbaikan di bawah sebaiknya masuk SEBELUM build APK, bukan sesudah.

**Update 2026-12-02 ~16:15 WIB: Fix A dan Fix B sudah diterapkan di kode** (`QuestionBank.kt`: `withShuffledOptions` + `questionsForLevel().map(::withShuffledOptions)`; `KanaScreen.kt`: bagian "Huruf yang Mirip"). Verifikasi: simulasi shuffle 1000x — jawaban benar tersebar 258/259/247/236 di posisi 0–3, bukan lagi selalu posisi 0; kurung/parens kedua file seimbang. APK tetap belum ada — build belum dicoba ulang.

## 1. Kana — TERVERIFIKASI BENAR (permintaan user 14:48 & 14:58 WIB)

Diperiksa langsung dari `app/src/main/java/id/jepang/belajar/data/KanaData.kt` dan `ui/screens/KanaScreen.kt`:

- Gojuuon hiragana & katakana: 45 huruf per tabel + ん/ン berdiri sendiri. Urutan per baris a-i-u-e-o: a, ka, sa, ta, na, ha, ma, ya, ra, wa — benar.
- Baris ya hanya ya/yu/yo (kolom i, e kosong), baris wa hanya wa/wo (kolom i, u, e kosong). Di `KanaScreen.kt` sel kosong dirender sebagai spacer, bukan huruf palsu.
- Romaji Hepburn benar: ふ/フ = fu (bukan hu), し/シ = shi, ち/チ = chi, つ/ツ = tsu, を/ヲ = wo. Tidak ditemukan `hu` atau `si` di file kana.
- Dakuten (ga/za/da/ba/pa) dan youon (kya/sha/cha/...) dipisah dari tabel utama, pola baris sama.
- Kana khusus dipisah dan TIDAK diberi romaji menyesatkan: っ (sokuon — menggandakan konsonan berikut, contoh がっこう gakkō), ー (chōonpu — memanjangkan vokal, contoh コーヒー kōhī), ゃゅょ kecil (pembentuk youon).
- `KanaScreen.kt` memang memakai `hiraganaGojuonRows` / `katakanaGojuonRows` (bukan daftar datar lama), header kolom a-i-u-e-o.
- Data シ/ツ/ソ/ン terpasang di tempat yang benar (シ shi, ツ tsu, ソ so, ン n).

Yang MASIH kurang: tidak ada penjelasan di aplikasi tentang huruf yang mirip. User sudah menegaskan di chat bahwa シ, ツ, ソ, ン tidak boleh ketukar. Usulan kartu "Huruf yang Mirip" (lihat §3).

## 2. Kuis — BUG DITEMUKAN: jawaban benar selalu di pilihan pertama (permintaan user 14:54 WIB)

Diperiksa `data/QuestionBank.kt` dan `ui/screens/QuizScreen.kt` dengan script:

- Soal tulisan tangan Membaca + Mendengarkan: 40 dari 40 soal punya `correctIndex = 0`.
  - Membaca: 5 soal × 5 level (N5–N1) = 25 soal, semua jawaban benar di opsi 1.
  - Mendengarkan: 3 soal × 5 level = 15 soal, semua jawaban benar di opsi 1.
- Soal yang di-generate (Kosakata 8 + Kanji 7 + Tata Bahasa 7 = 22/level) AMAN: opsinya di-`shuffled()` saat dibuat, jadi `correctIndex` tersebar.
- `QuizScreen.kt` `startSession()` hanya mengacak URUTAN soal (`questionsForLevel(level).shuffled().take(10)`), tidak pernah mengacak PILIHAN JAWABAN. Jadi di mode Kuis maupun Latihan, setiap soal Membaca/Mendengarkan jawabannya selalu pilihan paling atas. Pengguna akan cepat menangkap polanya dan skor kuis jadi tidak bermakna — bertentangan dengan permintaan "kuis dan latihan soal asli dan terbaru".

Total per level tetap 30 soal (22 generate + 5 membaca + 3 mendengarkan), 150 total N5–N1 — klaim itu cocok.

## 3. Perbaikan siap pakai (satu edit kecil, tanpa mengubah isi soal)

### Fix A — acak pilihan jawaban (wajib sebelum APK)
Tambah di `QuestionBank.kt`, lalu pakai di `questionsForLevel`:

```kotlin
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
```

Catatan: `QuizScreen` tidak perlu diubah; `questionsFor()` sudah memanggil `questionsForLevel()`, jadi mode Kuis dan Latihan ikut terperbaiki. Jangan mengacak di `QuizScreen.startSession()` saja — itu akan mengacak ulang soal generate yang sudah benar, tapi tetap perlu remap `correctIndex`, jadi satu tempat di `QuestionBank` lebih aman.

### Fix B — kartu "Huruf yang Mirip" di KanaScreen (sesuai permintaan 14:58 WIB)
Tambah satu bagian di bawah "Kana Khusus", teks Bahasa Indonesia:

- シ (shi) vs ツ (tsu): perhatikan arah goresan — シ goresannya mengarah ke bawah-kiri, ツ lebih tegak/ke bawah-kanan. Jangan hafal bentuknya saja, hafal bunyinya.
- ソ (so) vs ン (n): ソ punya dua goresan, ン hanya satu goresan.
- Bonus yang sering ketukar pemula: さ (sa) vs ち (chi) di hiragana, dan ク (ku) vs ケ (ke) di katakana.

## 4. Yang sudah selesai, tidak perlu diulang
- Colab CPU (`muse-test`) dan T4 (`muse-t4`, CUDA True, Tesla T4) sudah dites dan dimatikan; tidak ada session aktif. Token tersimpan via keyrings.alt, patch 411 di `client.py` sudah terbukti jalan.
- Aplikasi web N5–N1 sudah ada; yang diminta sekarang adalah Android native (Kotlin + Jetpack Compose), bukan PWA — proyeknya di `~/workspace/belajar-jepang-android`, Java 17 + Android SDK 34.0.0 sudah terpasang.
