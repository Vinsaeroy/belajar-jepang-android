package id.jepang.belajar.ui.screens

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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.jepang.belajar.data.PracticeQuestion
import id.jepang.belajar.data.ProgressStore
import id.jepang.belajar.data.sswFields
import id.jepang.belajar.data.sswPassCount
import id.jepang.belajar.data.sswQuestions
import id.jepang.belajar.ui.theme.SakuraBody
import id.jepang.belajar.ui.theme.SakuraCaption
import id.jepang.belajar.ui.theme.SakuraInfoRow
import id.jepang.belajar.ui.theme.SakuraLabel
import id.jepang.belajar.ui.theme.SakuraLabelRow
import id.jepang.belajar.ui.theme.SakuraPetalRow
import id.jepang.belajar.ui.theme.SakuraSectionTitle
import kotlinx.coroutines.delay

private fun formatTime(seconds: Int): String {
    val m = seconds / 60
    val s = seconds % 60
    return "%d:%02d".format(m, s)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SswExamScreen(store: ProgressStore, onBack: () -> Unit) {
    // Bidang awal = target tersimpan (bila ada), kalau tidak ada = bidang pertama.
    val savedTarget = remember { store.sswTargetField() }
    var field by remember {
        mutableStateOf(sswFields.firstOrNull { it.id == savedTarget } ?: sswFields[0])
    }
    var targetId by remember { mutableStateOf(savedTarget) }
    var phase by remember { mutableStateOf(0) } // 0 = pilih bidang, 1 = ujian, 2 = hasil
    var questions by remember { mutableStateOf<List<PracticeQuestion>>(emptyList()) }
    var qIndex by remember { mutableStateOf(0) }
    var selected by remember { mutableStateOf<Int?>(null) }
    var timeLeft by remember { mutableStateOf(0) }
    var correct by remember { mutableStateOf(0) }
    var review by remember { mutableStateOf<List<Pair<PracticeQuestion, Int>>>(emptyList()) }
    var saved by remember { mutableStateOf(false) }

    fun finishExam() {
        if (!saved) {
            saved = true
            store.saveBestSswScore(field.id, correct)
            store.incrementSswExams(field.id)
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
        questions = sswQuestions(field.id)
        qIndex = 0
        selected = null
        correct = 0
        review = emptyList()
        saved = false
        timeLeft = field.minutes * 60
        phase = 1
    }

    // Timer total: waktu habis -> soal yang belum dijawab dihitung salah.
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
            title = { Text("Ujian SSW — Simulasi") },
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
                SakuraSectionTitle("Pilih bidang SSW")
                SakuraBody("Syarat bahasa SSW 1 untuk semua bidang: JLPT N4 atau JFT-Basic A2.")
                if (targetId.isNotEmpty()) {
                    val targetName = sswFields.firstOrNull { it.id == targetId }?.nameId ?: targetId
                    SakuraLabel("Targetmu: $targetName")
                }
                Spacer(modifier = Modifier.height(8.dp))
                for (f in sswFields) {
                    val isSelected = f.id == field.id
                    val isTarget = f.id == targetId
                    Card(
                        onClick = { field = f },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer
                            else MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                "${f.nameId} (${f.nameJp})${if (isTarget) "  ★ Targetku" else ""}",
                                fontWeight = FontWeight.Bold, fontSize = 16.sp
                            )
                            SakuraBody(f.description)
                            SakuraLabelRow("Soal", "${f.questionCount} soal • ${f.minutes} menit")
                            SakuraLabelRow("Nilai lulus", "${sswPassCount(f)} benar (${f.passPercent}%)")
                            val best = store.bestSswScore(f.id)
                            SakuraCaption(
                                if (best > 0) "Skor terbaikmu: $best / ${f.questionCount} • ${store.sswCount(f.id)}x ujian"
                                else "Belum pernah ujian bidang ini"
                            )
                            if (!f.isOfficialFormat) {
                                SakuraCaption("Format simulasi yang disederhanakan — jumlah soal/waktu asli bisa berbeda, cek ssw.go.jp.")
                            }
                            f.warning?.let { SakuraBody(it) }
                            f.extraNote?.let { SakuraBody(it) }
                            Spacer(modifier = Modifier.height(8.dp))
                            OutlinedButton(
                                onClick = {
                                    store.saveSswTargetField(f.id)
                                    targetId = f.id
                                    field = f
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(if (isTarget) "★ Targetku" else "Jadikan Targetku")
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                SakuraSectionTitle("Penting — baca dulu")
                SakuraInfoRow(
                    "Ini SIMULASI, bukan ujian resmi SSW. Semua soal adalah " +
                        "\"Latihan gaya SSW\" yang dibuat untuk aplikasi ini — " +
                        "bukan soal ujian asli SSW dan bukan soal contoh resmi."
                )
                SakuraInfoRow(
                    "Hanya format Pengolahan Makanan yang memakai format resmi " +
                        "(40 soal, 70 menit, lulus 65%). Bidang lain memakai format " +
                        "simulasi 30 soal, 60 menit, lulus 65%."
                )
                SakuraInfoRow(
                    "Soal ditulis dalam bahasa Jepang dengan terjemahan Indonesia, " +
                        "seperti ujian asli yang memakai bahasa Jepang."
                )
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = { startExam() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        "Mulai Ujian SSW ${field.nameId} (${field.minutes} menit)",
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
                SakuraLabel("Ujian SSW — ${field.nameId}")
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
                SakuraCaption("Latihan gaya SSW — bukan soal ujian resmi.")
                Spacer(modifier = Modifier.height(8.dp))
                val q = questions[qIndex]
                SakuraLabel("Soal ${qIndex + 1} / ${questions.size}")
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
                    Text(if (qIndex + 1 >= questions.size) "Lihat Hasil" else "Soal Berikutnya")
                }
                SakuraCaption("Soal yang belum dijawab saat waktu habis dihitung salah. Jawaban terkunci begitu dipilih — tidak bisa diganti.")
                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        if (phase == 2) {
            val pass = sswPassCount(field)
            val passed = correct >= pass
            val percent = if (questions.isNotEmpty()) correct * 100 / questions.size else 0
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp)
            ) {
                SakuraSectionTitle("Hasil Ujian SSW ${field.nameId}")
                Text(
                    if (passed) "LULUS" else "TIDAK LULUS",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text("Skor: $correct / ${questions.size} benar ($percent%)", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                SakuraBody("Nilai lulus: $pass benar (${field.passPercent}%). Skor ini dari simulasi ${questions.size} soal — bukan skor resmi SSW.")
                if (!passed) {
                    SakuraBody("Kamu kurang ${pass - correct} jawaban benar lagi untuk lulus. Pelajari pembahasan di bawah, lalu coba lagi.")
                }
                SakuraLabel("Skor terbaik ${field.nameId}: ${store.bestSswScore(field.id)} / ${field.questionCount}")
                SakuraCaption("Total ujian bidang ini: ${store.sswCount(field.id)}x")
                Spacer(modifier = Modifier.height(8.dp))
                Row {
                    Button(onClick = { startExam() }) { Text("Ulangi Ujian") }
                    Spacer(modifier = Modifier.padding(horizontal = 4.dp))
                    Button(onClick = onBack) { Text("Beranda") }
                }
                Spacer(modifier = Modifier.height(12.dp))
                SakuraSectionTitle("Pembahasan")
                SakuraCaption("Semua soal di bawah ini adalah latihan gaya SSW, bukan soal ujian resmi.")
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
