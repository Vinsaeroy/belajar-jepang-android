package id.jepang.belajar.ui.screens

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.jepang.belajar.data.JFT_PASS_SCORE
import id.jepang.belajar.data.JFT_TOTAL_MINUTES
import id.jepang.belajar.data.JftQuestion
import id.jepang.belajar.data.JftSection
import id.jepang.belajar.data.ProgressStore
import id.jepang.belajar.data.jftBand
import id.jepang.belajar.data.jftQuestions
import id.jepang.belajar.data.jftScaledScore
import id.jepang.belajar.data.jftShuffled
import id.jepang.belajar.ui.theme.SakuraBody
import id.jepang.belajar.ui.theme.SakuraCaption
import id.jepang.belajar.ui.theme.SakuraInfoRow
import id.jepang.belajar.ui.theme.SakuraLabel
import id.jepang.belajar.ui.theme.SakuraLabelRow
import id.jepang.belajar.ui.theme.SakuraPetalRow
import id.jepang.belajar.ui.theme.SakuraSectionTitle
import java.util.Locale
import kotlinx.coroutines.delay

private fun formatTime(seconds: Int): String {
    val m = seconds / 60
    val s = seconds % 60
    return "%d:%02d".format(m, s)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JftExamScreen(store: ProgressStore, onBack: () -> Unit) {
    val context = LocalContext.current
    var phase by remember { mutableStateOf(0) } // 0 = info, 1 = ujian, 2 = hasil
    var questions by remember { mutableStateOf<List<JftQuestion>>(emptyList()) }
    var qIndex by remember { mutableStateOf(0) }
    var selected by remember { mutableStateOf<Int?>(null) }
    var timeLeft by remember { mutableStateOf(0) }
    var correct by remember { mutableStateOf(0) }
    var review by remember { mutableStateOf<List<Pair<JftQuestion, Int>>>(emptyList()) }
    var saved by remember { mutableStateOf(false) }
    var ttsReady by remember { mutableStateOf(false) }

    val tts = remember {
        TextToSpeech(context) { status -> ttsReady = status == TextToSpeech.SUCCESS }
    }
    DisposableEffect(Unit) {
        onDispose { try { tts.stop(); tts.shutdown() } catch (_: Exception) { } }
    }

    fun finishExam() {
        if (!saved) {
            saved = true
            store.saveBestJftScore(jftScaledScore(correct))
            store.incrementJftExams()
        }
        phase = 2
    }

    fun answerCurrent() {
        val q = questions[qIndex]
        val sel = selected
        val isCorrect = sel != null && sel == q.correctIndex
        if (isCorrect) correct++
        review = review + (q to (sel ?: -1))
        if (qIndex + 1 >= questions.size) {
            finishExam()
        } else {
            qIndex++
            selected = null
        }
    }

    fun startExam() {
        questions = jftQuestions.map(::jftShuffled)
        qIndex = 0
        selected = null
        correct = 0
        review = emptyList()
        saved = false
        timeLeft = JFT_TOTAL_MINUTES * 60
        phase = 1
    }

    // Timer TOTAL 60 menit untuk semua bagian (bukan per bagian, seperti
    // JFT-Basic asli). Waktu habis -> soal yang belum dijawab dihitung salah.
    LaunchedEffect(phase, timeLeft) {
        if (phase == 1 && timeLeft > 0) {
            delay(1000L)
            timeLeft -= 1
        } else if (phase == 1 && timeLeft == 0) {
            for (i in qIndex until questions.size) {
                review = review + (questions[i] to -1)
            }
            finishExam()
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("Ujian JFT-Basic — Simulasi") },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
            )
        )
        SakuraPetalRow()

        if (phase == 0) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp)
            ) {
                Row {
                    Button(onClick = onBack) { Text("Kembali") }
                }
                Spacer(modifier = Modifier.height(8.dp))
                SakuraSectionTitle("Ujian JFT-Basic — Simulasi")
                SakuraBody(
                    "JFT-Basic adalah syarat bahasa untuk SSW 1, pengganti JLPT N4. " +
                        "Ujian resmi diadakan di komputer (CBT) oleh Japan Foundation."
                )
                Spacer(modifier = Modifier.height(8.dp))
                SakuraLabel("Format resmi (jpf.go.jp)")
                for (s in JftSection.values()) {
                    SakuraLabelRow(s.titleJp, s.titleId)
                    SakuraCaption("12 soal — ${s.titleId}")
                }
                SakuraLabelRow("Total waktu", "$JFT_TOTAL_MINUTES menit untuk semua bagian")
                SakuraLabelRow("Jumlah soal", "48 soal (3 pilihan jawaban)")
                SakuraLabelRow("Skor", "Skala 10–250 • Lulus bila skor ≥ $JFT_PASS_SCORE (setara A2.2 / N4)")
                SakuraLabelRow("Nilai minimum per bagian", "Tidak ada (beda dengan JLPT)")
                val best = store.bestJftScore()
                SakuraLabelRow(
                    "Skor terbaikmu",
                    if (best > 0) "$best / 250 • ${store.jftCount()}x ujian" else "Belum pernah ujian"
                )
                Spacer(modifier = Modifier.height(8.dp))
                SakuraSectionTitle("Penting — baca dulu")
                SakuraInfoRow(
                    "Ini SIMULASI, bukan ujian resmi JFT-Basic. Semua soal adalah " +
                        "\"Simulasi JFT-Basic\" yang dibuat untuk aplikasi ini — " +
                        "bukan soal ujian asli dan bukan soal contoh resmi."
                )
                SakuraInfoRow(
                    "Skor di sini adalah PERKIRAAN skala 10–250 " +
                        "(10 + benar/48 × 240), BUKAN skor resmi. Skor resmi memakai " +
                        "penskalaan yang tidak bisa ditiru persis."
                )
                SakuraInfoRow(
                    "JAWABAN TERKUNCI: begitu kamu memilih satu jawaban dan " +
                        "feedback muncul, pilihan jawaban dinonaktifkan dan jawaban " +
                        "tidak bisa diganti — seperti ujian asli, di mana bagian " +
                        "menyimak bahkan tidak bisa kembali ke soal sebelumnya."
                )
                SakuraInfoRow(
                    "Audio menyimak di aplikasi ini adalah narasi TTS satu suara, " +
                        "bukan audio resmi JFT-Basic."
                )
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = { startExam() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        "Mulai Ujian JFT-Basic ($JFT_TOTAL_MINUTES menit)",
                        fontSize = 16.sp, fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        if (phase == 1) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp)
            ) {
                val q = questions[qIndex]
                SakuraLabel("Ujian JFT-Basic — ${q.section.titleJp} (${q.section.titleId})")
                Text(
                    "Sisa waktu: ${formatTime(timeLeft)}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.primary
                )
                LinearProgressIndicator(
                    progress = { (qIndex + 1).toFloat() / questions.size },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.primaryContainer
                )
                SakuraCaption("Simulasi JFT-Basic — bukan soal ujian resmi.")
                Spacer(modifier = Modifier.height(8.dp))
                SakuraLabel("Soal ${qIndex + 1} / ${questions.size} • ${q.typeLabel}")
                Text(q.question, fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(vertical = 8.dp))
                // Tombol audio hanya untuk soal menyimak (audioText terisi).
                val audio = q.audioText
                if (audio != null) {
                    OutlinedButton(
                        onClick = {
                            if (ttsReady) {
                                tts.language = Locale.JAPANESE
                                tts.speak(audio, TextToSpeech.QUEUE_FLUSH, null, "jft-listen")
                            }
                        },
                        enabled = ttsReady,
                        modifier = Modifier.fillMaxWidth()
                    ) { Text(if (ttsReady) "▶ Putar Audio" else "Audio belum siap") }
                    if (!ttsReady) SakuraCaption("Audio TTS belum siap di perangkat ini.")
                    Spacer(modifier = Modifier.height(8.dp))
                }
                // JAWABAN TERKUNCI: begitu satu jawaban dipilih (selected !=
                // null), semua kartu pilihan dinonaktifkan (onClick = null)
                // — jawaban tidak bisa diganti sampai pindah ke soal berikut.
                val locked = selected != null
                for ((i, opt) in q.options.withIndex()) {
                    val bg = when {
                        selected == null -> MaterialTheme.colorScheme.surface
                        i == q.correctIndex -> MaterialTheme.colorScheme.primaryContainer
                        i == selected -> MaterialTheme.colorScheme.errorContainer
                        else -> MaterialTheme.colorScheme.surface
                    }
                    Card(
                        onClick = if (locked) null else ({ selected = i }),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        colors = CardDefaults.cardColors(containerColor = bg)
                    ) {
                        Text(opt, modifier = Modifier.padding(14.dp), fontSize = 16.sp)
                    }
                }
                selected?.let { sel ->
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        if (sel == q.correctIndex) "✓ Benar!"
                        else "✗ Salah. Jawaban benar: ${q.options[q.correctIndex]}",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (sel == q.correctIndex) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                    )
                    SakuraBody(q.explanation)
                }
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = { answerCurrent() },
                    enabled = selected != null,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (qIndex + 1 >= questions.size) "Lihat Hasil" else "Soal Berikutnya")
                }
                SakuraCaption(
                    if (locked) "Jawaban sudah terkunci — tidak bisa diganti. Lanjutkan ke soal berikutnya."
                    else "Pilih satu jawaban. Jawaban terkunci begitu dipilih dan tidak bisa diubah."
                )
                SakuraCaption("Soal yang belum dijawab saat waktu habis dihitung salah.")
                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        if (phase == 2) {
            val score = jftScaledScore(correct)
            val passed = score >= JFT_PASS_SCORE
            val band = jftBand(score)
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp)
            ) {
                SakuraSectionTitle("Hasil Ujian JFT-Basic")
                Text(
                    if (passed) "LULUS" else "BELUM LULUS",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text("Skor: $score / 250 (perkiraan)", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text("Band perkiraan: $band", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                SakuraBody("Jawaban benar: $correct / ${questions.size}. Lulus bila skor ≥ $JFT_PASS_SCORE (setara A2.2 / JLPT N4).")
                SakuraBody("Skor ini adalah PERKIRAAN skala 10–250 dari simulasi ${questions.size} soal — BUKAN skor resmi JFT-Basic.")
                if (!passed) {
                    SakuraBody("Kamu perlu minimal 38 benar dari 48 untuk mencapai skor 200. Pelajari pembahasan di bawah, lalu coba lagi.")
                }
                Spacer(modifier = Modifier.height(8.dp))
                SakuraLabel("Benar per bagian (tidak ada minimum per bagian)")
                for (s in JftSection.values()) {
                    val sectionReview = review.filter { it.first.section == s }
                    val sectionCorrect = sectionReview.count { it.second == it.first.correctIndex }
                    SakuraLabelRow("${s.titleJp} (${s.titleId})", "$sectionCorrect / ${sectionReview.size} benar")
                }
                SakuraLabel("Skor terbaikmu: ${store.bestJftScore()} / 250")
                SakuraCaption("Total ujian JFT-Basic: ${store.jftCount()}x")
                Spacer(modifier = Modifier.height(8.dp))
                Row {
                    Button(onClick = { startExam() }) { Text("Ulangi Ujian") }
                    Spacer(modifier = Modifier.padding(horizontal = 4.dp))
                    Button(onClick = onBack) { Text("Beranda") }
                }
                Spacer(modifier = Modifier.height(12.dp))
                SakuraSectionTitle("Pembahasan")
                SakuraCaption("Semua soal di bawah ini adalah simulasi JFT-Basic, bukan soal ujian resmi.")
                for ((answeredQ, sel) in review) {
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                when {
                                    sel < 0 -> "Tidak dijawab"
                                    sel == answeredQ.correctIndex -> "✓ Benar"
                                    else -> "✗ Salah"
                                },
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = when {
                                    sel < 0 -> MaterialTheme.colorScheme.onSurfaceVariant
                                    sel == answeredQ.correctIndex -> MaterialTheme.colorScheme.primary
                                    else -> MaterialTheme.colorScheme.error
                                }
                            )
                            SakuraCaption("${answeredQ.section.titleJp} • ${answeredQ.typeLabel}")
                            Text(answeredQ.question, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            SakuraBody(
                                if (sel < 0) "Tidak dijawab. Jawaban benar: ${answeredQ.options[answeredQ.correctIndex]}"
                                else "Jawabanmu: ${answeredQ.options[sel]}\nJawaban benar: ${answeredQ.options[answeredQ.correctIndex]}"
                            )
                            SakuraBody(answeredQ.explanation)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}
