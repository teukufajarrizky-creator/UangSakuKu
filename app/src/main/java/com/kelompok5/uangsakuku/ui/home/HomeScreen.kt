// ==== BAGIAN: Tara ====
// File ini masih KERANGKA SEMENTARA supaya proyek bisa dijalankan.
// Ganti SELURUH isinya dengan kode HomeScreen.kt dari paket kode Tara.

package com.kelompok5.uangsakuku.ui.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kelompok5.uangsakuku.ui.AppViewModelProvider
import com.kelompok5.uangsakuku.ui.components.LayarSementara

@Suppress("UNUSED_PARAMETER")
@Composable
fun HomeScreen(
    onTambah: () -> Unit,
    onDetail: (Int) -> Unit,
    onPengaturan: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    LayarSementara(
        judul = "Layar Beranda\n(bagian Tara - belum diisi)",
        tombol = listOf(
            "Ke layar Tambah" to onTambah,
            "Ke layar Detail (id 1)" to { onDetail(1) },
            "Ke Pengaturan" to onPengaturan
        ),
        modifier = modifier
    )
}
