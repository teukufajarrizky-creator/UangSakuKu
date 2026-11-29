// ==== BAGIAN: Rani ====
// File ini masih KERANGKA SEMENTARA supaya proyek bisa dijalankan.
// Ganti SELURUH isinya dengan kode SettingsScreen.kt dari paket kode Rani.

package com.kelompok5.uangsakuku.ui.settings

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kelompok5.uangsakuku.ui.AppViewModelProvider
import com.kelompok5.uangsakuku.ui.components.LayarSementara

@Suppress("UNUSED_PARAMETER")
@Composable
fun SettingsScreen(
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: SettingsViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    LayarSementara(
        judul = "Layar Pengaturan\n(bagian Rani - belum diisi)",
        tombol = listOf("Kembali" to onKembali),
        modifier = modifier
    )
}
