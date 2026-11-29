package com.kelompok5.uangsakuku.ui

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.kelompok5.uangsakuku.UangSakuKuApp
import com.kelompok5.uangsakuku.ui.detail.DetailViewModel
import com.kelompok5.uangsakuku.ui.form.FormViewModel
import com.kelompok5.uangsakuku.ui.home.HomeViewModel
import com.kelompok5.uangsakuku.ui.settings.SettingsViewModel

/**
 * Pola pabrik ViewModel mengikuti codelab resmi "Android Basics with Compose"
 * (Inventory app) tanpa library injeksi dependensi.
 */
object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            HomeViewModel(
                belanjaRepository = uangSakuKuApp().belanjaRepository,
                pengaturanRepository = uangSakuKuApp().pengaturanRepository
            )
        }
        initializer {
            DetailViewModel(
                savedStateHandle = this.createSavedStateHandle(),
                repository = uangSakuKuApp().belanjaRepository
            )
        }
        initializer {
            FormViewModel(
                savedStateHandle = this.createSavedStateHandle(),
                repository = uangSakuKuApp().belanjaRepository
            )
        }
        initializer {
            SettingsViewModel(
                pengaturan = uangSakuKuApp().pengaturanRepository,
                belanja = uangSakuKuApp().belanjaRepository
            )
        }
    }
}

fun CreationExtras.uangSakuKuApp(): UangSakuKuApp =
    this[AndroidViewModelFactory.APPLICATION_KEY] as UangSakuKuApp
