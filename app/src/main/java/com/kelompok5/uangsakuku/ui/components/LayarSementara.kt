package com.kelompok5.uangsakuku.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

/**
 * Layar penampung sementara untuk bagian yang belum diisi anggota.
 * Boleh dihapus setelah semua layar asli terpasang.
 */
@Composable
fun LayarSementara(
    judul: String,
    tombol: List<Pair<String, () -> Unit>>,
    modifier: Modifier = Modifier
) {
    Surface(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically)
        ) {
            Text(
                text = judul,
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center
            )
            tombol.forEach { (label, aksi) ->
                Button(onClick = aksi) { Text(label) }
            }
        }
    }
}
