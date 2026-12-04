import kotlinx.coroutines.flow.flowOf

class SumberKelompokUji : Sumber<KelompokBelajar> {
    val terkirim = mutableListOf<KelompokBelajar>()
    var gagal = false

    override suspend fun semua() = terkirim.toList()
    override suspend fun ambil(id: Int) = terkirim.first { it.id == id }
    override fun pantau(id: Int) = flowOf(terkirim.first { it.id == id })
    override suspend fun kirim(baru: KelompokBelajar): KelompokBelajar {
        if (gagal) error("koneksi gagal")
        val hasil = baru.copy(id = terkirim.size + 1)
        terkirim += hasil
        return hasil
    }
}