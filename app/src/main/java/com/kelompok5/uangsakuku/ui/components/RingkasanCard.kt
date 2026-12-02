
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.kelompok5.uangsakuku.R
import com.kelompok5.uangsakuku.util.formatRupiah
import com.kelompok5.uangsakuku.util.hitungFraksiTerpakai
import com.kelompok5.uangsakuku.util.hitungSisa

/** Kartu ringkasan: sisa uang saku, uang saku, dan total uang keluar. */
@Composable
fun RingkasanCard(
    uangSaku: Long,
    totalKeluar: Long,
    onAturUangSaku: () -> Unit,
    modifier: Modifier = Modifier
) {
    val sisa = hitungSisa(uangSaku, totalKeluar)
    val fraksi = hitungFraksiTerpakai(uangSaku, totalKeluar)
    val melebihi = sisa < 0L

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = stringResource(R.string.sisa_uang_saku),
                style = MaterialTheme.typography.labelLarge
            )
            Text(
                text = formatRupiah(sisa),
                style = MaterialTheme.typography.headlineLarge,
                color = if (melebihi) MaterialTheme.colorScheme.error else Color.Unspecified
            )

            if (uangSaku > 0L) {
                LinearProgressIndicator(
                    progress = { fraksi },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = if (melebihi) MaterialTheme.colorScheme.error
                    else MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surface
                )
                Text(
                    text = if (melebihi) stringResource(R.string.melebihi_uang_saku)
                    else stringResource(R.string.persen_terpakai, (fraksi * 100).toInt()),
                    style = MaterialTheme.typography.bodySmall,
                    color = if (melebihi) MaterialTheme.colorScheme.error else Color.Unspecified
                )
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = stringResource(R.string.uang_saku_belum_diatur),
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.weight(1f)
                    )
                    TextButton(onClick = onAturUangSaku) {
                        Text(stringResource(R.string.atur_sekarang))
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                InfoAngka(
                    label = stringResource(R.string.uang_saku),
                    nilai = formatRupiah(uangSaku)
                )
                InfoAngka(
                    label = stringResource(R.string.total_keluar),
                    nilai = formatRupiah(totalKeluar),
                    horizontalAlignment = Alignment.End
                )
            }
        }
    }
}

@Composable
private fun InfoAngka(
    label: String,
    nilai: String,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start
) {
    Column(horizontalAlignment = horizontalAlignment) {
        Text(text = label, style = MaterialTheme.typography.labelMedium)
        Text(text = nilai, style = MaterialTheme.typography.titleMedium)
    }
}
