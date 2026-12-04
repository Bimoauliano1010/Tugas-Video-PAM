import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

fun bukaDetail(id: Int) {
    println("Membuka detail laporan #$id")
}

@Composable
fun UjiTigaCaraKartu(laporan: Laporan) {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        KartuLaporan(laporan)

        KartuLaporan(laporan, ringkas = true)

        KartuLaporan(laporan, onKlik = { bukaDetail(laporan.id) })
    }
}