package com.kelompok5.uangsakuku.ui.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kelompok5.uangsakuku.R
import com.kelompok5.uangsakuku.data.ModeTema
import com.kelompok5.uangsakuku.ui.AppViewModelProvider

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: SettingsViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val modeTema by viewModel.modeTema.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val fokus = LocalFocusManager.current
    var tampilkanDialogHapus by rememberSaveable { mutableStateOf(false) }

    val pesan = viewModel.pesan
    val teksPesan = pesan?.let { stringResource(it) }
    LaunchedEffect(pesan) {
        if (teksPesan != null) {
            snackbarHostState.showSnackbar(teksPesan)
            viewModel.pesanSudahDitampilkan()
        }
    }

    Scaffold(
        modifier = modifier,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.pengaturan)) },
                navigationIcon = {
                    IconButton(onClick = onKembali) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.kembali)
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // --- Uang saku ---
            BagianPengaturan(judul = stringResource(R.string.uang_saku_judul)) {
                Text(
                    text = stringResource(R.string.uang_saku_petunjuk),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                OutlinedTextField(
                    value = viewModel.uangSakuInput,
                    onValueChange = viewModel::onUangSakuChange,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(stringResource(R.string.uang_saku)) },
                    prefix = { Text(stringResource(R.string.rupiah_awalan)) },
                    singleLine = true,
                    isError = viewModel.errorUangSaku != null,
                    supportingText = {
                        viewModel.errorUangSaku?.let { Text(stringResource(it)) }
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number,
                        imeAction = ImeAction.Done
                    ),
                    keyboardActions = KeyboardActions(
                        onDone = {
                            fokus.clearFocus()
                            viewModel.simpanUangSaku()
                        }
                    )
                )
                Button(
                    onClick = {
                        fokus.clearFocus()
                        viewModel.simpanUangSaku()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(stringResource(R.string.simpan))
                }
            }

            // --- Tema ---
            BagianPengaturan(judul = stringResource(R.string.tema_judul)) {
                Column(modifier = Modifier.selectableGroup()) {
                    PilihanTema(
                        label = stringResource(R.string.tema_sistem),
                        dipilih = modeTema == ModeTema.SISTEM,
                        onPilih = { viewModel.pilihTema(ModeTema.SISTEM) }
                    )
                    PilihanTema(
                        label = stringResource(R.string.tema_terang),
                        dipilih = modeTema == ModeTema.TERANG,
                        onPilih = { viewModel.pilihTema(ModeTema.TERANG) }
                    )
                    PilihanTema(
                        label = stringResource(R.string.tema_gelap),
                        dipilih = modeTema == ModeTema.GELAP,
                        onPilih = { viewModel.pilihTema(ModeTema.GELAP) }
                    )
                }
            }

            // --- Data ---
            BagianPengaturan(judul = stringResource(R.string.data_judul)) {
                OutlinedButton(
                    onClick = { tampilkanDialogHapus = true },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text(stringResource(R.string.hapus_semua))
                }
            }

            // --- Tentang ---
            BagianPengaturan(judul = stringResource(R.string.tentang_judul)) {
                Text(
                    text = stringResource(R.string.tentang_isi, versiAplikasi()),
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = stringResource(R.string.tentang_anggota),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }

    if (tampilkanDialogHapus) {
        AlertDialog(
            onDismissRequest = { tampilkanDialogHapus = false },
            title = { Text(stringResource(R.string.hapus_semua_judul)) },
            text = { Text(stringResource(R.string.hapus_semua_pesan)) },
            confirmButton = {
                TextButton(onClick = {
                    tampilkanDialogHapus = false
                    viewModel.hapusSemuaCatatan()
                }) {
                    Text(
                        text = stringResource(R.string.hapus),
                        color = MaterialTheme.colorScheme.error,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { tampilkanDialogHapus = false }) {
                    Text(stringResource(R.string.batal))
                }
            }
        )
    }
}

@Composable
private fun BagianPengaturan(
    judul: String,
    isi: @Composable () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = judul,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            isi()
        }
    }
}

@Composable
private fun PilihanTema(
    label: String,
    dipilih: Boolean,
    onPilih: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .selectable(selected = dipilih, onClick = onPilih, role = Role.RadioButton)
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        RadioButton(selected = dipilih, onClick = null)
        Text(text = label, style = MaterialTheme.typography.bodyLarge)
    }
}

@Suppress("DEPRECATION")
@Composable
private fun versiAplikasi(): String {
    val context = LocalContext.current
    return remember {
        runCatching {
            context.packageManager.getPackageInfo(context.packageName, 0).versionName
        }.getOrNull() ?: "1.0"
    }
}
