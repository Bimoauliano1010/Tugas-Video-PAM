fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Baru -> "Baru"
    is StatusLaporan.Diproses -> "Diproses ($petugas)"
    is StatusLaporan.Selesai -> "Selesai: $catatan"
}

fun Laporan.ringkas(): String =
    "#$id $judul — $lokasi [${status.label()}]"