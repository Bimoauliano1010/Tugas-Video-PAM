package com.app.minggu6

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.minggu4.Laporan
import com.app.minggu5.DetailUiState
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class DetailViewModel(id: Int, sumber: Sumber<Laporan>) : ViewModel() {
    val uiState: StateFlow<DetailUiState> = sumber.pantau(id)
        .map<Laporan, DetailUiState> { DetailUiState.Ada(it) }
        .catch { emit(DetailUiState.TidakDitemukan) }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            DetailUiState.Memuat
        )
}