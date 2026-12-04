package id.jepang.belajar.ui.theme

import androidx.compose.ui.unit.dp

/**
 * Aturan layout responsif — dipakai di semua layar lewat MainActivity.
 *
 * HP (lebar < 600dp): konten memenuhi lebar layar seperti biasa.
 * Tablet / layar lebar: konten dibatasi lebarnya dan diletakkan di tengah,
 * supaya teks dan kartu tidak melebar penuh dan tetap nyaman dibaca.
 * Grid menu beranda: 2 kolom di HP, 3 kolom kalau lebar >= 700dp.
 */
val MaxContentWidth = 840.dp
val WideScreenBreakpoint = 700.dp
