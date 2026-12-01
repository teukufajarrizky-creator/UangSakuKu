package com.kelompok5.uangsakuku.ui.detail

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kelompok5.uangsakuku.R
import com.kelompok5.uangsakuku.ui.AppViewModelProvider
import com.kelompok5.uangsakuku.ui.components.PesanKeadaan
import com.kelompok5.uangsakuku.util.formatRupiah
import com.kelompok5.uangsakuku.util.formatTanggal

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    onKembali: () -> Unit,
    onUbah: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DetailViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    var tampilkanDialog by rememberSaveable { mutableStateOf(false) }
    val belanja = uiState.belanja

    LaunchedEffect(uiState.dihapus) {
        if (uiState.dihapus) onKembali()
    }

    val teksBagikan = belanja?.let {
        stringResource(R.string.teks_bagikan, it.nama, formatRupiah(it.harga))
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.detail_belanja)) },
                navigationIcon = {
                    IconButton(onClick = onKembali) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.kembali)
                        )
                    }
                },
                actions = {
                    if (teksBagikan != null) {
                        IconButton(onClick = {
                            // Intent implisit: memilih aplikasi lain untuk berbagi teks.
                            val intent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_TEXT, teksBagikan)
                            }
                            context.startActivity(Intent.createChooser(intent, null))
                        }) {
                            Icon(
                                imageVector = Icons.Default.Share,
                                contentDescription = stringResource(R.string.bagikan)
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        when {
            uiState.isLoading || uiState.dihapus -> Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )

            belanja == null -> PesanKeadaan(
                icon = Icons.Default.Warning,
                judul = stringResource(R.string.tidak_ditemukan_judul),
                pesan = stringResource(R.string.tidak_ditemukan_pesan),
                labelTombol = stringResource(R.string.kembali),
                onTombol = onKembali,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )

            else -> Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = belanja.nama,
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Text(
                            text = formatRupiah(belanja.harga),
                            style = MaterialTheme.typography.headlineLarge
                        )
                    }
                }

                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        InfoBaris(
                            label = stringResource(R.string.tanggal),
                            nilai = formatTanggal(belanja.tanggal)
                        )
                        InfoBaris(
                            label = stringResource(R.string.catatan_label),
                            nilai = belanja.catatan.ifBlank { stringResource(R.string.catatan_kosong) }
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = { onUbah(belanja.id) },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            Icons.Default.Edit,
                            contentDescription = null,
                            modifier = Modifier.size(ButtonDefaults.IconSize)
                        )
                        Spacer(Modifier.width(ButtonDefaults.IconSpacing))
                        Text(stringResource(R.string.ubah))
                    }
                    OutlinedButton(
                        onClick = { tampilkanDialog = true },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = MaterialTheme.colorScheme.error
                        )
                    ) {
                        Icon(
                            Icons.Default.Delete,
                            contentDescription = null,
                            modifier = Modifier.size(ButtonDefaults.IconSize)
                        )
                        Spacer(Modifier.width(ButtonDefaults.IconSpacing))
                        Text(stringResource(R.string.hapus))
                    }
                }
            }
        }
    }

    if (tampilkanDialog && belanja != null) {
        AlertDialog(
            onDismissRequest = { tampilkanDialog = false },
            title = { Text(stringResource(R.string.hapus_judul)) },
            text = { Text(stringResource(R.string.hapus_pesan, belanja.nama)) },
            confirmButton = {
                TextButton(onClick = {
                    tampilkanDialog = false
                    viewModel.hapus()
                }) {
                    Text(
                        text = stringResource(R.string.hapus),
                        color = MaterialTheme.colorScheme.error,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { tampilkanDialog = false }) {
                    Text(stringResource(R.string.batal))
                }
            }
        )
    }
}

@Composable
private fun InfoBaris(label: String, nilai: String) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(text = nilai, style = MaterialTheme.typography.bodyLarge)
    }
}
