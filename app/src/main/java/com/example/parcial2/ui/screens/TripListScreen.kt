package com.example.parcial2.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.parcial2.ui.components.AppTopBar
import com.example.parcial2.viewmodel.TripViewModel

@Composable
fun TripListScreen(
    vm: TripViewModel,
    onTripClick: (Int) -> Unit,
    onCreateTrip: () -> Unit,
    onCategories: () -> Unit
) {
    Scaffold(
        topBar = {
            AppTopBar(title = "Mis viajes", actions = {
                TextButton(onClick = onCategories) { Text("Categorías") }
            })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onCreateTrip) {
                Icon(Icons.Default.Add, contentDescription = "Crear viaje")
            }
        }
    ) { padding ->
        if (vm.trips.isEmpty()) {
            Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
                Text("No hay viajes registrados. Pulsa el botón + para crear uno.")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(vm.trips, key = { it.id }) { trip ->
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { onTripClick(trip.id) }
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(trip.name, style = MaterialTheme.typography.titleMedium)
                            Text("Destino: ${trip.destination}")
                            Text("Total gastos: $ ${"%.2f".format(vm.totalOf(trip.id))}")
                        }
                    }
                }
            }
        }
    }
}