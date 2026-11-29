package com.kelompok5.uangsakuku.util

import androidx.annotation.StringRes
import com.kelompok5.uangsakuku.R

/** Hasil validasi formulir; nilai null berarti kolom tersebut valid. */
data class HasilValidasi(
    @StringRes val namaError: Int?,
    @StringRes val hargaError: Int?
) {
    val valid: Boolean get() = namaError == null && hargaError == null
}

/** Sisa uang saku = uang saku - total pengeluaran (boleh negatif). */
fun hitungSisa(uangSaku: Long, totalKeluar: Long): Long = uangSaku - totalKeluar

/** Bagian uang saku yang sudah terpakai, dibatasi 0.0 sampai 1.0. */
fun hitungFraksiTerpakai(uangSaku: Long, totalKeluar: Long): Float =
    if (uangSaku <= 0L) 0f
    else (totalKeluar.toFloat() / uangSaku.toFloat()).coerceIn(0f, 1f)

fun validasiBelanja(nama: String, harga: String): HasilValidasi {
    val namaError = if (nama.isBlank()) R.string.error_nama_kosong else null
    val hargaError = when {
        harga.isBlank() -> R.string.error_harga_kosong
        (harga.toLongOrNull() ?: 0L) <= 0L -> R.string.error_harga_tidak_valid
        else -> null
    }
    return HasilValidasi(namaError, hargaError)
}

/** Mengembalikan id string pesan galat, atau null bila input uang saku valid. */
@StringRes
fun validasiUangSaku(input: String): Int? {
    val nilai = input.toLongOrNull()
    return if (nilai == null || nilai <= 0L) R.string.error_uang_saku else null
}
