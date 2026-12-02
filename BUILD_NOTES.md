# Belajar Jepang — Native Android (Kotlin + Jetpack Compose) — BUILD NOTES

## Status build
- **APK belum berhasil dibuat.** `./gradlew assembleDebug --no-daemon` gagal di VM ini.
- Error utama (berulang, bahkan untuk proyek Java minimal tanpa dependensi):
  ```
  FAILURE: Build failed with an exception.
  * What went wrong:
  The first result from the daemon was empty. The daemon process may have died
  or a non-daemon process is reusing the same port.
  ```
  Log daemon: `Successfully started process 'Gradle build daemon'` (3,479 detik),
  lalu `Removing daemon from the registry due to communication failure.
  DaemonInfo{... address=[... port:36457, addresses:[/127.0.0.1]]}`.
  Artinya daemon Gradle jalan, tapi klien tidak bisa berkomunikasi dengannya
  lewat localhost/127.0.0.1 di VM ini. Ini bukan error kode aplikasi.
- **Persetujuan yang kedaluwarsa:** approval `46b9a935-733a-47dc-855c-ee72bb11a6b6`,
  diminta 02 Des 2026 08:11:43 UTC, kedaluwarsa/timed out 08:21:46 UTC.
  Bagian yang tercakup persetujuan itu belum dilakukan dan **tidak dicoba ulang**
  — masih butuh persetujuan pengguna. Jangan jalankan ulang bagian itu
  sebelum pengguna menyetujuinya.

## Yang sudah terpasang (terverifikasi)
- JDK: OpenJDK 17.0.21.1 (`/usr/lib/jvm/java-17-openjdk-amd64`), `java -version` OK.
- Android SDK: `~/Android/Sdk` — `sdkmanager --list_installed`:
  - `build-tools;34.0.0` (34.0.0)
  - `platform-tools` 37.0.3
  - `platforms;android-34` rev 3
  - `cmdline-tools` 12.0
- Gradle: 8.7 (wrapper sudah di-seed dari zip lokal, `./gradlew --version` OK,
  JVM 17.0.21.1). `gradle.properties` disetel hemat memori:
  `-Xmx1024m -XX:MaxMetaspaceSize=256m`, `workers.max=1`, `parallel=false`,
  `daemon=false`.
- Sertifikat CA egress (121 sertifikat) sudah diimpor ke cacerts Java agar
  unduhan HTTPS lewat proxy bisa jalan; paket SDK diunduh via curl
  (platform-34-ext7_r03.zip, build-tools_r34-linux.zip,
  platform-tools_r37.0.3-linux.zip) karena `sdkmanager` gagal mengambil
  manifest lewat Java.

## Proyek
- Lokasi: `~/workspace/belajar-jepang-android/`
- Package: `id.jepang.belajar`, minSdk 24, targetSdk 34, version 1.0 (versionCode 1)
- Kotlin + Jetpack Compose (Material 3), single-activity (`MainActivity`),
  offline-first, **tanpa izin internet**, progres tersimpan lokal
  (SharedPreferences via `ProgressStore`).

## Isi aplikasi (semua dalam Bahasa Indonesia)
- **Beranda / Dashboard:** streak harian, progres kuis per level N5–N1
  (skor terbaik / 10), riwayat latihan per level (jumlah sesi + soal dijawab),
  dan catatan cakupan yang jujur.
- **Kana:** tabel Gojuuon rapi — baris = konsonan, kolom = vokal a-i-u-e-o.
  Hiragana + Katakana dasar (46), Dakuten (25), Youon (36, termasuk ぢゃ/ヂャ),
  plus Kana Khusus terpisah (っ sokuon, ー chōonpu, ゃゅょ kecil).
  Ketuk huruf untuk mendengar via TextToSpeech Bahasa Jepang.
- **Kosakata:** 200 kata inti (40 per level N5–N1), tiap kata: Jepang,
  furigana, romaji, arti Indonesia, contoh kalimat Jepang + Indonesia.
- **Kanji:** 100+ kanji inti (20 per level), tiap kanji: arti, bacaan On/Kun,
  contoh kata.
- **Tata Bahasa:** 50 pola (10 per level), tiap pola: arti + contoh kalimat.
- **Kuis & Latihan (bank soal asli gaya JLPT, 150 soal):**
  Per level 30 soal = Kosakata 8 + Kanji 7 + Tata Bahasa 7 + Membaca 5 +
  Mendengarkan 3. Total 150 soal. Tiap soal: pertanyaan, 4 pilihan,
  jawaban benar, penjelasan Bahasa Indonesia.
  - Mode Kuis: 10 soal acak per level, timer 10 menit, skor, review jawaban.
  - Mode Latihan: per kategori, tanpa timer, penjelasan langsung setelah jawab.
  - Mendengarkan: audio TTS Bahasa Jepang (tombol "Putar Audio").
  - Skor terbaik kuis dan riwayat latihan tersimpan lokal, tampil di dashboard.
- **Flashcard:** kartu bolak-balik Kana / Kosakata, acak, sebelumnya/berikutnya.

## Kejujuran cakupan (ditampilkan di aplikasi)
- Isi aplikasi adalah **"materi inti terseleksi"**: 200 kosakata, 100+ kanji,
  50 pola tata bahasa, 150 soal latihan.
- Target JLPT keseluruhan ditampilkan terpisah sebagai target ujian,
  BUKAN isi aplikasi: N5 ~800 kata / ~100 kanji, N4 ~1.500 / ~300,
  N3 ~3.700 / ~650, N2 ~6.000 / ~1.000, N1 ~10.000 kata / ~2.000 kanji.

## Verifikasi yang sudah dilakukan (sebelum build)
- **Kana:** pengecekan silang terhadap tabel gojuuon standar Hepburn —
  **214/214 kana benar, 0 salah**. Termasuk: は ha, ひ hi, ふ fu (bukan hu),
  へ he, ほ ho; を wo, ん n; し shi, ち chi, つ tsu, じ ji, ぢ ji, づ zu;
  フ fu, ヲ wo, ン n, シ shi, チ chi, ツ tsu; dakuten ga–po lengkap;
  youon kya–pyo lengkap termasuk ぢゃ/ヂゃ ja. Tidak ada romaji `hu`,
  `sya/tya/zya`. TTS di `KanaScreen` membacakan `kana.kana` yang
  ditampilkan, dan contoh kata untuk kana khusus.
- **Bank soal:** Membaca 5/level (25 total), Mendengarkan 3/level
  (15 total, semua punya `audioText`), Kosakata 8 + Kanji 7 + Tata Bahasa 7
  per level dari data aplikasi. Total 30/level, 150 total. Semua soal
  latihan/membaca/mendengarkan punya 4 pilihan jawaban dan penjelasan.
  `QuizScreen` berisi timer 600 detik, mode Kuis/Latihan, tombol Putar Audio,
  `saveBestScore` dan `savePracticeResult`; dashboard menampilkan riwayat latihan.
- **Gojuoon:** urutan baris a, ka, sa, ta, na, ha, ma, ya (ya-yu-yo, kolom
  i/e kosong), ra, wa (wa/wo, kolom i/u/e kosong) + ん terverifikasi
  untuk Hiragana dan Katakana.

## Keterbatasan yang diketahui
- APK debug **belum ada** (`app/build/outputs/apk/debug/app-debug.apk`
  belum terbentuk; `app-debug.apk` di root proyek juga belum ada)
  karena kegagalan daemon Gradle di atas.
- Patch/workaround yang dilakukan: wrapper Gradle di-seed dari zip lokal
  (`/root/.gradle/wrapper/dists/gradle-8.7-bin/bhs2wmbdwecv87pi65oeuq5iu/`),
  CA egress diimpor ke cacerts, paket SDK dipasang manual via curl.
- Memori VM sangat ketat (tersedia ~300–600 MB saat build); swapfile
  tambahan gagal dibuat (`swapon: Operation not permitted`).
- `client.py` / perbaikan lain di luar proyek ini tidak relevan.

## Cara build ulang (di mesin dengan Gradle daemon yang berfungsi)
```bash
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
export ANDROID_HOME=$HOME/Android/Sdk
export ANDROID_SDK_ROOT=$ANDROID_HOME
export GRADLE_USER_HOME=/root/.gradle   # di VM ini; di mesin lain biarkan default
cd ~/workspace/belajar-jepang-android
./gradlew assembleDebug --no-daemon
```
APK hasil: `app/build/outputs/apk/debug/app-debug.apk`
Salin ke `~/workspace/belajar-jepang-android/app-debug.apk`.

## Cara install di HP (setelah APK tersedia)
1. Salin `app-debug.apk` ke HP Android.
2. Di HP: Pengaturan → Keamanan → izinkan "Instal aplikasi tidak dikenal"
   / "Unknown sources" untuk aplikasi File Manager / browser yang dipakai.
3. Ketuk file APK → Instal → Buka "Belajar Jepang".
4. Aplikasi offline, tidak butuh internet. Audio TTS memakai Text-to-Speech
   Bahasa Jepang yang terpasang di HP (unduh suara Jepang di pengaturan TTS
   jika belum ada).

## Retry 2026-12-02 16:34 WIB (dengan Fix A + Fix B, disetujui pengguna)
- Fix A + Fix B dikonfirmasi masih ada di source: `withShuffledOptions` di QuestionBank.kt (2 kemunculan), `Huruf yang Mirip` di KanaScreen.kt.
- Lingkungan berubah sejak percobaan sebelumnya: JDK di `/usr/lib/jvm/` hilang (VM di-reset), `~/.gradle` juga hilang; SDK di `~/Android/Sdk` dan proyek tetap ada.
- Workaround yang berhasil: JDK Temurin 17.0.21.1 diunduh via Adoptium dan dipasang di `~/Android/jdk-17.0.21.1+2` (bukan `/usr/lib/jvm/` lagi); `./gradlew --version` berhasil (Gradle 8.7, JVM 17.0.21.1). Tes socket Python bind/connect ke 127.0.0.1 berhasil; `NO_PROXY` sudah mencakup localhost/127.0.0.1; `gradle.properties` sudah `daemon=false, workers.max=1, parallel=false, -Xmx1024m`.
- Hasil: `./gradlew assembleDebug --no-daemon -Dorg.gradle.daemon=false` tetap gagal setelah ~10 menit dengan error yang sama:
  `The first result from the daemon was empty. The daemon process may have died or a non-daemon process is reusing the same port.`
- Selama build ini sebuah kartu persetujuan muncul dan **timed out** (tidak dijawab tepat waktu), jadi bagian yang dicakup persetujuan itu tidak dilakukan. Jangan coba ulang bagian itu tanpa persetujuan pengguna.
- APK tetap **belum ada** (`app/build/outputs/apk/debug/app-debug.apk` dan `app-debug.apk` di root proyek tidak ditemukan).

## Install Android Studio + retry 2026-12-02 ~17:00 WIB (disetujui pengguna: "Install studio aj kalau belum bisa disini")
- **Android Studio terpasang dan terverifikasi:** Rabbit 2 Patch 3 (2026.2.2.11, build AI-262.10968.63.2622.17032966) di `~/android-studio` (3,6 GB). Tarball resmi Google `android-studio-rabbit2-patch3-linux.tar.gz` (1,5 GB) dari `dl.google.com`, SHA-256 terverifikasi cocok: `1c7ccf6dbb0ac6376e3b15e536096f1878621b4b5586d81e22510cd835f1438d`. `bin/studio.sh` ada.
- **JDK bawaan Studio (JBR) adalah Java 25.0.4.1** (`~/android-studio/jbr`). `./gradlew --version` jalan dengan JBR ini (Gradle 8.7, hanya warning restricted methods), jadi build dicoba dengan `JAVA_HOME=$HOME/android-studio/jbr` sesuai perintah. Catatan: JDK Temurin 17.0.21.1 (`~/Android/jdk-17.0.21.1+2`) tetap tersedia dan itulah JDK yang benar untuk AGP 8.5.2; build juga dicoba/diagnosis dengan Temurin 17 dengan hasil yang sama.
- **Hasil retry:** `./gradlew assembleDebug --no-daemon -Dorg.gradle.daemon=false` gagal lagi dalam ~13 detik, error yang sama persis:
  `The first result from the daemon was empty. The daemon process may have died or a non-daemon process is reusing the same port.` (exit 1)
- **Akar masalah ditemukan (bukan tebakan):** daemon Gradle jalan dan listen di 127.0.0.1, klien berhasil TCP-connect dan dispatch Build, tapi daemon tidak pernah menerima apa pun dan klien mendapat `EOFException` ~3,6 detik kemudian. Tes terpisah membuktikan:
  - TCP loopback connect berhasil (plain Socket, NIO blocking accept, dan NIO Selector server) antar proses JVM terpisah.
  - Namun `Selector.select()` TIDAK PERNAH melaporkan readiness untuk socket loopback di VM ini — baik dengan EPollSelectorProvider maupun PollSelectorProvider: `select()` terus mengembalikan 0 padahal klien sudah connect dan data sudah ada di buffer. Daemon Gradle memakai NIO Selector untuk menerima koneksi klien, jadi daemon tidak pernah bisa menerima dispatch build.
  - Akibatnya daemon tetap hidup dan idle (pid 7166 masih jalan setelah klien gagal), sementara klien menganggap daemon mati dan menghapusnya dari registry.
  - `unshare -rn` tidak membantu (namespace baru tidak punya egress, dan tesnya tidak konklusif).
- **Kesimpulan jujur:** menginstal Android Studio TIDAK memperbaiki masalah ini — build Studio memakai protokol daemon Gradle yang sama. APK tetap **belum ada**. Untuk mendapatkan APK, build harus dijalankan di lingkungan yang `Selector.select()`-nya berfungsi normal (misalnya Android Studio di laptop/PC pengguna, atau CI seperti GitHub Actions), dengan source proyek ini.
- Selama retry ini tidak ada kartu persetujuan baru yang muncul; persetujuan lama yang kedaluwarsa tetap tidak dicoba ulang.
