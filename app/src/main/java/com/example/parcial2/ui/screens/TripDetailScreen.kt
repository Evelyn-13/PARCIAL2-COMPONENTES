package com.example.parcial2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.parcial2.ui.components.AppTopBar
import com.example.parcial2.viewmodel.TripViewModel

@Composable
fun TripDetailScreen(
    vm: TripViewModel,
    tripId: Int,
    onBack: () -> Unit,
    onAddExpense: () -> Unit
) {
    val trip = vm.getTrip(tripId)

    Scaffold(topBar = { AppTopBar(title = "Detalle del viaje", onBack = onBack) }) { padding ->
        if (trip == null) {
            Text("Viaje no encontrado", modifier = Modifier.padding(padding).padding(16.dp))
            return@Scaffold
        }

        val expenses = vm.expensesOf(tripId)

        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text(trip.name, style = MaterialTheme.typography.headlineSmall)
            Text("Destino: ${trip.destination}")
            Text("Desde: ${trip.startDate}  Hasta: ${trip.endDate}")
            Text(
                "Total de gastos: $ ${"%.2f".format(vm.totalOf(tripId))}",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(top = 8.dp)
            )

            Button(
                onClick = onAddExpense,
                modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp)
            ) { Text("Registrar gasto") }

            Text("Gastos", style = MaterialTheme.typography.titleMedium)

            if (expenses.isEmpty()) {
                Text("Aún no hay gastos registrados.", modifier = Modifier.padding(top = 8.dp))
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(expenses, key = { it.id }) { e ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(e.description, style = MaterialTheme.typography.titleSmall)
                                Text("Categoría: ${e.category}")
                                Text("Fecha: ${e.date}")
                                Text("Valor: $ ${"%.2f".format(e.amount)}")
                            }
                        }
                    }
                }
            }
        }
    }
}