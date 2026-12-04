package com.app.minggu4

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object PenyimpananLaporan {
    private val _daftar = MutableStateFlow(contoh) // tiga laporan dari pertemuan 3
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun tambah(judul: String, lokasi: String) = _daftar.update { lama ->
        lama + Laporan(lama.size + 1, judul, lokasi, null)
    }
    fun ubahStatus(id: Int, statusBaru: StatusLaporan) = _daftar.update { lama ->
        lama.map { if (it.id == id) it.copy(status = statusBaru) else it }
    }
}