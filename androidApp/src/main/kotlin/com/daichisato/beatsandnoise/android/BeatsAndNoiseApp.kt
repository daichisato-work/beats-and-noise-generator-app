package com.daichisato.beatsandnoise.android

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.daichisato.beatsandnoise.shared.ModuleBoundary
import com.daichisato.beatsandnoise.shared.SharedBootstrap

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BeatsAndNoiseApp() {
    val bootstrap = remember { SharedBootstrap() }
    val boundary = remember { bootstrap.moduleBoundary() }

    MaterialTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(bootstrap.appName()) },
                )
            },
        ) { innerPadding ->
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    Text(
                        text = bootstrap.platformSummary(),
                        style = MaterialTheme.typography.headlineSmall,
                    )
                    Text(
                        text = bootstrap.audioStatus(),
                        style = MaterialTheme.typography.bodyLarge,
                    )
                    ModuleBoundaryCard(boundary = boundary)
                }
            }
        }
    }
}

@Composable
private fun ModuleBoundaryCard(boundary: ModuleBoundary) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text("Responsibility boundaries", style = MaterialTheme.typography.titleMedium)
            BoundaryRow(label = "shared", value = boundary.shared)
            BoundaryRow(label = "android", value = boundary.android)
            BoundaryRow(label = "ios", value = boundary.ios)
        }
    }
}

@Composable
private fun BoundaryRow(label: String, value: String) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(label, style = MaterialTheme.typography.labelLarge)
        Text(value, style = MaterialTheme.typography.bodyMedium)
    }
}
