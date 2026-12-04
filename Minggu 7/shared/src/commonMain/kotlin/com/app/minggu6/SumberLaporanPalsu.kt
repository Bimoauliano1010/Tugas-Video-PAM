package com.app.minggu6

import com.app.minggu4.Laporan
import com.app.minggu4.contoh
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

class SumberLaporanPalsu : Sumber<Laporan> {
    private val daftar = MutableStateFlow(contoh)

    override suspend fun semua(): List<Laporan> {
        delay(500)
        return daftar.value
    }
    override suspend fun ambil(id: Int) = daftar.value.first { it.id == id }
    override fun pantau(id: Int) = daftar.map { semua -> semua.first { it.id == id } }
    override suspend fun kirim(baru: Laporan): Laporan {
        val tersimpan = baru.copy(id = daftar.value.size + 1)
        daftar.update { it + tersimpan }
        return tersimpan
    }
}