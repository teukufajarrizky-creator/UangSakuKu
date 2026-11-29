// ==== BAGIAN: Agil ====
// File ini masih KERANGKA SEMENTARA supaya proyek bisa dijalankan.
// Ganti SELURUH isinya dengan kode PengaturanRepository.kt dari paket kode Agil.
// Nanti memakai Preferences DataStore.

package com.kelompok5.uangsakuku.data

import android.content.Context
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

object ModeTema {
    const val SISTEM = 0
    const val TERANG = 1
    const val GELAP = 2
}

@Suppress("UNUSED_PARAMETER")
class PengaturanRepository(context: Context) {

    val uangSaku: Flow<Long> = flowOf(0L)

    val modeTema: Flow<Int> = flowOf(ModeTema.SISTEM)

    suspend fun simpanUangSaku(jumlah: Long) {}

    suspend fun simpanModeTema(mode: Int) {}
}
