package id.jepang.belajar.ui.screens

import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.jepang.belajar.data.JlptLevel
import id.jepang.belajar.data.ProgressStore
import id.jepang.belajar.data.hiraganaBasic
import id.jepang.belajar.data.vocabForLevel
import id.jepang.belajar.ui.theme.SakuraBlossom
import id.jepang.belajar.ui.theme.SakuraCaption
import id.jepang.belajar.ui.theme.SakuraLabel
import id.jepang.belajar.ui.theme.SakuraPetalRow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FlashcardScreen(store: ProgressStore, onBack: () -> Unit) {
    var mode by remember { mutableStateOf("Kana") }
    var level by remember { mutableStateOf(JlptLevel.N5) }
    var index by remember { mutableStateOf(0) }
    var flipped by remember { mutableStateOf(false) }

    val kanaDeck = remember { hiraganaBasic }
    val vocabDeck = remember(level) { vocabForLevel(level) }
    val total = if (mode == "Kana") kanaDeck.size else vocabDeck.size
    val safeIndex = index.coerceIn(0, maxOf(0, total - 1))

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("Flashcard") },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
            )
        )
        SakuraPetalRow()
        // Seluruh isi bisa di-scroll: kartu 240dp + tombol bisa meluap di layar kecil / landscape.
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            Row {
                Button(onClick = onBack) { Text("Kembali") }
            }
            Spacer(modifier = Modifier.height(8.dp))
            SakuraCaption("Ketuk kartu untuk membaliknya.")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(selected = mode == "Kana", onClick = { mode = "Kana"; index = 0; flipped = false }, label = { Text("Kana") })
                FilterChip(selected = mode == "Kosakata", onClick = { mode = "Kosakata"; index = 0; flipped = false }, label = { Text("Kosakata") })
            }
            if (mode == "Kosakata") {
                Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())) {
                    for (lv in JlptLevel.values()) {
                        FilterChip(selected = level == lv, onClick = { level = lv; index = 0; flipped = false }, label = { Text(lv.name) }, modifier = Modifier.padding(end = 4.dp))
                    }
                }
            }
            SakuraLabel("Kartu ${safeIndex + 1} / $total", modifier = Modifier.padding(vertical = 8.dp))
            Card(
                onClick = { flipped = !flipped },
                modifier = Modifier.fillMaxWidth().height(240.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(modifier = Modifier.fillMaxSize().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                    SakuraBlossom(modifier = Modifier.size(28.dp))
                    Spacer(modifier = Modifier.height(8.dp))
                    if (mode == "Kana") {
                        val k = kanaDeck[safeIndex]
                        if (!flipped) {
                            Text(k.kana, fontSize = 72.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                            SakuraCaption("Ketuk untuk melihat romaji", textAlign = TextAlign.Center)
                        } else {
                            Text(k.romaji, fontSize = 40.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                            Text(k.kana, fontSize = 24.sp)
                        }
                    } else {
                        val v = vocabDeck[safeIndex]
                        if (!flipped) {
                            Text(v.japanese, fontSize = 56.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                            Text(v.reading, fontSize = 20.sp, textAlign = TextAlign.Center)
                            SakuraCaption("Ketuk untuk melihat arti", textAlign = TextAlign.Center)
                        } else {
                            Text(v.meaning, fontSize = 32.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                            Text("${v.romaji} — ${v.exampleJa}", fontSize = 15.sp, textAlign = TextAlign.Center)
                            Text(v.exampleId, fontSize = 14.sp, textAlign = TextAlign.Center)
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                Button(onClick = { index = if (safeIndex > 0) safeIndex - 1 else total - 1; flipped = false }, modifier = Modifier.weight(1f)) { Text("Sebelumnya") }
                Button(onClick = { index = if (safeIndex + 1 < total) safeIndex + 1 else 0; flipped = false; store.markStudiedToday() }, modifier = Modifier.weight(1f)) { Text("Berikutnya") }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { index = (0 until total).random(); flipped = false }, modifier = Modifier.fillMaxWidth()) { Text("Acak") }
            Spacer(modifier = Modifier.height(8.dp))
            SakuraPetalRow()
        }
    }
}
