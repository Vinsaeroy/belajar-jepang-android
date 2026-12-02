package id.jepang.belajar.ui.screens

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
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
import id.jepang.belajar.data.JlptLevel
import id.jepang.belajar.data.PracticeQuestion
import id.jepang.belajar.data.ProgressStore
import id.jepang.belajar.data.QuestionCategory
import id.jepang.belajar.data.questionsFor
import id.jepang.belajar.data.questionsForLevel
import id.jepang.belajar.ui.theme.SakuraBody
import id.jepang.belajar.ui.theme.SakuraCaption
import id.jepang.belajar.ui.theme.SakuraLabel
import id.jepang.belajar.ui.theme.SakuraPetalRow
import kotlinx.coroutines.delay
import java.util.Locale

private fun formatTime(seconds: Int): String {
    val m = seconds / 60
    val s = seconds % 60
    return "%d:%02d".format(m, s)
}

/** Label kategori yang rapi untuk chip, mis. TATA_BAHASA -> "Tata Bahasa" (bukan "Tata_bahasa"). */
private fun categoryLabel(cat: QuestionCategory): String =
    cat.name.lowercase().split("_").joinToString(" ") { it.replaceFirstChar { c -> c.uppercase() } }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(store: ProgressStore, onBack: () -> Unit) {
    val context = LocalContext.current
    var mode by remember { mutableStateOf("Kuis") } // "Kuis" atau "Latihan"
    var level by remember { mutableStateOf(JlptLevel.N5) }
    var category by remember { mutableStateOf<QuestionCategory?>(null) } // null = Semua
    var questions by remember { mutableStateOf<List<PracticeQuestion>?>(null) }
    var index by remember { mutableStateOf(0) }
    var score by remember { mutableStateOf(0) }
    var selected by remember { mutableStateOf<Int?>(null) }
    var finished by remember { mutableStateOf(false) }
    var saved by remember { mutableStateOf(false) }
    var answers by remember { mutableStateOf<List<Pair<PracticeQuestion, Int>>>(emptyList()) }
    var timeLeft by remember { mutableStateOf(600) }
    var quizActive by remember { mutableStateOf(false) }
    var ttsReady by remember { mutableStateOf(false) }

    val tts = remember {
        TextToSpeech(context) { status -> ttsReady = status == TextToSpeech.SUCCESS }
    }
    DisposableEffect(Unit) {
        onDispose { try { tts.stop(); tts.shutdown() } catch (_: Exception) { } }
    }

    fun finishSession(finalScore: Int) {
        if (saved) return
        saved = true
        finished = true
        quizActive = false
        if (mode == "Kuis") {
            store.saveBestScore(level, finalScore)
            store.incrementQuizzes()
        } else {
            store.savePracticeResult(level, category ?: QuestionCategory.KOSAKATA, finalScore, questions?.size ?: 0)
        }
    }

    // Timer kuis: 10 menit (600 detik)
    LaunchedEffect(quizActive, timeLeft) {
        if (quizActive && !finished && timeLeft > 0) {
            delay(1000L)
            timeLeft -= 1
        }
    }
    // Waktu habis -> selesaikan otomatis
    LaunchedEffect(timeLeft) {
        if (quizActive && timeLeft == 0 && !finished) {
            finishSession(score)
        }
    }

    fun startSession() {
        val qs = if (mode == "Kuis") {
            questionsForLevel(level).shuffled().take(10)
        } else {
            questionsFor(level, category)
        }
        questions = qs
        index = 0; score = 0; selected = null; finished = false; saved = false; answers = emptyList()
        timeLeft = if (mode == "Kuis") 600 else -1
        quizActive = mode == "Kuis"
    }

    fun answerNext() {
        val qs = questions ?: return
        val q = qs[index]
        val sel = selected ?: return
        val newScore = if (sel == q.correctIndex) score + 1 else score
        score = newScore
        answers = answers + (q to sel)
        if (index + 1 >= qs.size) {
            finishSession(newScore)
        } else {
            index++
            selected = null
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("Kuis & Latihan") },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
            )
        )
        SakuraPetalRow()
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            Row {
                Button(onClick = onBack) { Text("Kembali") }
            }
            Spacer(modifier = Modifier.height(8.dp))
            SakuraCaption("Bank soal asli gaya JLPT: 30 soal per level (150+ total).")
            SakuraCaption("Kuis: 10 soal acak + timer 10 menit. Latihan: per kategori, tanpa timer, penjelasan langsung.")
            // Baris chip bisa digeser horizontal agar tidak terpotong di layar sempit.
            Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())) {
                FilterChip(selected = mode == "Kuis", onClick = { mode = "Kuis"; questions = null; finished = false }, label = { Text("Mode Kuis") })
                FilterChip(selected = mode == "Latihan", onClick = { mode = "Latihan"; questions = null; finished = false }, label = { Text("Mode Latihan") }, modifier = Modifier.padding(start = 8.dp))
            }
            Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())) {
                for (lv in JlptLevel.values()) {
                    FilterChip(selected = level == lv, onClick = { level = lv; questions = null; finished = false }, label = { Text(lv.name) }, modifier = Modifier.padding(end = 4.dp))
                }
            }
            if (mode == "Latihan") {
                SakuraLabel("Kategori latihan:")
                Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())) {
                    FilterChip(selected = category == null, onClick = { category = null }, label = { Text("Semua") }, modifier = Modifier.padding(end = 4.dp))
                    for (cat in QuestionCategory.values()) {
                        FilterChip(selected = category == cat, onClick = { category = cat }, label = { Text(categoryLabel(cat)) }, modifier = Modifier.padding(end = 4.dp))
                    }
                }
                SakuraCaption("Latihan ${level.name}: ${store.practiceCount(level)} sesi selesai.")
            } else {
                SakuraLabel("Skor terbaik Kuis ${level.name}: ${store.bestScore(level)} / 10")
            }
            if (questions == null) {
                Spacer(modifier = Modifier.height(12.dp))
                Button(onClick = { startSession() }, modifier = Modifier.fillMaxWidth()) {
                    Text(if (mode == "Kuis") "Mulai Kuis ${level.name} (10 soal)" else "Mulai Latihan ${level.name}")
                }
            }
            if (quizActive && !finished && questions != null) {
                Text("Sisa waktu: ${formatTime(timeLeft)}", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = MaterialTheme.colorScheme.primary)
            }
        }

        val qs = questions
        if (qs != null && !finished) {
            val q = qs[index]
            // Area soal bisa di-scroll: soal panjang + 4 pilihan + penjelasan tidak boleh meluap di layar kecil.
            Column(modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(16.dp)) {
                SakuraLabel("Soal ${index + 1} / ${qs.size} — ${level.name} • ${categoryLabel(q.category)}")
                if (q.category == QuestionCategory.MEMBACA) {
                    Text("Membaca", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = MaterialTheme.colorScheme.primary)
                }
                if (q.category == QuestionCategory.MENDENGARKAN) {
                    // Tombol dimatikan kalau TTS belum siap — sebelumnya
                    // tombol tampak aktif tapi ketukan diam-diam tidak
                    // berbuat apa-apa.
                    Button(
                        enabled = ttsReady,
                        onClick = {
                            try {
                                tts.language = Locale.JAPANESE
                                tts.speak(q.audioText ?: "", TextToSpeech.QUEUE_FLUSH, null, "listen")
                            } catch (_: Exception) { }
                        }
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
                        // Pilihan boleh diganti sebelum "Soal Berikutnya":
                        // sebelumnya, setelah memilih sekali, ketukan pada
                        // pilihan lain diam-diam tidak merespons.
                        onClick = { selected = i },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        colors = CardDefaults.cardColors(containerColor = bg)
                    ) {
                        Text(opt, modifier = Modifier.padding(14.dp), fontSize = 16.sp)
                    }
                }
                selected?.let { sel ->
                    SakuraLabel(if (sel == q.correctIndex) "Benar!" else "Salah. Jawaban benar: ${q.options[q.correctIndex]}")
                    SakuraBody(q.explanation)
                    q.audioText?.let { SakuraBody("Kalimat yang didengar: $it") }
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(onClick = { answerNext() }, modifier = Modifier.fillMaxWidth()) {
                        Text(if (index + 1 >= qs.size) "Lihat Hasil" else "Soal Berikutnya")
                    }
                }
            }
        }
        if (finished && qs != null) {
            LazyColumn(modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
                item {
                    Text("Selesai! Skor kamu: $score / ${qs.size}", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    if (mode == "Kuis") {
                        Text("Skor terbaik Kuis ${level.name}: ${store.bestScore(level)} / 10")
                    } else {
                        Text("Latihan ${level.name} selesai: ${store.practiceCount(level)} sesi.")
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        Button(onClick = { startSession() }, modifier = Modifier.weight(1f)) { Text(if (mode == "Kuis") "Ulangi Kuis" else "Ulangi Latihan") }
                        Button(onClick = onBack, modifier = Modifier.weight(1f)) { Text("Beranda") }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    SakuraLabel("Pembahasan:")
                }
                items(answers) { (q, sel) ->
                    // Pembahasan hanya untuk dibaca — baris biasa, bukan Card.
                    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                        Text(q.question, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                        SakuraBody("Jawabanmu: ${q.options[sel]}")
                        SakuraBody("Jawaban benar: ${q.options[q.correctIndex]}")
                        SakuraBody(q.explanation)
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.primaryContainer)
                }
            }
        }
    }
}
