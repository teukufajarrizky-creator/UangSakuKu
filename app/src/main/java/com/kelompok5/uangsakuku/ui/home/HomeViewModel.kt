package com.kelompok5.uangsakuku.ui.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.composepackage com.kelompok5.uangsakuku.ui.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kelompok5.uangsakuku.data.Belanja
import com.kelompok5.uangsakuku.data.BelanjaRepository
import com.kelompok5.uangsakuku.data.PengaturanRepository
import com.kelompok5.uangsakuku.util.hitungSisa
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

data class HomeUiState(
    val daftar: List<Belanja> = emptyList(),
    val jumlahSemua: Int = 0,
    val uangSaku: Long = 0L,
    val totalKeluar: Long = 0L,
    val isLoading: Boolean = true,
    val gagal: Boolean = false
) {
    val sisa: Long get() = hitungSisa(uangSaku, totalKeluar)
}

class HomeViewModel(
    belanjaRepository: BelanjaRepository,
    pengaturanRepository: PengaturanRepository
) : ViewModel() {

    /** Kata kunci pencarian; disimpan sebagai state Compose agar pengetikan lancar. */
    var query by mutableStateOf("")
        private set

    private val muatUlang = MutableStateFlow(0)

    @OptIn(ExperimentalCoroutinesApi::class)
    val uiState: StateFlow<HomeUiState> = muatUlang
        .flatMapLatest {
            combine(
                belanjaRepository.semuaBelanja,
                pengaturanRepository.uangSaku,
                snapshotFlow { query }
            ) { daftar, uangSaku, kataKunci ->
                val kata = kataKunci.trim()
                HomeUiState(
                    daftar = if (kata.isEmpty()) daftar
                    else daftar.filter { it.nama.contains(kata, ignoreCase = true) },
                    jumlahSemua = daftar.size,
                    uangSaku = uangSaku,
                    totalKeluar = daftar.sumOf { it.harga },
                    isLoading = false
                )
            }.catch {
                emit(HomeUiState(isLoading = false, gagal = true))
            }
        }
        .stateIn(package com.kelompok5.uangsakuku.ui.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kelompok5.uangsakuku.data.Belanja
import com.kelompok5.uangsakuku.data.BelanjaRepository
import com.kelompok5.uangsakuku.data.PengaturanRepository
import com.kelompok5.uangsakuku.util.hitungSisa
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

data class HomeUiState(
    val daftar: List<Belanja> = emptyList(),
    val jumlahSemua: Int = 0,
    val uangSaku: Long = 0L,
    val totalKeluar: Long = 0L,
    val isLoading: Boolean = true,
    val gagal: Boolean = false
) {
    val sisa: Long get() = hitungSisa(uangSaku, totalKeluar)
}

class HomeViewModel(
    belanjaRepository: BelanjaRepository,
    pengaturanRepository: PengaturanRepository
) : ViewModel() {

    /** Kata kunci pencarian; disimpan sebagai state Compose agar pengetikan lancar. */
    var query by mutableStateOf("")
        private set

    private val muatUlang = MutableStateFlow(0)

    @OptIn(ExperimentalCoroutinesApi::class)
    val uiState: StateFlow<HomeUiState> = muatUlang
        .flatMapLatest {
            combine(
                belanjaRepository.semuaBelanja,
                pengaturanRepository.uangSaku,
                snapshotFlow { query }
            ) { daftar, uangSaku, kataKunci ->
                val kata = kataKunci.trim()
                HomeUiState(
                    daftar = if (kata.isEmpty()) daftar
                    else daftar.filter { it.nama.contains(kata, ignoreCase = true) },
                    jumlahSemua = daftar.size,
                    uangSaku = uangSaku,
                    totalKeluar = daftar.sumOf { it.harga },
                    isLoading = false
                )
            }.catch {
                emit(HomeUiState(isLoading = false, gagal = true))
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = HomeUiState()
        )

    fun onQueryChange(nilai: String) {
        query = nilai.take(50)
    }

    fun cobaLagi() {
        muatUlang.update { it + 1 }
    }
}
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = HomeUiState()
        )

    fun onQueryChange(nilai: String) {
        query = nilai.take(50)
    }

    fun cobaLagi() {
        muatUlang.update { it + 1 }
    }
}.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kelompok5.uangsakuku.data.Belanja
import com.kelompok5.uangsakuku.data.BelanjaRepository
import com.kelompok5.uangsakuku.data.PengaturanRepository
import com.kelompok5.uangsakuku.util.hitungSisa
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

data class HomeUiState(
    val daftar: List<Belanja> = emptyList(),
    val jumlahSemua: Int = 0,
    val uangSaku: Long = 0L,
    val totalKeluar: Long = 0L,
    val isLoading: Boolean = true,
    val gagal: Boolean = false
) {
    val sisa: Long get() = hitungSisa(uangSaku, totalKeluar)
}

class HomeViewModel(
    belanjaRepository: BelanjaRepository,
    pengaturanRepository: PengaturanRepository
) : ViewModel() {

    /** Kata kunci pencarian; disimpan sebagai state Compose agar pengetikan lancar. */
    var query by mutableStateOf("")
        private set

    private val muatUlang = MutableStateFlow(0)

    @OptIn(ExperimentalCoroutinesApi::class)
    val uiState: StateFlow<HomeUiState> = muatUlang
        .flatMapLatest {
            combine(
                belanjaRepository.semuaBelanja,
                pengaturanRepository.uangSaku,
                snapshotFlow { query }
            ) { daftar, uangSaku, kataKunci ->
                val kata = kataKunci.trim()
                HomeUiState(
                    daftar = if (kata.isEmpty()) daftar
                    else daftar.filter { it.nama.contains(kata, ignoreCase = true) },
                    jumlahSemua = daftar.size,
                    uangSaku = uangSaku,
                    totalKeluar = daftar.sumOf { it.harga },
                    isLoading = false
                )
            }.catch {
                emit(HomeUiState(isLoading = false, gagal = true))
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = HomeUiState()
        )

    fun onQueryChange(nilai: String) {
        query = nilai.take(50)
    }

    fun cobaLagi() {
        muatUlang.update { it + 1 }
    }
}
