// ==== BAGIAN: Tara ====
// File ini masih KERANGKA SEMENTARA supaya proyek bisa dijalankan.
// Ganti SELURUH isinya dengan kode HomeViewModel.kt dari paket kode Tara.

package com.kelompok5.uangsakuku.ui.home

import androidx.lifecycle.ViewModel
import com.kelompok5.uangsakuku.data.BelanjaRepository
import com.kelompok5.uangsakuku.data.PengaturanRepository

@Suppress("UNUSED_PARAMETER")
class HomeViewModel(
    belanjaRepository: BelanjaRepository,
    pengaturanRepository: PengaturanRepository
) : ViewModel()
