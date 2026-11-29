// ==== BAGIAN: Agil ====
// File ini masih KERANGKA SEMENTARA supaya proyek bisa dijalankan.
// Ganti SELURUH isinya dengan kode BelanjaRepository.kt dari paket kode Agil.

package com.kelompok5.uangsakuku.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

@Suppress("UNUSED_PARAMETER")
class BelanjaRepository(dao: BelanjaDao) {

    val semuaBelanja: Flow<List<Belanja>> = flowOf(emptyList())

    fun getBelanja(id: Int): Flow<Belanja?> = flowOf(null)

    suspend fun tambah(belanja: Belanja) {}

    suspend fun ubah(belanja: Belanja) {}

    suspend fun hapus(id: Int) {}

    suspend fun hapusSemua() {}
}
