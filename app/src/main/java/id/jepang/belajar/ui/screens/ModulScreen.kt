package id.jepang.belajar.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.jepang.belajar.data.Modul
import id.jepang.belajar.data.modulList
import id.jepang.belajar.ui.theme.AppCard
import id.jepang.belajar.ui.theme.AppOutlinedButton
import id.jepang.belajar.ui.theme.AppTopBar
import id.jepang.belajar.ui.theme.MaxContentWidth
import id.jepang.belajar.ui.theme.SakuraBody
import id.jepang.belajar.ui.theme.SakuraCaption
import id.jepang.belajar.ui.theme.SakuraLabel
import id.jepang.belajar.ui.theme.SakuraSectionTitle

/**
 * Layar Modul Belajar: daftar 8 modul rangkuman (by JEO FUCX) dan
 * tampilan detail per modul. Semua tombol, kartu, dan teks memakai
 * komponen design system (AppCard, AppOutlinedButton, hierarki teks
 * Sakura) — tidak ada komponen bawaan Compose yang polos.
 */
@Composable
fun ModulScreen(onBack: () -> Unit) {
    var selected by remember { mutableStateOf<Modul?>(null) }
    val current = selected
    Column(modifier = Modifier.fillMaxSize().widthIn(max = MaxContentWidth)) {
        AppTopBar(title = if (current == null) "Modul Belajar" else "Modul ${current.id}")
        if (current == null) {
            ModulList(onBack = onBack, onSelect = { selected = it })
        } else {
            ModulDetail(modul = current, onBackToList = { selected = null })
        }
    }
}

@Composable
private fun ModulList(onBack: () -> Unit, onSelect: (Modul) -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        Spacer(modifier = Modifier.height(12.dp))
        AppOutlinedButton(text = "Kembali", onClick = onBack)
        Spacer(modifier = Modifier.height(8.dp))
        SakuraCaption("8 modul rangkuman belajar (by JEO FUCX): dari hiragana dan katakana sampai pola kalimat, golongan kata kerja, ungkapan sehari-hari, kosakata, kanji, dan bentuk waktu.")
        Spacer(modifier = Modifier.height(8.dp))
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(modulList) { modul ->
                AppCard(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                    onClick = { onSelect(modul) }
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(MaterialTheme.colorScheme.primary, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = modul.id.toString(),
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                        Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                            Text(
                                text = modul.title,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            SakuraCaption(modul.subtitle)
                            Spacer(modifier = Modifier.height(6.dp))
                            SakuraBody(modul.description)
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                SakuraCaption("${modul.sections.size} bagian — ketuk untuk membaca")
                                Spacer(modifier = Modifier.weight(1f))
                                Text(
                                    text = "›",
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun ModulDetail(modul: Modul, onBackToList: () -> Unit) {
    LazyColumn(modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        item {
            Spacer(modifier = Modifier.height(12.dp))
            AppOutlinedButton(text = "‹ Daftar Modul", onClick = onBackToList)
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = modul.title,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            SakuraCaption(modul.subtitle)
            Spacer(modifier = Modifier.height(8.dp))
            SakuraBody(modul.description)
            Spacer(modifier = Modifier.height(4.dp))
        }
        items(modul.sections) { section ->
            AppCard(
                modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                containerColor = MaterialTheme.colorScheme.surface
            ) {
                Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                    SakuraSectionTitle(section.title)
                    for (point in section.points) {
                        SakuraBody(
                            text = "•  $point",
                            modifier = Modifier.padding(bottom = 6.dp)
                        )
                    }
                    if (section.examples.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(4.dp))
                        SakuraLabel("Contoh:")
                        Spacer(modifier = Modifier.height(6.dp))
                        for (example in section.examples) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 6.dp)
                                    .background(
                                        MaterialTheme.colorScheme.primaryContainer,
                                        RoundedCornerShape(12.dp)
                                    )
                                    .padding(12.dp)
                            ) {
                                SakuraBody(example)
                            }
                        }
                    }
                }
            }
        }
        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}
