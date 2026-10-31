package com.example.shalatku

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class SalatKuViewModel : ViewModel() {

    // --- State Tasbih ---
    var tasbihCount by mutableIntStateOf(0)
        private set

    var completedRounds by mutableIntStateOf(0)
        private set

    // Bagian B: Target roundSize menggunakan backing property agar tidak clash dengan setRoundSize()
    private var _roundSize by mutableIntStateOf(33)
    val roundSize: Int get() = _roundSize

    // --- State Tracker ---
    private val _donePrayers = mutableStateListOf<String>()
    val donePrayers: List<String> get() = _donePrayers

    // --- State Home ---
    var selectedDay by mutableIntStateOf(0)
        private set

    // --- Logika & Aksi Tasbih ---
    fun incrementTasbih() {
        tasbihCount++
        if (tasbihCount == roundSize) {
            completedRounds++
            tasbihCount = 0
        }
    }

    fun resetTasbih() {
        tasbihCount = 0
        completedRounds = 0
    }

    // Bagian B: Mengatur ulang hitungan saat ini, completedRounds tetap bertahan
    fun setRoundSize(size: Int) {
        _roundSize = size
        tasbihCount = 0
    }

    // --- Logika & Aksi Tracker ---
    fun togglePrayer(name: String) {
        if (name in _donePrayers) {
            _donePrayers.remove(name)
        } else {
            _donePrayers.add(name)
        }
    }

    // Bagian A: Hapus semua shalat yang sudah dicentang
    fun clearPrayers() {
        _donePrayers.clear()
    }

    // --- Logika & Aksi Home ---
    fun selectDay(index: Int) {
        selectedDay = index
    }
}