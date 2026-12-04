package id.jepang.belajar.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Komponen bersama — supaya tombol dan kartu di semua layar tampil
 * konsisten dan tidak polos: sudut membulat, bayangan lembut, teks tebal,
 * dan warna status yang jelas. Bukan komponen bawaan mentah lagi.
 */

/** Tombol utama (aksi primer): biru, sudut 14dp, bayangan, teks tebal. */
@Composable
fun AppButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        shape = RoundedCornerShape(14.dp),
        contentPadding = PaddingValues(vertical = 14.dp, horizontal = 20.dp),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 3.dp,
            pressedElevation = 6.dp
        )
    ) {
        Text(text, fontSize = 16.sp, fontWeight = FontWeight.Bold)
    }
}

/** Tombol sekunder (aksi pendamping): garis tepi, sama rapi dengan AppButton. */
@Composable
fun AppOutlinedButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        shape = RoundedCornerShape(14.dp),
        contentPadding = PaddingValues(vertical = 14.dp, horizontal = 20.dp),
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary)
    ) {
        Text(text, fontSize = 16.sp, fontWeight = FontWeight.Bold)
    }
}

/**
 * Kartu konten: sudut 18dp dan bayangan lembut. Dipakai untuk kartu menu,
 * kartu streak, kartu target, dan kartu info lainnya.
 */
@Composable
fun AppCard(
    modifier: Modifier = Modifier,
    containerColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.primaryContainer,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit
) {
    val shape = RoundedCornerShape(18.dp)
    val elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    if (onClick != null) {
        Card(
            onClick = onClick,
            modifier = modifier,
            shape = shape,
            colors = CardDefaults.cardColors(containerColor = containerColor),
            elevation = elevation
        ) { content() }
    } else {
        Card(
            modifier = modifier,
            shape = shape,
            colors = CardDefaults.cardColors(containerColor = containerColor),
            elevation = elevation
        ) { content() }
    }
}

/**
 * Pilihan jawaban (kuis & ujian): lencana huruf A/B/C/D dalam lingkaran,
 * garis tepi, dan warna status — benar = biru, salah = merah, belum
 * dijawab = netral. Jauh lebih jelas daripada kartu polos berisi teks.
 */
@Composable
fun AppAnswerOption(
    letter: String,
    text: String,
    isCorrect: Boolean,
    isSelected: Boolean,
    revealed: Boolean,
    onClick: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val containerColor = when {
        revealed && isCorrect -> colors.primaryContainer
        revealed && isSelected -> colors.errorContainer
        else -> colors.surface
    }
    val borderColor = when {
        revealed && isCorrect -> colors.primary
        revealed && isSelected -> colors.error
        isSelected -> colors.primary
        else -> colors.outlineVariant
    }
    val badgeBg = when {
        revealed && isCorrect -> colors.primary
        revealed && isSelected -> colors.error
        else -> colors.primaryContainer
    }
    val badgeFg = when {
        revealed && isCorrect -> colors.onPrimary
        revealed && isSelected -> colors.onError
        else -> colors.onPrimaryContainer
    }
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        border = BorderStroke(1.5.dp, borderColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(32.dp).background(badgeBg, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(letter, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = badgeFg)
            }
            Text(
                text,
                fontSize = 16.sp,
                modifier = Modifier.weight(1f).padding(start = 12.dp)
            )
            if (revealed && isCorrect) {
                Text("✓", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = colors.primary)
            } else if (revealed && isSelected) {
                Text("✗", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = colors.error)
            }
        }
    }
}
