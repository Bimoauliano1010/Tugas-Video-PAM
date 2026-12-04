package com.app.minggu8

interface PengingatBelajar {
    fun jadwalkan(namaKelompok: String, waktu: String)
}

class PengingatBelajarPalsu : PengingatBelajar {
    val daftarPengingat = mutableListOf<String>()

    override fun jadwalkan(namaKelompok: String, waktu: String) {
        daftarPengingat.add("[$waktu] Sesi $namaKelompok")
    }
}