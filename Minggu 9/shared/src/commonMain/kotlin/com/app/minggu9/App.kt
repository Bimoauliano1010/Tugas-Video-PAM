package com.app.minggu9

import AsistenGemini
import AsistenLaporan
import AsistenPalsu
import AsistenScreen
import AsistenViewModel
import SaranLaporan
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import buatClientGemini
import com.app.minggu4.Laporan
import com.app.minggu5.LayarDetail
import com.app.minggu5.RuteAsisten
import com.app.minggu5.RuteBeranda
import com.app.minggu5.RuteDetail
import com.app.minggu5.RuteForm
import com.app.minggu5.RuteProfil
import com.app.minggu5.TAB
import com.app.minggu5.pindahTab
import com.app.minggu6.DaftarScreen
import com.app.minggu6.DaftarViewModel
import com.app.minggu6.DetailViewModel
import com.app.minggu6.FormLaporanScreen
import com.app.minggu6.FormLaporanViewModel
import com.app.minggu6.Sumber
import com.app.minggu6.SumberLaporanPalsu

@Composable
fun App(kunci: String = "") = MaterialTheme {
    LaporKampusApp(kunci)
}

@Composable
fun LaporKampusApp(kunci: String) {
    val sumber: Sumber<Laporan> = remember { SumberLaporanPalsu() }
    val nav = rememberNavController()
    var saranDipakai by remember { mutableStateOf<SaranLaporan?>(null) }

    Scaffold(bottomBar = {
        NavigationBar {
            val entry by nav.currentBackStackEntryAsState()
            TAB.forEach { tab ->
                NavigationBarItem(
                    selected = entry?.destination?.hasRoute(tab.rute::class) == true,
                    onClick = { pindahTab(nav, tab.rute) },
                    icon = { Icon(tab.ikon, contentDescription = null) },
                    label = { Text(tab.label) }
                )
            }
        }
    }) { padding ->
        NavHost(nav, startDestination = RuteBeranda, modifier = Modifier.padding(padding)) {
            composable<RuteBeranda> {
                val vm = viewModel { DaftarViewModel(sumber) }
                DaftarScreen(
                    vm,
                    bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                    bukaForm = { nav.navigate(RuteForm) }
                )
            }
            composable<RuteDetail> { entry ->
                val id = entry.toRoute<RuteDetail>().id
                val vm = viewModel { DetailViewModel(id, sumber) }
                val state by vm.uiState.collectAsState()
                LayarDetail(state, kembali = { nav.popBackStack() })
            }
            composable<RuteForm> {
                val vm = viewModel { FormLaporanViewModel(sumber) }
                LaunchedEffect(saranDipakai) {
                    saranDipakai?.let { saran ->
                        vm.ubahLokasi(saran.gedung)
                        saranDipakai = null
                    }
                }
                FormLaporanScreen(selesai = { nav.popBackStack() }, vm = vm)
            }
            composable<RuteAsisten> {
                val asisten: AsistenLaporan = remember { AsistenGemini(buatClientGemini(), kunci) }

                val vm = viewModel { AsistenViewModel(asisten) }
                AsistenScreen(
                    vm = vm,
                    onPakaiSaran = { saran ->
                        saranDipakai = saran
                        nav.navigate(RuteForm)
                    }
                )
            }
            composable<RuteProfil> { Text("Profil") }
        }
    }
}