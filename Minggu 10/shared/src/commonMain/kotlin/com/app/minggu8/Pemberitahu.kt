package com.app.minggu8

interface Pemberitahu {
    fun tampilkan(judul: String, isi: String)
}

class PemberitahuPalsu : Pemberitahu {
    val pesanTerkirim = mutableListOf<String>()

    override fun tampilkan(judul: String, isi: String) {
        pesanTerkirim.add("$judul: $isi")
    }
}