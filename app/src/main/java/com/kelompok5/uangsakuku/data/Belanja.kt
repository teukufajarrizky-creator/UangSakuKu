```kotlin
package com.kelompok5.uangsakuku.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/** Satu catatan belanja: nama barang, harga, catatan, dan waktu pencatatan. */
@Entity(tableName = "belanja")
data class Belanja(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nama: String,
    val harga: Long,
    val catatan: String = "",
    val tanggal: Long = System.currentTimeMillis()
)
