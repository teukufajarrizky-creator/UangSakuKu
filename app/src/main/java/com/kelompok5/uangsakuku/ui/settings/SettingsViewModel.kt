package com.kelompok5.uangsakuku.ui.settings

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kelompok5.uangsakuku.R
import com.kelompok5.uangsakuku.data.BelanjaRepository
import com.kelompok5.uangsakuku.data.ModeTema
import com.kelompok5.uangsakuku.data.PengaturanRepository
import com.kelompok5.uangsakuku.util.validasiUangSaku
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val pengaturan: PengaturanRepository,
    private val belanja: BelanjaRepository
) : ViewModel() {

    var uangSakuInput by mutableStateOf("")
        private set

    var errorUangSaku by mutableStateOf<Int?>(null)
        private set

    /** Id string pesan singkat (Snackbar); null bila tidak ada. */
    var pesan by mutableStateOf<Int?>(null)
        private set

    val modeTema: StateFlow<Int> = pengaturan.modeTema.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = ModeTema.SISTEM
    )

    init {
        viewModelScope.launch {
            val saku = pengaturan.uangSaku.first()
            uangSakuInput = if (saku > 0L) saku.toString() else ""
        }
    }

    fun onUangSakuChange(nilai: String) {
        uangSakuInput = nilai.filter(Char::isDigit).take(12)
        errorUangSaku = null
    }

    fun simpanUangSaku() {
        val error = validasiUangSaku(uangSakuInput)
        if (error != null) {
            errorUangSaku = error
            return
        }
        viewModelScope.launch {
            pengaturan.simpanUangSaku(uangSakuInput.toLong())
            pesan = R.string.uang_saku_tersimpan
        }
    }

    fun pilihTema(mode: Int) {
        viewModelScope.launch { pengaturan.simpanModeTema(mode) }
    }

    fun hapusSemuaCatatan() {
        viewModelScope.launch {
            belanja.hapusSemua()
            pesan = R.string.semua_dihapus
        }
    }

    fun pesanSudahDitampilkan() {
        pesan = null
    }
}
