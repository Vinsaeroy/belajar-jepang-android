package id.jepang.belajar.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.res.painterResource
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.jepang.belajar.R
import id.jepang.belajar.data.JlptLevel
import id.jepang.belajar.data.ProgressStore
import id.jepang.belajar.data.jlptTargets
import id.jepang.belajar.data.scopeNote

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(store: ProgressStore, onNavigate: (String) -> Unit) {
    val streak = remember { store.streak() }
    val totalQuizzes = remember { store.totalQuizzes() }
    val menu = listOf(
        Triple("Kana", "Hiragana & Katakana", "kana"),
        Triple("Kosakata", "200 kata inti N5–N1", "vocab"),
        Triple("Kanji", "100+ kanji inti N5–N1", "kanji"),
        Triple("Tata Bahasa", "50 pola N5–N1", "grammar"),
        Triple("Kuis", "10 soal per level", "quiz"),
        Triple("Flashcard", "Kartu hafalan", "flashcards")
    )
    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Logo Bisa Ke Jepang",
            modifier = Modifier.size(72.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text("Bisa Ke Jepang", fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Text("Dari dasar sampai JLPT N1", fontSize = 16.sp, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(12.dp))
        Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Streak belajar: $streak hari", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text("Total kuis selesai: $totalQuizzes")
                Text("Ketuk menu di bawah untuk mulai belajar hari ini.")
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text("Progres kuis per level (skor terbaik / 10)", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(6.dp))
        for (level in JlptLevel.values()) {
            val best = store.bestScore(level)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(level.name)
                Text("$best / 10")
            }
            LinearProgressIndicator(progress = { best / 10f }, modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp))
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text("Riwayat latihan per level", fontWeight = FontWeight.Bold)
        for (level in JlptLevel.values()) {
            val count = store.practiceCount(level)
            val total = store.practiceTotalAnswered(level)
            Text("${level.name}: $count sesi latihan • $total soal dijawab", fontSize = 13.sp)
        }
        Spacer(modifier = Modifier.height(12.dp))
        // Menu as plain rows inside the scrollable column. The previous
        // LazyVerticalGrid with weight(1f) collapsed to zero height because
        // the fixed content above it already filled the screen, so the
        // Kana / Kosakata / Kanji / Tata Bahasa / Kuis / Flashcard cards
        // were invisible and untappable.
        for (row in menu.chunked(2)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                for ((title, desc, route) in row) {
                    Card(onClick = { store.markStudiedToday(); onNavigate(route) }, modifier = Modifier.weight(1f)) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(title, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                            Text(desc, fontSize = 13.sp)
                        }
                    }
                }
                if (row.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text("Tentang isi aplikasi", fontWeight = FontWeight.Bold)
                Text(scopeNote, fontSize = 13.sp)
                Spacer(modifier = Modifier.height(6.dp))
                for (level in JlptLevel.values()) {
                    Text(jlptTargets[level] ?: "", fontSize = 12.sp)
                }
            }
        }
    }
}
