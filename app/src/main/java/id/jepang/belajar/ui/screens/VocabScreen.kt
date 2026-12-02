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
import androidx.compose.material3.OutlinedTextField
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
import id.jepang.belajar.data.vocabForLevel
import id.jepang.belajar.ui.theme.SakuraBlossom
import id.jepang.belajar.ui.theme.SakuraBody
import id.jepang.belajar.ui.theme.SakuraCaption
import id.jepang.belajar.ui.theme.SakuraLabel
import id.jepang.belajar.ui.theme.SakuraPetalRow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VocabScreen(onBack: () -> Unit) {
    var level by remember { mutableStateOf(JlptLevel.N5) }
    var query by remember { mutableStateOf("") }
    val all = vocabForLevel(level)
    val shown = if (query.isBlank()) all else all.filter {
        it.japanese.contains(query) || it.reading.contains(query) ||
            it.romaji.contains(query.lowercase()) || it.meaning.contains(query)
    }
    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("Kosakata") },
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
            SakuraCaption("Materi inti terseleksi: 40 kata per level, 200 kata total.")
            // Chip level bisa digeser horizontal agar tidak terpotong di layar sempit.
            Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())) {
                for (lv in JlptLevel.values()) {
                    FilterChip(selected = level == lv, onClick = { level = lv }, label = { Text(lv.name) }, modifier = Modifier.padding(end = 4.dp))
                }
            }
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text("Cari kata / arti") },
                modifier = Modifier.fillMaxWidth()
            )
            SakuraLabel("${shown.size} kata — level ${level.name}", modifier = Modifier.padding(vertical = 6.dp))
        }
        LazyColumn(modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
            if (shown.isEmpty()) {
                item {
                    // Hasil pencarian kosong sebelumnya menampilkan layar
                    // kosong tanpa penjelasan — sekarang ada pesannya.
                    SakuraBody("Tidak ada kata yang cocok — coba kata atau arti lain.")
                }
            }
            items(shown) { v ->
                // Baris daftar biasa, BUKAN Card: entri kosakata ini hanya
                // untuk dibaca, jadi tidak boleh tampil seperti tombol yang
                // bisa diketuk (sebelumnya Card tanpa onClick).
                Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                    SakuraBlossom(
                        modifier = Modifier.size(20.dp).padding(top = 4.dp),
                        petalColor = MaterialTheme.colorScheme.primary
                    )
                    Column(modifier = Modifier.weight(1f).padding(start = 10.dp)) {
                        Text("${v.japanese}  ${v.reading}", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text("${v.romaji} — ${v.meaning}", fontSize = 15.sp)
                        SakuraBody("Contoh: ${v.exampleJa}")
                        SakuraBody(v.exampleId)
                    }
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.primaryContainer)
            }
        }
    }
}
