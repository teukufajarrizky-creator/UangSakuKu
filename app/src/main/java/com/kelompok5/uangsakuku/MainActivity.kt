package com.kelompok5.uangsakuku

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.kelompok5.uangsakuku.data.ModeTema
import com.kelompok5.uangsakuku.ui.navigation.AppNavigation
import com.kelompok5.uangsakuku.ui.theme.UangSakuKuTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val app = application as UangSakuKuApp

        setContent {
            val mode by app.pengaturanRepository.modeTema
                .collectAsStateWithLifecycle(initialValue = ModeTema.SISTEM)
            val gelap = when (mode) {
                ModeTema.TERANG -> false
                ModeTema.GELAP -> true
                else -> isSystemInDarkTheme()
            }

            // Warna ikon status bar dan navigation bar mengikuti tema aplikasi.
            DisposableEffect(gelap) {
                enableEdgeToEdge(
                    statusBarStyle = SystemBarStyle.auto(
                        Color.TRANSPARENT, Color.TRANSPARENT
                    ) { gelap },
                    navigationBarStyle = SystemBarStyle.auto(
                        Color.argb(0xe6, 0xFF, 0xFF, 0xFF),
                        Color.argb(0x80, 0x1b, 0x1b, 0x1b)
                    ) { gelap }
                )
                onDispose { }
            }

            UangSakuKuTheme(darkTheme = gelap) {
                AppNavigation()
            }
        }
    }
}
