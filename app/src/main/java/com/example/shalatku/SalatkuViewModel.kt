package com.example.shalatku

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SalatKuViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(SalatKuUiState())
    val uiState: StateFlow<SalatKuUiState> = _uiState.asStateFlow()

    // Counter panggilan loadData (bukan UI state)
    private var callCount = 0

    // --- HW13: Simulasi Fetch Data ---
    fun loadPrayerTimes() {
        // Jika sedang Loading, jangan lakukan apa-apa
        if (_uiState.value.prayerTimes is PrayerTimesUiState.Loading) return

        viewModelScope.launch {
            _uiState.update { it.copy(prayerTimes = PrayerTimesUiState.Loading) }
            delay(1500) // Simulasi loading network

            callCount++
            if (callCount % 2 == 0) {
                // Panggilan genap: Gagal (Error)
                _uiState.update {
                    it.copy(prayerTimes = PrayerTimesUiState.Error("Gagal memuat jadwal shalat. Periksa koneksi internet."))
                }
            } else {
                // Panggilan ganjil: Berhasil (Success)
                _uiState.update {
                    it.copy(prayerTimes = PrayerTimesUiState.Success(samplePrayers))
                }
            }
        }
    }

    // --- Tracker Actions ---
    fun togglePrayer(name: String) {
        _uiState.update { state ->
            val done = if (name in state.donePrayers) {
                state.donePrayers - name
            } else {
                state.donePrayers + name
            }
            state.copy(donePrayers = done)
        }
    }

    fun clearPrayers() {
        _uiState.update { it.copy(donePrayers = emptyList()) }
    }

    // --- Home Actions ---
    fun selectDay(index: Int) {
        _uiState.update { it.copy(selectedDay = index) }
    }

    // --- Tasbih Actions ---
    fun incrementTasbih() {
        _uiState.update { state ->
            val next = state.tasbihCount + 1
            if (next == state.roundSize) {
                state.copy(tasbihCount = 0, completedRounds = state.completedRounds + 1)
            } else {
                state.copy(tasbihCount = next)
            }
        }
    }

    fun resetTasbih() {
        _uiState.update { it.copy(tasbihCount = 0, completedRounds = 0) }
    }

    fun setRoundSize(size: Int) {
        _uiState.update { it.copy(roundSize = size, tasbihCount = 0) }
    }
}