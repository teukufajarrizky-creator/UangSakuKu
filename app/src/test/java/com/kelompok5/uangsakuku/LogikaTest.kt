package com.kelompok5.uangsakuku

import com.kelompok5.uangsakuku.util.formatRupiah
import com.kelompok5.uangsakuku.util.hitungFraksiTerpakai
import com.kelompok5.uangsakuku.util.hitungSisa
import com.kelompok5.uangsakuku.util.validasiBelanja
import com.kelompok5.uangsakuku.util.validasiUangSaku
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class LogikaTest {

    @Test
    fun hitungSisa_uangSakuDikurangiTotalKeluar() {
        assertEquals(35_000L, hitungSisa(100_000L, 65_000L))
    }

    @Test
    fun hitungSisa_negatifBilaMelebihiUangSaku() {
        assertEquals(-5_000L, hitungSisa(50_000L, 55_000L))
    }

    @Test
    fun hitungFraksiTerpakai_setengah() {
        assertEquals(0.5f, hitungFraksiTerpakai(100_000L, 50_000L), 0.001f)
    }

    @Test
    fun hitungFraksiTerpakai_dibatasiSatu() {
        assertEquals(1f, hitungFraksiTerpakai(10_000L, 20_000L), 0.001f)
    }

    @Test
    fun hitungFraksiTerpakai_nolBilaUangSakuBelumDiatur() {
        assertEquals(0f, hitungFraksiTerpakai(0L, 20_000L), 0.001f)
    }

    @Test
    fun validasiBelanja_namaKosongDitolak() {
        val hasil = validasiBelanja("   ", "5000")
        assertEquals(R.string.error_nama_kosong, hasil.namaError)
        assertFalse(hasil.valid)
    }

    @Test
    fun validasiBelanja_hargaKosongDitolak() {
        val hasil = validasiBelanja("Nasi goreng", "")
        assertEquals(R.string.error_harga_kosong, hasil.hargaError)
        assertFalse(hasil.valid)
    }

    @Test
    fun validasiBelanja_hargaNolDitolak() {
        val hasil = validasiBelanja("Nasi goreng", "0")
        assertEquals(R.string.error_harga_tidak_valid, hasil.hargaError)
    }

    @Test
    fun validasiBelanja_dataBenarDiterima() {
        assertTrue(validasiBelanja("Nasi goreng", "15000").valid)
    }

    @Test
    fun validasiUangSaku_nolDitolakDanPositifDiterima() {
        assertEquals(R.string.error_uang_saku, validasiUangSaku("0"))
        assertEquals(R.string.error_uang_saku, validasiUangSaku(""))
        assertNull(validasiUangSaku("500000"))
    }

    @Test
    fun formatRupiah_memuatPemisahRibuan() {
        assertTrue(formatRupiah(15_000L).contains("15.000"))
    }
}
