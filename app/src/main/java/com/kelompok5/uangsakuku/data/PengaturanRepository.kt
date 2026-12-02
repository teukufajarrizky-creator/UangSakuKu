```kotlin
package com.kelompok5.uangsakuku.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import java.io.IOException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "pengaturan")

/** Pilihan tema aplikasi. */
object ModeTema {
    const val SISTEM = 0
    const val TERANG = 1
    const val GELAP = 2
}

/** Menyimpan uang saku dan mode tema memakai Preferences DataStore. */
class PengaturanRepository(context: Context) {

    private val dataStore = context.applicationContext.dataStore

    private val prefs: Flow<Preferences> = dataStore.data.catch { e ->
        if (e is IOException) emit(emptyPreferences()) else throw e
    }

    val uangSaku: Flow<Long> = prefs.map { it[KUNCI_UANG_SAKU] ?: 0L }

    val modeTema: Flow<Int> = prefs.map { it[KUNCI_MODE_TEMA] ?: ModeTema.SISTEM }

    suspend fun simpanUangSaku(jumlah: Long) {
        dataStore.edit { it[KUNCI_UANG_SAKU] = jumlah }
    }

    suspend fun simpanModeTema(mode: Int) {
        dataStore.edit { it[KUNCI_MODE_TEMA] = mode }
    }

    private companion object {
        val KUNCI_UANG_SAKU = longPreferencesKey("uang_saku")
        val KUNCI_MODE_TEMA = intPreferencesKey("mode_tema")
    }
}
