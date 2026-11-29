// ==== BAGIAN: Alya ====
// File ini masih KERANGKA SEMENTARA supaya proyek bisa dijalankan.
// Ganti SELURUH isinya dengan kode FormScreen.kt dari paket kode Alya.

package com.kelompok5.uangsakuku.ui.form

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kelompok5.uangsakuku.ui.AppViewModelProvider
import com.kelompok5.uangsakuku.ui.components.LayarSementara

@Suppress("UNUSED_PARAMETER")
@Composable
fun FormScreen(
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: FormViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    LayarSementara(
        judul = "Layar Form Tambah/Ubah\n(bagian Alya - belum diisi)",
        tombol = listOf("Kembali" to onKembali),
        modifier = modifier
    )
}
