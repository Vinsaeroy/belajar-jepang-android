package id.jepang.belajar.ui.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.jepang.belajar.data.JlptLevel
import id.jepang.belajar.data.kanjiForLevel
import id.jepang.belajar.ui.theme.SakuraBlossom
import id.jepang.belajar.ui.theme.SakuraBody
import id.jepang.belajar.ui.theme.SakuraCaption
import id.jepang.belajar.ui.theme.SakuraLabel
import id.jepang.belajar.ui.theme.SakuraPetalRow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KanjiScreen(onBack: () -> Unit) {
    var level by remember { mutableStateOf(JlptLevel.N5) }
    val list = kanjiForLevel(level)
    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("Kanji") },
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
            SakuraCaption("Materi inti terseleksi: 20 kanji per level, 100+ kanji total.")
            // Chip level bisa digeser horizontal agar tidak terpotong di layar sempit.
            Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())) {
                for (lv in JlptLevel.values()) {
                    FilterChip(selected = level == lv, onClick = { level = lv }, label = { Text(lv.name) }, modifier = Modifier.padding(end = 4.dp))
                }
            }
            SakuraLabel("${list.size} kanji — level ${level.name}", modifier = Modifier.padding(vertical = 6.dp))
        }
        LazyColumn(modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
            items(list) { k ->
                // Baris daftar biasa, BUKAN Card: entri kanji ini hanya
                // untuk dibaca, jadi tidak boleh tampil seperti tombol.
                Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                    SakuraBlossom(
                        modifier = Modifier.size(20.dp).padding(top = 4.dp),
                        petalColor = MaterialTheme.colorScheme.primary
                    )
                    Column(modifier = Modifier.weight(1f).padding(start = 10.dp)) {
                        Text(k.kanji, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                        Text(k.meaning, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        SakuraBody("On: ${k.onReading}")
                        SakuraBody("Kun: ${k.kunReading}")
                        SakuraBody("Contoh: ${k.exampleWord} (${k.exampleReading}) — ${k.exampleMeaning}")
                    }
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.primaryContainer)
            }
        }
    }
}
