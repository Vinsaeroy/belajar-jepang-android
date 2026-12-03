package id.jepang.belajar.ui.screens

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.material3.FilterChip
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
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
import id.jepang.belajar.data.ExamFormat
import id.jepang.belajar.data.ExamScore
import id.jepang.belajar.data.ExamScoringSection
import id.jepang.belajar.data.JlptLevel
import id.jepang.belajar.data.PracticeQuestion
import id.jepang.belajar.data.ProgressStore
import id.jepang.belajar.data.QuestionCategory
import id.jepang.belajar.data.examFormat
import id.jepang.belajar.data.examTypeCounts
import id.jepang.belajar.data.scoreExam
import id.jepang.belajar.ui.theme.SakuraBody
import id.jepang.belajar.ui.theme.SakuraCaption
import id.jepang.belajar.ui.theme.SakuraInfoRow
import id.jepang.belajar.ui.theme.SakuraLabel
import id.jepang.belajar.ui.theme.SakuraLabelRow
import id.jepang.belajar.ui.theme.SakuraPetalRow
import id.jepang.belajar.ui.theme.SakuraSectionTitle
import kotlinx.coroutines.delay
import java.util.Locale

private fun formatTime(seconds: Int): String {
    val m = seconds / 60
    val s = seconds % 60
    return "%d:%02d".format(m, s)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExamScreen(store: ProgressStore, onBack: () -> Unit) {
    val context = LocalContext.current
    var level by remember { mutableStateOf(JlptLevel.N5) }
    // Format untuk layar pilih level (hanya dipakai menampilkan tabel format).
    val previewFormat = remember(level) { examFormat(level) }
    var phase by remember { mutableStateOf(0) } // 0 = pilih level, 1 = ujian berjalan, 2 = hasil
    var runningFormat by remember { mutableStateOf<ExamFormat?>(null) }
    var blockIndex by remember { mutableStateOf(0) }
    var qIndex by remember { mutableStateOf(0) }
    var selected by remember { mutableStateOf<Int?>(null) }
    var timeLeft by remember { mutableStateOf(0) }
    var results by remember { mutableStateOf<List<Pair<ExamScoringSection, Boolean>>>(emptyList()) }
    var review by remember { mutableStateOf<List<Triple<PracticeQuestion, Int, String>>>(emptyList()) }
    var examScore by remember { mutableStateOf<ExamScore?>(null) }
    var saved by remember { mutableStateOf(false) }
    var ttsReady by remember { mutableStateOf(false) }

    val tts = remember {
        TextToSpeech(context) { status -> ttsReady = status == TextToSpeech.SUCCESS }
    }
    DisposableEffect(Unit) {
        onDispose { try { tts.stop(); tts.shutdown() } catch (_: Exception) { } }
    }

    fun recordBlockRemainderAsUnanswered(fromIndex: Int) {
        val format = runningFormat ?: return
        val block = format.blocks[blockIndex]
        for (i in fromIndex until block.items.size) {
            val item = block.items[i]
            results = results + (item.scoringSection to false)
            review = review + Triple(item.question, -1, item.examType)
        }
    }

    fun finishExam() {
        val format = runningFormat ?: return
        val score = scoreExam(format, results)
        examScore = score
        if (!saved) {
            saved = true
            store.saveBestExamScore(level, score.total)
            store.incrementExams(level)
            store.markStudiedToday()
        }
        phase = 2
    }

    /**
     * Pindah ke bagian berikutnya. [currentAnswered] = true bila soal yang
     * sedang tampil sudah dijawab (tombol ditekan); false bila waktu habis
     * dan soal yang sedang tampil belum dijawab.
     */
    fun advanceBlock(currentAnswered: Boolean) {
        val format = runningFormat ?: return
        recordBlockRemainderAsUnanswered(if (currentAnswered) qIndex + 1 else qIndex)
        if (blockIndex + 1 >= format.blocks.size) {
            finishExam()
        } else {
            blockIndex++
            qIndex = 0
            selected = null
            timeLeft = format.blocks[blockIndex].minutes * 60
        }
    }

    fun answerCurrent() {
        val format = runningFormat ?: return
        val block = format.blocks[blockIndex]
        val item = block.items[qIndex]
        val sel = selected
        results = results + (item.scoringSection to (sel != null && sel == item.question.correctIndex))
        review = review + Triple(item.question, sel ?: -1, item.examType)
        if (qIndex + 1 >= block.items.size) {
            advanceBlock(currentAnswered = true)
        } else {
            qIndex++
            selected = null
        }
    }

    fun startExam() {
        val format = examFormat(level)
        runningFormat = format
        blockIndex = 0
        qIndex = 0
        selected = null
        results = emptyList()
        review = emptyList()
        examScore = null
        saved = false
        timeLeft = format.blocks[0].minutes * 60
        phase = 1
    }

    // Timer per bagian: waktu habis -> lanjut ke bagian berikutnya (soal yang
    // belum dijawab di bagian itu dihitung salah, seperti ujian asli).
    LaunchedEffect(phase, blockIndex, timeLeft) {
        if (phase == 1 && timeLeft > 0) {
            delay(1000L)
            timeLeft -= 1
        } else if (phase == 1 && timeLeft == 0) {
            advanceBlock(currentAnswered = false)
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("Ujian — Simulasi JLPT") },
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
                SakuraSectionTitle("Pilih level ujian")
                Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())) {
                    for (lv in JlptLevel.values()) {
                        FilterChip(
                            selected = level == lv,
                            onClick = { level = lv },
                            label = { Text(lv.name) },
                            modifier = Modifier.padding(end = 4.dp)
                        )
                    }
                }
                val best = store.bestExamScore(level)
                if (best > 0) {
                    SakuraLabel("Skor ujian terbaik ${level.name}: $best / 180")
                }
                SakuraSectionTitle("Format ujian ${level.name} (resmi JLPT)")
                for (block in previewFormat.blocks) {
                    SakuraLabelRow(block.title, "${block.minutes} menit • ${block.items.size} soal")
                }
                SakuraLabelRow("Total waktu", "${previewFormat.totalMinutes} menit")
                SakuraLabelRow("Total soal simulasi", "${previewFormat.totalQuestions} soal")
                SakuraLabelRow("Nilai lulus", "${previewFormat.passMark} / 180")
                for ((label, min) in previewFormat.sectionMin) {
                    SakuraCaption("Minimum bagian $label: $min / ${previewFormat.sectionMax[label]}")
                }
                Spacer(modifier = Modifier.height(8.dp))
                SakuraSectionTitle("Tipe soal yang diujikan (kisi-kisi resmi JLPT)")
                SakuraCaption("Setiap tipe resmi di level ini terwakili minimal 1 soal.")
                for ((type, count) in examTypeCounts(previewFormat)) {
                    SakuraLabelRow(type, "$count soal")
                }
                Spacer(modifier = Modifier.height(8.dp))
                SakuraSectionTitle("Penting — baca dulu")
                SakuraInfoRow(
                    "Ini SIMULASI, bukan ujian resmi JLPT. Semua soal adalah " +
                        "\"Latihan gaya JLPT\" yang dibuat untuk aplikasi ini — " +
                        "bukan soal ujian asli JLPT dan bukan soal contoh resmi."
                )
                SakuraInfoRow(
                    "Soal disusun mengikuti kisi-kisi resmi JLPT (tipe soal per level, " +
                        "lihat daftar tipe di atas). Semua soal dibuat sendiri untuk " +
                        "aplikasi ini — bukan soal ujian asli dan bukan soal contoh resmi."
                )
                SakuraInfoRow(
                    "Ujian asli berisi lebih banyak soal (mis. N5 ±91 soal). " +
                        "Simulasi ini berisi ${previewFormat.totalQuestions} soal per level " +
                        "dengan waktu per bagian yang sama seperti ujian asli, " +
                        "jadi skor di sini adalah PERKIRAAN, bukan skor resmi JLPT."
                )
                SakuraInfoRow(
                    "Soal contoh resmi JLPT tersedia gratis di situs resmi jlpt.jp " +
                        "(cari \"sample questions\"). Soal itu berhak cipta JEES, " +
                        "jadi tidak disalin ke dalam aplikasi ini."
                )
                SakuraInfoRow(
                    "Aturan lulus sama seperti ujian asli: total harus mencapai " +
                        "nilai lulus DAN setiap bagian harus mencapai minimum bagiannya."
                )
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = { startExam() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Mulai Ujian ${level.name} (${previewFormat.totalMinutes} menit)", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        if (phase == 1) {
            val format = runningFormat
            if (format != null) {
                val block = format.blocks[blockIndex]
                val item = block.items[qIndex]
                val q = item.question
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp)
                ) {
                    SakuraLabel("Bagian ${blockIndex + 1} / ${format.blocks.size} — ${block.title}")
                    Text(
                        "Sisa waktu bagian ini: ${formatTime(timeLeft)}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                    LinearProgressIndicator(
                        progress = { (qIndex + 1).toFloat() / block.items.size },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.primaryContainer
                    )
                    SakuraCaption("Latihan gaya JLPT — bukan soal ujian asli.")
                    Spacer(modifier = Modifier.height(8.dp))
                    SakuraLabel("Soal ${qIndex + 1} / ${block.items.size} — ${level.name}")
                    if (item.examType.isNotEmpty()) SakuraCaption("Tipe soal: ${item.examType}")
                    if (q.category == QuestionCategory.MENDENGARKAN) {
                        Button(
                            onClick = {
                                if (ttsReady) {
                                    try {
                                        tts.language = Locale.JAPANESE
                                        tts.speak(q.audioText ?: "", TextToSpeech.QUEUE_FLUSH, null, "exam-listen")
                                    } catch (_: Exception) { }
                                }
                            },
                            enabled = ttsReady
                        ) { Text(if (ttsReady) "▶ Putar Audio" else "Audio belum siap") }
                        if (!ttsReady) SakuraCaption("Audio TTS belum siap di perangkat ini.")
                    }
                    Text(q.question, fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(vertical = 8.dp))
                    for ((i, opt) in q.options.withIndex()) {
                        val bg = when {
                            selected == null -> MaterialTheme.colorScheme.surface
                            i == q.correctIndex -> MaterialTheme.colorScheme.primaryContainer
                            i == selected -> MaterialTheme.colorScheme.errorContainer
                            else -> MaterialTheme.colorScheme.surface
                        }
                        Card(
                            // Jawaban TERKUNCI begitu dipilih: ketukan berikutnya
                            // diabaikan, jadi jawaban tidak bisa diganti setelah
                            // feedback Benar/Salah tampil.
                            onClick = { if (selected == null) selected = i },
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            colors = CardDefaults.cardColors(containerColor = bg)
                        ) {
                            Text(opt, modifier = Modifier.padding(14.dp), fontSize = 16.sp)
                        }
                    }
                    // Feedback langsung: ini aplikasi belajar, jadi benar/salah
                    // ditampilkan jelas setelah memilih jawaban, beserta penjelasannya.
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
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            if (qIndex + 1 >= block.items.size) {
                                if (blockIndex + 1 >= format.blocks.size) "Lihat Hasil" else "Lanjut ke Bagian Berikutnya"
                            } else "Soal Berikutnya"
                        )
                    }
                    SakuraCaption("Soal yang belum dijawab saat waktu bagian habis dihitung salah.")
                    SakuraCaption("Jawaban terkunci begitu dipilih — tidak bisa diganti sebelum lanjut.")
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }

        if (phase == 2) {
            val score = examScore
            val format = runningFormat
            if (score != null && format != null) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp)
                ) {
                    SakuraSectionTitle("Hasil Ujian ${level.name}")
                    Text(
                        if (score.passed) "LULUS" else "TIDAK LULUS",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text("Skor total (perkiraan): ${score.total} / 180", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    SakuraBody("Nilai lulus ${level.name}: ${format.passMark} / 180. Skor ini perkiraan dari simulasi ${format.totalQuestions} soal — bukan skor resmi JLPT.")
                    if (!score.passed) {
                        if (score.total < format.passMark) {
                            SakuraBody("Total skor belum mencapai nilai lulus ${format.passMark}.")
                        }
                        for (failedSection in score.failedSections) {
                            SakuraBody("Bagian \"$failedSection\" di bawah minimum (${score.sectionScores[failedSection]} / ${score.sectionMax[failedSection]}, minimum ${score.sectionMin[failedSection]}).")
                        }
                    }
                    SakuraLabel("Skor ujian terbaik ${level.name}: ${store.bestExamScore(level)} / 180")
                    Spacer(modifier = Modifier.height(8.dp))
                    SakuraSectionTitle("Skor per bagian (skala resmi)")
                    for ((label, max) in score.sectionMax) {
                        val value = score.sectionScores[label] ?: 0
                        val min = score.sectionMin[label] ?: 0
                        val ok = value >= min
                        SakuraLabelRow(label, "$value / $max (min. $min) ${if (ok) "✓" else "✗"}")
                        LinearProgressIndicator(
                            progress = { value.toFloat() / max },
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            color = MaterialTheme.colorScheme.primary,
                            trackColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Row {
                        Button(onClick = { startExam() }) { Text("Ulangi Ujian") }
                        Spacer(modifier = Modifier.padding(horizontal = 4.dp))
                        Button(onClick = onBack) { Text("Beranda") }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    SakuraSectionTitle("Pembahasan")
                    SakuraCaption("Semua soal di bawah ini adalah latihan gaya JLPT, bukan soal ujian asli.")
                    for ((answeredQ, sel, qType) in review) {
                        Card(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                if (qType.isNotEmpty()) SakuraCaption("Tipe soal: $qType")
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
}
