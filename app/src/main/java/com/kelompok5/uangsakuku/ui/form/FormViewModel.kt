package com.kelompok5.uangsakuku.ui.form

import androidx.annotation.StringRes
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kelompok5.uangsakuku.data.Belanja
import com.kelompok5.uangsakuku.data.BelanjaRepository
import com.kelompok5.uangsakuku.ui.navigation.Routes
import com.kelompok5.uangsakuku.util.validasiBelanja
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

data class FormUiState(
    val nama: String = "",
    val harga: String = "",
    val catatan: String = "",
    @StringRes val namaError: Int? = null,
    @StringRes val hargaError: Int? = null,
    val isEdit: Boolean = false,
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val tersimpan: Boolean = false
)

class FormViewModel(
    savedStateHandle: SavedStateHandle,
    private val repository: BelanjaRepository
) : ViewModel() {

    /** -1 berarti tambah baru; selain itu id catatan yang diubah. */
    private val id: Int = savedStateHandle.get<Int>(Routes.ARG_ID) ?: -1

    var uiState by mutableStateOf(FormUiState(isEdit = id != -1, isLoading = id != -1))
        private set

    private var tanggalAsli: Long? = null

    init {
        if (id != -1) {
            viewModelScope.launch {
                val belanja = repository.getBelanja(id).firstOrNull()
                uiState = if (belanja != null) {
                    tanggalAsli = belanja.tanggal
                    uiState.copy(
                        nama = belanja.nama,
                        harga = belanja.harga.toString(),
                        catatan = belanja.catatan,
                        isLoading = false
                    )
                } else {
                    uiState.copy(isLoading = false)
                }
            }
        }
    }

    fun onNamaChange(nilai: String) {
        uiState = uiState.copy(nama = nilai.take(50), namaError = null)
    }

    fun onHargaChange(nilai: String) {
        uiState = uiState.copy(
            harga = nilai.filter(Char::isDigit).take(12),
            hargaError = null
        )
    }

    fun onCatatanChange(nilai: String) {
        uiState = uiState.copy(catatan = nilai.take(120))
    }

    fun simpan() {
        val saat = uiState
        if (saat.isSaving) return

        val hasil = validasiBelanja(saat.nama, saat.harga)
        if (!hasil.valid) {
            uiState = saat.copy(namaError = hasil.namaError, hargaError = hasil.hargaError)
            return
        }

        uiState = saat.copy(isSaving = true)
        viewModelScope.launch {
            val harga = saat.harga.toLong()
            if (id == -1) {
                repository.tambah(
                    Belanja(nama = saat.nama.trim(), harga = harga, catatan = saat.catatan.trim())
                )
            } else {
                repository.ubah(
                    Belanja(
                        id = id,
                        nama = saat.nama.trim(),
                        harga = harga,
                        catatan = saat.catatan.trim(),
                        tanggal = tanggalAsli ?: System.currentTimeMillis()
                    )
                )
            }
            uiState = uiState.copy(isSaving = false, tersimpan = true)
        }
    }
}
