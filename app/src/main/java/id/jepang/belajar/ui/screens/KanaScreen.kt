package id.jepang.belajar.ui.screens

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.jepang.belajar.data.Kana
import id.jepang.belajar.data.ProgressStore
import id.jepang.belajar.data.dakutenRowLabels
import id.jepang.belajar.data.hiraganaDakutenRows
import id.jepang.belajar.data.hiraganaGojuonRowLabels
import id.jepang.belajar.data.hiraganaGojuonRows
import id.jepang.belajar.data.hiraganaN
import id.jepang.belajar.data.hiraganaYouonRows
import id.jepang.belajar.data.katakanaDakutenRows
import id.jepang.belajar.data.katakanaGojuonRows
import id.jepang.belajar.data.katakanaN
import id.jepang.belajar.data.katakanaYouonRows
import id.jepang.belajar.data.specialKanaList
import id.jepang.belajar.data.youonRowLabels
import id.jepang.belajar.ui.theme.SakuraBody
import id.jepang.belajar.ui.theme.SakuraCaption
import id.jepang.belajar.ui.theme.SakuraLabel
import id.jepang.belajar.ui.theme.SakuraPetalRow
import id.jepang.belajar.ui.theme.SakuraSectionTitle
import java.util.Locale

/**
 * Tabel Gojuuon: baris = konsonan, kolom = vokal (a, i, u, e, o).
 * Baris ya hanya berisi ya / yu / yo (kolom i dan e kosong),
 * baris wa hanya berisi wa / wo (kolom i, u, e kosong), ん berdiri sendiri.
 * Dakuten dan youon ditampilkan terpisah, dengan pola baris yang sama.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KanaScreen(store: ProgressStore, onBack: () -> Unit) {
    val context = LocalContext.current
    var isHiragana by remember { mutableStateOf(true) }
    var selected by remember { mutableStateOf<Kana?>(null) }
    var ttsReady by remember { mutableStateOf(false) }
    var learned by remember { mutableStateOf(store.learnedKana()) }

    val tts = remember {
        TextToSpeech(context) { status ->
            ttsReady = status == TextToSpeech.SUCCESS
        }
    }
    DisposableEffect(Unit) {
        onDispose {
            try { tts.stop(); tts.shutdown() } catch (_: Exception) { }
        }
    }

    fun speak(kana: Kana) {
        selected = kana
        if (ttsReady) {
            try {
                tts.language = Locale.JAPANESE
                tts.speak(kana.kana, TextToSpeech.QUEUE_FLUSH, null, "kana")
            } catch (_: Exception) { }
        }
    }

    val gojuonRows = if (isHiragana) hiraganaGojuonRows else katakanaGojuonRows
    val dakutenRows = if (isHiragana) hiraganaDakutenRows else katakanaDakutenRows
    val youonRows = if (isHiragana) hiraganaYouonRows else katakanaYouonRows
    val nKana = if (isHiragana) hiraganaN else katakanaN
    val allKana = gojuonRows.flatten().filterNotNull() + dakutenRows.flatten().filterNotNull() +
        youonRows.flatten().filterNotNull() + listOf(nKana)
    val learnedCount = allKana.count { learned.contains(it.kana) }

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("Kana") },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
            )
        )
        SakuraPetalRow()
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
            SakuraCaption(
                "Ketuk huruf untuk mendengar pelafalannya (Text-to-Speech Jepang). " +
                    "Lalu tekan \"Tandai hafal\" untuk menandai huruf yang sudah dihafal."
            )
            if (!ttsReady) {
                Text(
                    "Audio TTS belum siap di perangkat ini — huruf tetap bisa dipelajari.",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            SakuraLabel("Hafal: $learnedCount / ${allKana.size}")
            selected?.let { k ->
                Text("Dipilih: ${k.kana} — ${k.romaji}", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                val isLearned = learned.contains(k.kana)
                Button(onClick = {
                    store.toggleKana(k.kana)
                    learned = store.learnedKana()
                }) {
                    Text(if (isLearned) "Batal hafal" else "Tandai hafal")
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(selected = isHiragana, onClick = { isHiragana = true }, label = { Text("Hiragana") })
                FilterChip(selected = !isHiragana, onClick = { isHiragana = false }, label = { Text("Katakana") })
            }

            SakuraSectionTitle("Tabel Gojuuon")
            GojuonTable(
                rows = gojuonRows,
                labels = hiraganaGojuonRowLabels,
                learned = learned,
                onSpeak = ::speak
            )
            // Baris ん: hanya satu sel di kolom a
            Row(modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("n", modifier = Modifier.width(36.dp), textAlign = TextAlign.Center, fontWeight = FontWeight.Bold)
                KanaCell(kana = nKana, learned = learned.contains(nKana.kana), onSpeak = ::speak, modifier = Modifier.weight(1f))
                Spacer(modifier = Modifier.weight(1f))
                Spacer(modifier = Modifier.weight(1f))
                Spacer(modifier = Modifier.weight(1f))
                Spacer(modifier = Modifier.weight(1f))
            }

            SakuraSectionTitle("Dakuten")
            GojuonTable(
                rows = dakutenRows,
                labels = dakutenRowLabels,
                learned = learned,
                onSpeak = ::speak
            )

            SakuraSectionTitle("Youon")
            SakuraCaption("Bunyi gabungan: kolom ya / yu / yo (kolom i dan e kosong).")
            GojuonTable(
                rows = youonRows,
                labels = youonRowLabels,
                learned = learned,
                onSpeak = ::speak
            )

            SakuraSectionTitle("Kana Khusus")
            SakuraCaption("Bukan bagian tabel gojuuon — ditampilkan terpisah agar tidak menyesatkan.")
            for (special in specialKanaList) {
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("${special.kana} — ${special.name}", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        SakuraBody(special.explanation)
                        SakuraBody("Contoh: ${special.example} (${special.exampleReading})")
                        Button(onClick = {
                            if (ttsReady) {
                                try {
                                    tts.language = Locale.JAPANESE
                                    tts.speak(special.speakText, TextToSpeech.QUEUE_FLUSH, null, "special")
                                } catch (_: Exception) { }
                            }
                        }) { Text("Dengarkan contoh") }
                    }
                }
            }
            SakuraSectionTitle("Huruf yang Mirip")
            SakuraCaption("Huruf-huruf ini sering tertukar — perhatikan goresan dan bunyinya, jangan hafal bentuknya saja.")
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("シ (shi) vs ツ (tsu)", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    SakuraBody("Perhatikan arah goresan — シ goresannya mengarah ke bawah-kiri, ツ lebih tegak / ke bawah-kanan. Jangan hafal bentuknya saja, hafal bunyinya.")
                }
            }
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("ソ (so) vs ン (n)", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    SakuraBody("ソ punya dua goresan, ン hanya satu goresan.")
                }
            }
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("Yang sering tertukar pemula", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    SakuraBody("さ (sa) vs ち (chi) di hiragana, dan ク (ku) vs ケ (ke) di katakana.")
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun GojuonTable(
    rows: List<List<Kana?>>,
    labels: List<String>,
    learned: Set<String>,
    onSpeak: (Kana) -> Unit
) {
    // Header kolom vokal: a i u e o
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Spacer(modifier = Modifier.width(36.dp))
        for (vowel in listOf("a", "i", "u", "e", "o")) {
            Text(
                vowel,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
    for ((rowIndex, row) in rows.withIndex()) {
        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(
                labels[rowIndex],
                modifier = Modifier.width(36.dp),
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold
            )
            for (cell in row) {
                if (cell == null) {
                    Spacer(modifier = Modifier.weight(1f))
                } else {
                    KanaCell(
                        kana = cell,
                        learned = learned.contains(cell.kana),
                        onSpeak = onSpeak,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun KanaCell(kana: Kana, learned: Boolean, onSpeak: (Kana) -> Unit, modifier: Modifier = Modifier) {
    Card(
        onClick = { onSpeak(kana) },
        modifier = modifier.padding(2.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (learned) MaterialTheme.colorScheme.primaryContainer
            else MaterialTheme.colorScheme.surface
        )
    ) {
        Box(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp, horizontal = 2.dp), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(kana.kana, fontSize = 20.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                Text(kana.romaji, fontSize = 11.sp, textAlign = TextAlign.Center)
                if (learned) Text("✓", fontSize = 11.sp, color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}
