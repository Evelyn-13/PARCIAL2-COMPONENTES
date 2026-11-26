package com.example.parcial2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.parcial2.ui.components.AppTopBar
import com.example.parcial2.viewmodel.TripViewModel

@Composable
fun CategoriesScreen(vm: TripViewModel, onBack: () -> Unit) {
    Scaffold(topBar = { AppTopBar(title = "Categorías", onBack = onBack) }) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(vm.categories, key = { it.id }) { c ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Text(c.name, modifier = Modifier.padding(16.dp))
                }
            }
        }
    }
}