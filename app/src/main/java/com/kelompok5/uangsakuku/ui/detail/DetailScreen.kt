// ==== BAGIAN: Alya ====
// File ini masih KERANGKA SEMENTARA supaya proyek bisa dijalankan.
// Ganti SELURUH isinya dengan kode DetailScreen.kt dari paket kode Alya.

package com.kelompok5.uangsakuku.ui.detail

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kelompok5.uangsakuku.ui.AppViewModelProvider
import com.kelompok5.uangsakuku.ui.components.LayarSementara

@Suppress("UNUSED_PARAMETER")
@Composable
fun DetailScreen(
    onKembali: () -> Unit,
    onUbah: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DetailViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    LayarSementara(
        judul = "Layar Detail\n(bagian Alya - belum diisi)",
        tombol = listOf(
            "Ubah (id 1)" to { onUbah(1) },
            "Kembali" to onKembali
        ),
        modifier = modifier
    )
}
