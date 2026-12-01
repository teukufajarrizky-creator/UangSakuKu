package com.kelompok5.uangsakuku.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kelompok5.uangsakuku.data.Belanja
import com.kelompok5.uangsakuku.data.BelanjaRepository
import com.kelompok5.uangsakuku.ui.navigation.Routes
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class DetailUiState(
    val belanja: Belanja? = null,
    val isLoading: Boolean = true,
    val dihapus: Boolean = false
)

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repository: BelanjaRepository
) : ViewModel() {

    private val id: Int = checkNotNull(savedStateHandle.get<Int>(Routes.ARG_ID))

    private val dihapus = MutableStateFlow(false)

    val uiState: StateFlow<DetailUiState> = combine(
        repository.getBelanja(id),
        dihapus
    ) { belanja, sudahDihapus ->
        DetailUiState(belanja = belanja, isLoading = false, dihapus = sudahDihapus)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = DetailUiState()
    )

    fun hapus() {
        viewModelScope.launch {
            dihapus.value = true
            repository.hapus(id)
        }
    }
}
