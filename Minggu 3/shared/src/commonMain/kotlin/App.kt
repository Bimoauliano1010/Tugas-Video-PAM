import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

val banyak = List(200) { i ->
    Laporan(i, "Laporan ke-$i", "GKU ${i % 3 + 1}", null)
}

@Composable
fun App() = MaterialTheme {
    DaftarLaporan(banyak, onPilih = { println("Dipilih #${it.id}") })
}