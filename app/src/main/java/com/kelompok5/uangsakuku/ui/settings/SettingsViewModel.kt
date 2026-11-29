// ==== BAGIAN: Rani ====
// File ini masih KERANGKA SEMENTARA supaya proyek bisa dijalankan.
// Ganti SELURUH isinya dengan kode SettingsViewModel.kt dari paket kode Rani.

package com.kelompok5.uangsakuku.ui.settings

import androidx.lifecycle.ViewModel
import com.kelompok5.uangsakuku.data.BelanjaRepository
import com.kelompok5.uangsakuku.data.PengaturanRepository

@Suppress("UNUSED_PARAMETER")
class SettingsViewModel(
    pengaturan: PengaturanRepository,
    belanja: BelanjaRepository
) : ViewModel()
