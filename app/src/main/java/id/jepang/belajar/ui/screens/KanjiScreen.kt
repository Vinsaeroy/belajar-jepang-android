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
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import id.jepang.belajar.ui.theme.AppBackButton
import id.jepang.belajar.ui.theme.AppCard
import id.jepang.belajar.ui.theme.AppChip
import id.jepang.belajar.ui.theme.AppTopBar
import id.jepang.belajar.ui.theme.SakuraBody
import id.jepang.belajar.ui.theme.SakuraCaption
import id.jepang.belajar.ui.theme.SakuraLabel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KanjiScreen(onBack: () -> Unit) {
    var level by remember { mutableStateOf(JlptLevel.N5) }
    val list = kanjiForLevel(level)
    Column(modifier = Modifier.fillMaxSize()) {
        AppTopBar("Kanji")
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            AppBackButton(onBack = onBack)
            Spacer(modifier = Modifier.height(8.dp))
            SakuraCaption("Materi inti terseleksi: 40 kanji per level, 200 kanji total.")
            // Chip level bisa digeser horizontal agar tidak terpotong di layar sempit.
            Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())) {
                for (lv in JlptLevel.values()) {
                    AppChip(selected = level == lv, onClick = {  level = lv  }, label = lv.name, modifier = Modifier.padding(end = 4.dp))
                }
            }
            SakuraLabel("${list.size} kanji — level ${level.name}", modifier = Modifier.padding(vertical = 6.dp))
        }
        LazyColumn(modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
            items(list) { k ->
                // Kartu daftar baca-saja lewat AppCard (tanpa onClick):
                // entri kanji hanya untuk dibaca, bukan tombol.
                AppCard(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(k.kanji, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                        Text(k.meaning, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        SakuraBody("On: ${k.onReading}")
                        SakuraBody("Kun: ${k.kunReading}")
                        SakuraBody("Contoh: ${k.exampleWord} (${k.exampleReading}) — ${k.exampleMeaning}")
                    }
                }
            }
        }
    }
}
