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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.res.painterResource
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.jepang.belajar.R
import id.jepang.belajar.data.JlptLevel
import id.jepang.belajar.data.ProgressStore
import id.jepang.belajar.data.sswFields
import id.jepang.belajar.ui.theme.SakuraBody
import id.jepang.belajar.ui.theme.SakuraCaption
import id.jepang.belajar.ui.theme.SakuraLabelRow
import id.jepang.belajar.ui.theme.SakuraSectionTitle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    store: ProgressStore,
    themeMode: String = "system",
    onThemeModeChange: (String) -> Unit = {},
    onNavigate: (String) -> Unit
) {
    val streak = remember { store.streak() }
    val totalQuizzes = remember { store.totalQuizzes() }
    val menu = listOf(
        Triple("Kana", "Hiragana & Katakana", "kana"),
        Triple("Kosakata", "1250 kata inti N5–N1", "vocab"),
        Triple("Kanji", "200 kanji inti N5–N1", "kanji"),
        Triple("Tata Bahasa", "100 pola N5–N1", "grammar"),
        Triple("Kuis", "10 soal per level", "quiz"),
        Triple("Ujian", "Simulasi ujian N5–N1", "exam"),
        Triple("Ujian JFT-Basic", "Simulasi JFT-Basic 48 soal, 60 menit", "jft_exam"),
        Triple("Ujian SSW", "Simulasi ujian SSW 8 bidang", "ssw_exam"),
        Triple("Flashcard", "Kartu hafalan", "flashcards")
    )
    // Hanya level yang sudah ada progresnya yang ditampilkan — baris 0/10
    // yang kosong disembunyikan, supaya beranda tidak penuh angka nol.
    val levelsWithBest = JlptLevel.values().filter { store.bestScore(it) > 0 }
    val levelsWithPractice = JlptLevel.values().filter { store.practiceCount(it) > 0 }
    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        // Header: logo + judul di tengah.
        Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo Otodidak Bisa",
                modifier = Modifier.size(96.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text("Otodidak Bisa", fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Text("Dari dasar sampai JLPT N1", fontSize = 16.sp, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(12.dp))
            Button(
                onClick = { store.markStudiedToday(); onNavigate("kana") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Mulai Belajar Hari Ini  ›", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        // Kartu streak: SEKARANG BISA DIKETUK — membuka Kuis. Sebelumnya kartu
        // ini tampil seperti tombol tapi tidak merespons ketukan sama sekali.
        // Kartu Targetku (SSW): selalu terlihat di atas kartu streak.
        // Belum ada target -> ajak pilih; sudah ada -> tampilkan target,
        // syarat bahasa (selalu N4 untuk SSW 1), skor terbaik & jumlah ujian.
        val targetField = sswFields.firstOrNull { it.id == store.sswTargetField() }
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                if (targetField == null) {
                    Text("Pilih Target SSW-mu", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    SakuraBody("Pilih satu bidang SSW supaya belajar kamu fokus ke bidang itu.")
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(onClick = { store.markStudiedToday(); onNavigate("ssw_exam") }) {
                        Text("Pilih Target")
                    }
                } else {
                    Text("Targetku: SSW ${targetField.nameId}", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    SakuraBody("Syarat bahasa: JLPT N4 / JFT-Basic A2")
                    val bestSsw = store.bestSswScore(targetField.id)
                    val countSsw = store.sswCount(targetField.id)
                    SakuraLabelRow(
                        "Skor terbaik Ujian SSW",
                        if (bestSsw > 0) "$bestSsw / ${targetField.questionCount}" else "Belum pernah ujian"
                    )
                    SakuraLabelRow("Ujian sudah diambil", "$countSsw x")
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = { store.markStudiedToday(); onNavigate("ssw_exam") },
                            modifier = Modifier.weight(1f)
                        ) { Text("Latihan Ujian SSW") }
                        Button(
                            onClick = { store.markStudiedToday(); onNavigate("quiz") },
                            modifier = Modifier.weight(1f)
                        ) { Text("Kuis N4") }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = { store.markStudiedToday(); onNavigate("jft_exam") },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Latihan JFT-Basic") }
                }
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        Card(
            onClick = { onNavigate("quiz") },
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    if (streak > 0 || totalQuizzes > 0) {
                        Text("Streak belajar: $streak hari", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text("Total kuis selesai: $totalQuizzes")
                    } else {
                        Text("Belum ada streak — mulai hari ini!", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text("Ketuk kartu ini untuk mulai kuis pertama kamu.")
                    }
                    SakuraBody("Ketuk untuk membuka Kuis  ›")
                }
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        // Progres kuis: hanya level yang sudah dimainkan. Kalau belum ada
        // satupun, bagian ini disembunyikan (bukan 5 baris 0/10).
        if (levelsWithBest.isNotEmpty()) {
            SakuraSectionTitle("Progres kuis per level (skor terbaik / 10)")
            for (level in levelsWithBest) {
                val best = store.bestScore(level)
                Card(
                    onClick = { onNavigate("quiz") },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        SakuraLabelRow(level.name, "$best / 10")
                        LinearProgressIndicator(
                            progress = { best / 10f },
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            color = MaterialTheme.colorScheme.primary,
                            trackColor = MaterialTheme.colorScheme.primaryContainer
                        )
                        SakuraCaption("Ketuk untuk lanjut kuis ${level.name}  ›")
                    }
                }
            }
        }
        // Riwayat latihan: hanya level yang sudah ada sesinya. Kalau belum
        // ada, bagian ini disembunyikan (bukan 5 baris "0 sesi • 0 soal").
        if (levelsWithPractice.isNotEmpty()) {
            SakuraSectionTitle("Riwayat latihan per level")
            for (level in levelsWithPractice) {
                val count = store.practiceCount(level)
                val total = store.practiceTotalAnswered(level)
                SakuraCaption("${level.name}: $count sesi latihan • $total soal dijawab")
            }
            Spacer(modifier = Modifier.height(12.dp))
        }
        SakuraSectionTitle("Belajar")
        for (row in menu.chunked(2)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                for ((title, desc, route) in row) {
                    Card(
                        onClick = { store.markStudiedToday(); onNavigate(route) },
                        modifier = Modifier.weight(1f),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(title, fontWeight = FontWeight.Bold, fontSize = 17.sp, color = MaterialTheme.colorScheme.primary)
                                SakuraCaption(desc)
                            }
                            Text("›", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
                if (row.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
        // Kartu "Tentang isi aplikasi" + daftar target JLPT (N1 ~10.000 kata
        // dst.) DIHAPUS: itu disclaimer, bukan materi belajar, dan kartunya
        // tampil seperti tombol tapi tidak bisa diketuk.
        // Pilihan mode tampilan: Terang / Gelap / Ikuti sistem.
        SakuraSectionTitle("Mode tampilan")
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            for ((mode, label) in listOf("light" to "Terang", "dark" to "Gelap", "system" to "Sistem")) {
                if (mode == themeMode) {
                    Button(onClick = { onThemeModeChange(mode) }, modifier = Modifier.weight(1f)) { Text(label) }
                } else {
                    OutlinedButton(onClick = { onThemeModeChange(mode) }, modifier = Modifier.weight(1f)) { Text(label) }
                }
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            "Selamat belajar! Sedikit demi sedikit, setiap hari.",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
    }
}
