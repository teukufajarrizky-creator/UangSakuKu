// ==== BAGIAN: Rani ====
// File ini masih KERANGKA SEMENTARA supaya proyek bisa dijalankan.
// Ganti SELURUH isinya dengan kode Theme.kt dari paket kode Rani.
// Nanti berisi palet warna terang & gelap sendiri (Color.kt, Type.kt).

package com.kelompok5.uangsakuku.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

@Suppress("UNUSED_PARAMETER")
@Composable
fun UangSakuKuTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(content = content)
}
