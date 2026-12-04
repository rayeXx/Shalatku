package com.example.shalatku

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SalatKuUnitTest {

    @Test
    fun getPrayerByName_returnsMatchingPrayerOrNull() {
        val state = SalatKuUiState()
        val subuh = getPrayerByName(state, "Subuh")
        assertEquals(Prayer("Subuh", "04:35"), subuh)
        assertNull(getPrayerByName(state, "TidakAda"))
    }

    @Test
    fun toggleAndClearPrayers_updatesDonePrayersCorrectly() {
        val viewModel = SalatKuViewModel()
        viewModel.togglePrayer("Subuh")
        viewModel.togglePrayer("Maghrib")
        assertEquals(listOf("Subuh", "Maghrib"), viewModel.uiState.value.donePrayers)
        assertEquals(2, viewModel.uiState.value.doneCount)

        viewModel.togglePrayer("Subuh")
        assertEquals(listOf("Maghrib"), viewModel.uiState.value.donePrayers)

        viewModel.clearPrayers()
        assertTrue(viewModel.uiState.value.donePrayers.isEmpty())
    }

    @Test
    fun tasbihCounterAndRoundSize_workWithoutRegression() {
        val viewModel = SalatKuViewModel()
        viewModel.setRoundSize(3)
        repeat(3) { viewModel.incrementTasbih() }
        assertEquals(0, viewModel.uiState.value.tasbihCount)
        assertEquals(1, viewModel.uiState.value.completedRounds)

        viewModel.resetTasbih()
        assertEquals(0, viewModel.uiState.value.tasbihCount)
        assertEquals(0, viewModel.uiState.value.completedRounds)
    }
}
