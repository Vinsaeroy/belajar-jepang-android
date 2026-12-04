package id.jepang.belajar.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Hierarki tipografi bersama — satu gaya untuk setiap peran teks di semua layar,
 * supaya teks dan label rapi dan konsisten (tidak ada ukuran acak per layar).
 * Isi teks tidak berubah, hanya penyajiannya.
 *
 * Hiasan bunga sakura DIHAPUS atas permintaan pengguna (mengganggu):
 * tidak ada lagi ikon bunga kecil di judul bagian, baris info, maupun
 * deretan pembatas di bawah judul layar.
 */

/** Judul bagian (section): 18sp, tebal, dengan jarak vertikal yang konsisten. */
@Composable
fun SakuraSectionTitle(text: String, modifier: Modifier = Modifier) {
    Text(
        text,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        modifier = modifier.padding(vertical = 8.dp)
    )
}

/**
 * Baris info biasa (bukan kartu / bukan tombol): teks penjelasan
 * yang tidak boleh terlihat seperti tombol.
 */
@Composable
fun SakuraInfoRow(text: String, modifier: Modifier = Modifier) {
    Text(text, fontSize = 14.sp, modifier = modifier.padding(vertical = 4.dp))
}

/** Label kecil yang menonjol (mis. "Kategori latihan:", "Pembahasan:"): 15sp, tebal. */
@Composable
fun SakuraLabel(text: String, modifier: Modifier = Modifier) {
    Text(
        text,
        fontWeight = FontWeight.Bold,
        fontSize = 15.sp,
        modifier = modifier
    )
}

/** Teks isi: 14sp. */
@Composable
fun SakuraBody(text: String, modifier: Modifier = Modifier, textAlign: TextAlign = TextAlign.Start) {
    Text(text, fontSize = 14.sp, modifier = modifier, textAlign = textAlign)
}

/** Keterangan kecil: 13sp, warna redup agar tidak bersaing dengan isi. */
@Composable
fun SakuraCaption(text: String, modifier: Modifier = Modifier, textAlign: TextAlign = TextAlign.Start) {
    Text(
        text,
        fontSize = 13.sp,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = modifier,
        textAlign = textAlign
    )
}

/** Baris label — nilai yang sejajar rapi (mis. "N5" ... "0 / 10"). */
@Composable
fun SakuraLabelRow(label: String, value: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, fontSize = 14.sp)
        Text(value, fontSize = 14.sp, fontWeight = FontWeight.Bold)
    }
}
