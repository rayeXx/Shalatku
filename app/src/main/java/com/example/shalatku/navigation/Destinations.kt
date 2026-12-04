package com.example.shalatku.navigation

import kotlinx.serialization.Serializable

@Serializable
object Home

@Serializable
object Tracker

@Serializable
object Tasbih

// Menggunakan nama Log sesuai instruksi tugas.
// Jika suatu saat file lain mengimpor android.util.Log, gunakan import alias:
// `import com.example.shalatku.navigation.Log as LogRoute`
@Serializable
object Log

@Serializable
data class PrayerDetail(val name: String)
