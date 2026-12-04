fun ulangi(jumlah: Int, mulaiDari: Int = 1, aksi: (Int) -> Unit) {
    for (nomor in mulaiDari until (mulaiDari + jumlah)) {
        aksi(nomor)
    }
}

fun main() {
    ulangi(4) { indeks ->
        println("Mengecek status laporan fasilitas kampus #$indeks")
    }

    ulangi(jumlah = 3, mulaiDari = 10) { indeks ->
        println("Mengirim pengingat untuk laporan ID-$indeks")
    }
}