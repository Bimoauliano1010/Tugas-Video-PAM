package com.app.minggu7

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.app.minggu4.Laporan
import com.app.minggu5.LayarDetail
import com.app.minggu5.RuteAsisten
import com.app.minggu5.RuteBeranda
import com.app.minggu5.RuteDetail
import com.app.minggu5.RuteForm
import com.app.minggu5.RuteProfil
import com.app.minggu5.TAB
import com.app.minggu5.pindahTab
import com.app.minggu6.DetailViewModel
import com.app.minggu6.LaporanApi
import com.app.minggu6.Sumber
import com.app.minggu6.SumberLaporanJaringan
import com.app.minggu6.buatClient
import id.ac.itera.laporkampus.db.LaporKampusDb

@Composable
fun App(driverFactory: DriverFactory) = MaterialTheme {
    LaporKampusApp(driverFactory)
}

@Composable
fun LaporKampusApp(driverFactory: DriverFactory) {
    val db = remember { LaporKampusDb(driverFactory.createDriver()) }
    val api = remember { LaporanApi(buatClient()) }
    val sumberOffline = remember { SumberLaporanOffline(db, api) }
    val sumberJaringan: Sumber<Laporan> = remember { SumberLaporanJaringan(api) }
    val nav = rememberNavController()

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
                val vm = viewModel { DaftarViewModel(sumberOffline) }
                DaftarScreen(
                    vm,
                    bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                    bukaForm = { nav.navigate(RuteForm) }
                )
            }
            composable<RuteDetail> { entry ->
                val id = entry.toRoute<RuteDetail>().id
                val vm = viewModel { DetailViewModel(id, sumberJaringan) }
                val state by vm.uiState.collectAsState()
                LayarDetail(state, kembali = { nav.popBackStack() })
            }
            composable<RuteForm> {
                val vm = viewModel { FormLaporanViewModel(sumberJaringan, db.drafQueries) }
                FormLaporanScreen(selesai = { nav.popBackStack() }, vm = vm)
            }
            composable<RuteAsisten> { Text("Asisten AI, diisi di Modul 9") }
            composable<RuteProfil> { Text("Profil") }
        }
    }
}