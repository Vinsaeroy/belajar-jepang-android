package id.jepang.belajar.ui.theme

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Dekorasi sakura: bunga 5 kelopak yang digambar dengan Canvas.
 * Ringan, tanpa dependensi baru, tanpa emoji.
 */
@Composable
fun SakuraBlossom(
    modifier: Modifier = Modifier,
    petalColor: Color = SakuraLight,
    centerColor: Color = SakuraDeep
) {
    Canvas(modifier = modifier) {
        val r = size.minDimension / 2f
        val petalLen = r * 0.98f
        val petalWid = r * 0.66f
        // Satu kelopak: bentuk tetesan yang mengarah ke atas dari pusat bunga.
        val petal = Path().apply {
            moveTo(0f, 0f)
            cubicTo(petalWid, -petalLen * 0.4f, petalWid * 0.85f, -petalLen, 0f, -petalLen)
            cubicTo(-petalWid * 0.85f, -petalLen, -petalWid, -petalLen * 0.4f, 0f, 0f)
        }
        translate(left = center.x, top = center.y) {
            for (i in 0 until 5) {
                rotate(degrees = i * 72f) {
                    drawPath(petal, petalColor)
                }
            }
            // Putik bunga: lingkaran pink tua dengan titik kuning di tengah.
            drawCircle(color = centerColor, radius = r * 0.24f, center = Offset.Zero)
            drawCircle(color = Color(0xFFFFD166), radius = r * 0.10f, center = Offset.Zero)
        }
    }
}

/**
 * Hierarki tipografi bersama — satu gaya untuk setiap peran teks di semua layar,
 * supaya teks dan label rapi dan konsisten (tidak ada ukuran acak per layar).
 * Isi teks tidak berubah, hanya penyajiannya.
 */

/** Judul bagian (section): 18sp, tebal, dengan jarak vertikal yang konsisten. */
@Composable
fun SakuraSectionTitle(text: String, modifier: Modifier = Modifier) {
    // Bunga kecil di depan judul — judul bagian jadi hiasan, bukan teks polos.
    Row(
        modifier = modifier.padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
    ) {
        SakuraBlossom(modifier = Modifier.size(18.dp), petalColor = SakuraPink)
        Text(text, fontWeight = FontWeight.Bold, fontSize = 18.sp)
    }
}

/**
 * Baris info biasa (bukan kartu / bukan tombol): bunga kecil + teks.
 * Dipakai untuk penjelasan yang tidak boleh terlihat seperti tombol.
 */
@Composable
fun SakuraInfoRow(text: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = androidx.compose.ui.Alignment.Top
    ) {
        SakuraBlossom(modifier = Modifier.size(16.dp).padding(top = 2.dp), petalColor = SakuraLight)
        Text(text, fontSize = 14.sp, modifier = Modifier.weight(1f))
    }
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
    Row(modifier = modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, fontSize = 14.sp)
        Text(value, fontSize = 14.sp, fontWeight = FontWeight.Bold)
    }
}

/**
 * Deretan bunga sakura kecil sebagai pembatas / hiasan di bawah judul layar.
 * Bunganya statis (tidak bergoyang, tidak berputar) sesuai permintaan
 * pengguna — hiasan tetap ada, gerakannya dihapus.
 */
@Composable
fun SakuraPetalRow(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.Center
    ) {
        val colors = listOf(SakuraPink, SakuraLight, SakuraDeep, SakuraLight, SakuraPink)
        for ((i, color) in colors.withIndex()) {
            SakuraBlossom(
                modifier = Modifier
                    .size(if (i == 2) 22.dp else 16.dp)
                    .padding(2.dp)
                    .alpha(0.9f),
                petalColor = color
            )
        }
    }
}
