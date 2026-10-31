package com.example.shalatku

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TasbihScreen(
    count: Int,
    rounds: Int,
    roundSize: Int,
    onIncrement: () -> Unit,
    onReset: () -> Unit,
    onSetRoundSize: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val targets = listOf(33, 99, 100)

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Text("Tasbih", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(4.dp))
        Text("Completed rounds: $rounds", style = MaterialTheme.typography.bodyLarge)

        Spacer(Modifier.height(12.dp))

        // Pilihan target
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(vertical = 4.dp)
        ) {
            targets.forEach { target ->
                FilterChip(
                    selected = (roundSize == target),
                    onClick = { onSetRoundSize(target) },
                    label = { Text("$target") }
                )
            }
        }

        Spacer(Modifier.height(12.dp))
        Text(
            text = "$count / $roundSize",
            style = MaterialTheme.typography.displayMedium
        )

        Spacer(Modifier.height(16.dp))

        // Tombol aksi ditata horizontal agar lebih hemat ruang vertikal saat landscape
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = onIncrement,
                modifier = Modifier.width(130.dp)
            ) {
                Text("+1")
            }

            OutlinedButton(
                onClick = onReset,
                modifier = Modifier.width(130.dp)
            ) {
                Text("Reset")
            }
        }

        // Spacer penahan di bagian bawah agar tidak terpotong tepi layar/nav bar
        Spacer(Modifier.height(32.dp))
    }
}