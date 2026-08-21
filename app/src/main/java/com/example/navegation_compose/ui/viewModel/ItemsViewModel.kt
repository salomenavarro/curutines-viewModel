package com.example.navegation_compose.ui.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.navegation_compose.ui.data.Item
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class ItemsViewModel : ViewModel() {

    var listaItems by mutableStateOf(value = listOf<Item>())
        private set

    fun cargarItems() {
        viewModelScope.launch {
            delay(timeMillis = 1500)

            listaItems = listOf(
                Item(nombre = "Fresa", tipo = "Fruta", color = "Rojo"),
                Item(nombre = "Zanahoria", tipo = "Verdura", color = "Naranja"),
                Item(nombre = "Gato", tipo = "Animal", color = "Café"),
                Item(nombre = "Banano", tipo = "Fruta", color = "Amarillo")
            )
        }
    }
}