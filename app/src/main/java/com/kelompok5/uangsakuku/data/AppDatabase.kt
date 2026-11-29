// ==== BAGIAN: Agil ====
// File ini masih KERANGKA SEMENTARA supaya proyek bisa dijalankan.
// Ganti SELURUH isinya dengan kode AppDatabase.kt dari paket kode Agil.
// Nanti berisi RoomDatabase.

package com.kelompok5.uangsakuku.data

import android.content.Context

class AppDatabase private constructor() {

    fun belanjaDao(): BelanjaDao = BelanjaDao()

    companion object {
        fun getInstance(@Suppress("UNUSED_PARAMETER") context: Context): AppDatabase = AppDatabase()
    }
}
