// ==== BAGIAN: Agil ====
// File ini masih KERANGKA SEMENTARA supaya proyek bisa dijalankan.
// Ganti SELURUH isinya dengan kode Belanja.kt dari paket kode Agil.
// Nanti berisi @Entity Room.

package com.kelompok5.uangsakuku.data

data class Belanja(
    val id: Int = 0,
    val nama: String,
    val harga: Long,
    val catatan: String = "",
    val tanggal: Long = System.currentTimeMillis()
)
