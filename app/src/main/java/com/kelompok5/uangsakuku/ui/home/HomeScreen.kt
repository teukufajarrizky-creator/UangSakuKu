import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kelompok5.uangsakuku.R
import com.kelompok5.uangsakuku.ui.AppViewModelProvider
import com.kelompok5.uangsakuku.ui.components.BelanjaItem
import com.kelompok5.uangsakuku.ui.components.PesanKeadaan
import com.kelompok5.uangsakuku.ui.components.RingkasanCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onTambah: () -> Unit,
    onDetail: (Int) -> Unit,
    onPengaturan: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.app_name),
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                    actionIconContentColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                actions = {
                    IconButton(onClick = onPengaturan) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = stringResource(R.string.pengaturan)
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onTambah) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = stringResource(R.string.tambah_belanja)
                )
            }
        }
    ) { innerPadding ->
        when {
            uiState.isLoading -> Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }

            uiState.gagal -> PesanKeadaan(
                icon = Icons.Default.Warning,
                judul = stringResource(R.string.gagal_judul),
                pesan = stringResource(R.string.gagal_pesan),
                labelTombol = stringResource(R.string.coba_lagi),
                onTombol = viewModel::cobaLagi,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )

            else -> DaftarBelanja(
                uiState = uiState,
                query = viewModel.query,
                onQueryChange = viewModel::onQueryChange,
                onDetail = onDetail,
                onPengaturan = onPengaturan,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
        }
    }
}

@Composable
private fun DaftarBelanja(
    uiState: HomeUiState,
    query: String,
    onQueryChange: (String) -> Unit,
    onDetail: (Int) -> Unit,
    onPengaturan: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(key = "ringkasan") {
            RingkasanCard(
                uangSaku = uiState.uangSaku,
                totalKeluar = uiState.totalKeluar,
                onAturUangSaku = onPengaturan
            )
        }

        if (uiState.jumlahSemua > 0) {
            item(key = "cari") {
                OutlinedTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    placeholder = { Text(stringResource(R.string.cari_barang)) },
                    leadingIcon = {
                        Icon(Icons.Default.Search, contentDescription = null)
                    },
                    trailingIcon = {
                        if (query.isNotEmpty()) {
                            IconButton(onClick = { onQueryChange("") }) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = stringResource(R.string.hapus_pencarian)
                                )
                            }
                        }
                    },
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search)
                )
            }
        }

        if (uiState.daftar.isEmpty()) {
            item(key = "kosong") {
                val tanpaData = uiState.jumlahSemua == 0
                PesanKeadaan(
                    icon = if (tanpaData) Icons.Default.ShoppingCart else Icons.Default.Search,
                    judul = stringResource(
                        if (tanpaData) R.string.kosong_judul else R.string.cari_kosong_judul
                    ),
                    pesan = stringResource(
                        if (tanpaData) R.string.kosong_pesan else R.string.cari_kosong_pesan
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        } else {
            items(items = uiState.daftar, key = { it.id }) { belanja ->
                BelanjaItem(
                    belanja = belanja,
                    onClick = { onDetail(belanja.id) }
                )
            }
        }
    }
}
