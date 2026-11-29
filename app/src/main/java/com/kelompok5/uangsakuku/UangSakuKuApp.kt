package com.kelompok5.uangsakuku

import android.app.Application
import com.kelompok5.uangsakuku.data.AppDatabase
import com.kelompok5.uangsakuku.data.BelanjaRepository
import com.kelompok5.uangsakuku.data.PengaturanRepository

/** Menyimpan satu instance database dan repository untuk seluruh aplikasi. */
class UangSakuKuApp : Application() {
    private val database: AppDatabase by lazy { AppDatabase.getInstance(this) }

    val belanjaRepository: BelanjaRepository by lazy {
        BelanjaRepository(database.belanjaDao())
    }

    val pengaturanRepository: PengaturanRepository by lazy {
        PengaturanRepository(this)
    }
}
