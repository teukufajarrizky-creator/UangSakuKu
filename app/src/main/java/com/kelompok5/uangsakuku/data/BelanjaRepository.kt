```kotlin
package com.kelompok5.uangsakuku.data

import kotlinx.coroutines.flow.Flow

class BelanjaRepository(private val dao: BelanjaDao) {

    val semuaBelanja: Flow<List<Belanja>> = dao.getSemua()

    fun getBelanja(id: Int): Flow<Belanja?> = dao.getById(id)

    suspend fun tambah(belanja: Belanja) = dao.tambah(belanja)

    suspend fun ubah(belanja: Belanja) = dao.ubah(belanja)

    suspend fun hapus(id: Int) = dao.hapusById(id)

    suspend fun hapusSemua() = dao.hapusSemua()
}
