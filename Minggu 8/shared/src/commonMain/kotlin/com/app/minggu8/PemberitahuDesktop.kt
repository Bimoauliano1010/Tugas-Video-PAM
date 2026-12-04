package com.app.minggu8

class PemberitahuDesktop : Pemberitahu {
    override fun tampilkan(judul: String, isi: String) =
        println("[Notifikasi] $judul: $isi")
}