package id.jepang.belajar.ui.theme

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.sin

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
 * Kelopak sakura yang jatuh perlahan di latar belakang layar.
 *
 * Cara pakai: letakkan sebagai anak PERTAMA di dalam sebuah Box, dengan isi
 * layar sesudahnya — jadi kelopak selalu di belakang teks, kartu, dan tombol,
 * tidak pernah menutupi apa pun, dan tidak menangkap sentuhan (tidak ada
 * onClick / clickable di sini). Satu animasi 0..1 untuk semua kelopak —
 * murah: satu Canvas digambar ulang, tiap kelopak hanya dihitung dari
 * progress + fasenya sendiri. Kelopak memudar saat muncul di atas dan saat
 * sampai di bawah, jadi loop-nya mulus tanpa kelopak yang tiba-tiba hilang.
 */
private data class FallingPetal(
    val xFraction: Float, // posisi horizontal dasar, 0..1 dari lebar layar
    val phase: Float,     // 0..1, offset dalam siklus jatuh (supaya tidak serentak)
    val sizeDp: Float,    // 10..18
    val speed: Float,     // pengali kecepatan jatuh, 0.8..1.3
    val driftDp: Float,   // amplitudo goyangan kiri-kanan
    val alpha: Float,     // 0.25..0.4 — pucat, supaya tidak mengganggu teks
    val color: Color,
    val spin: Float       // putaran penuh per satu kali jatuh
)

// 7 kelopak, parameter tetap (deterministik) supaya gerakannya stabil di
// setiap buka layar — bukan acak di tiap recomposition.
private val fallingPetals = listOf(
    FallingPetal(0.06f, 0.00f, 14f, 0.90f, 22f, 0.35f, SakuraLight, 0.8f),
    FallingPetal(0.20f, 0.35f, 11f, 1.20f, 16f, 0.30f, SakuraPink, 1.2f),
    FallingPetal(0.34f, 0.12f, 17f, 0.80f, 26f, 0.28f, SakuraLight, 0.6f),
    FallingPetal(0.48f, 0.55f, 12f, 1.10f, 18f, 0.35f, SakuraPink, 1.0f),
    FallingPetal(0.62f, 0.22f, 15f, 0.95f, 24f, 0.30f, SakuraLight, 0.9f),
    FallingPetal(0.76f, 0.68f, 10f, 1.30f, 14f, 0.38f, SakuraPink, 1.4f),
    FallingPetal(0.90f, 0.45f, 13f, 0.85f, 20f, 0.32f, SakuraLight, 0.7f)
)

@Composable
fun SakuraFallingPetals(modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "sakura-fall")
    val progress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 26000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "sakura-fall-progress"
    )
    Box(modifier = modifier.fillMaxSize()) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            for (petal in fallingPetals) {
                // Siklus jatuh 0..1; tiap kelopak mulai dari fase berbeda.
                val cycle = (progress * petal.speed + petal.phase) % 1f
                val y = cycle * (h + 80f) - 40f
                // Memudar saat muncul (8% awal) dan saat sampai bawah (18% akhir).
                val fade = when {
                    cycle < 0.08f -> cycle / 0.08f
                    cycle > 0.82f -> (1f - cycle) / 0.18f
                    else -> 1f
                }.coerceIn(0f, 1f)
                // Goyang kiri-kanan mengikuti siklus jatuh.
                val sway = sin(cycle * 9.42f + petal.phase * 6.28f) * petal.driftDp.dp.toPx()
                val x = petal.xFraction * w + sway
                val len = petal.sizeDp.dp.toPx()
                val wid = len * 0.62f
                // Satu kelopak (bentuk tetesan), sama seperti di SakuraBlossom.
                val petalPath = Path().apply {
                    moveTo(0f, 0f)
                    cubicTo(wid, -len * 0.4f, wid * 0.85f, -len, 0f, -len)
                    cubicTo(-wid * 0.85f, -len, -wid, -len * 0.4f, 0f, 0f)
                }
                translate(left = x, top = y) {
                    rotate(degrees = cycle * 360f * petal.spin + petal.phase * 360f) {
                        drawPath(petalPath, petal.color.copy(alpha = petal.alpha * fade))
                    }
                }
            }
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
 * Bunganya bergoyang pelan (naik-turun ±3dp + miring ±8°, tiap bunga beda
 * fase jadi goyangannya berjeda, bukan serentak) — hidup, tapi tetap di
 * barisnya sendiri dan tidak menutupi apa pun. Bunga kecil di dalam judul
 * bagian (SakuraSectionTitle) sengaja tetap statis supaya teks tidak ikut
 * bergerak.
 */
@Composable
fun SakuraPetalRow(modifier: Modifier = Modifier) {
    // Satu animasi 0..1 untuk seluruh baris; tiap bunga mengambil fasenya
    // sendiri dari indeksnya.
    val transition = rememberInfiniteTransition(label = "sakura-row")
    val progress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "sakura-row-progress"
    )
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.Center
    ) {
        val colors = listOf(SakuraPink, SakuraLight, SakuraDeep, SakuraLight, SakuraPink)
        for ((i, color) in colors.withIndex()) {
            val bob = sin(progress * 6.28f + i * 1.1f) * 3f
            val tilt = sin(progress * 6.28f + i * 1.3f) * 8f
            SakuraBlossom(
                modifier = Modifier
                    .size(if (i == 2) 22.dp else 16.dp)
                    .padding(2.dp)
                    .alpha(0.9f)
                    .graphicsLayer {
                        translationY = bob
                        rotationZ = tilt
                    },
                petalColor = color
            )
        }
    }
}
