package com.example.apppeliculasroomcompose.presentacion

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.apppeliculasroomcompose.data.Pelicula
import com.example.apppeliculasroomcompose.viewmodel.PeliculaViewModel
import kotlinx.coroutines.launch

// Pantalla que busca películas por año de estreno.
@Composable
fun PantallaBuscarPorAnio(viewModel: PeliculaViewModel) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var anioTexto by remember { mutableStateOf("") }
    var resultados by remember { mutableStateOf<List<Pelicula>>(emptyList()) }
    var buscado by remember { mutableStateOf(false) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Buscar por año", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = anioTexto,
            onValueChange = { anioTexto = it },
            label = { Text("Año") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                val anio = anioTexto.toIntOrNull()
                if (anio == null || anio !in 1900..2100) {
                    Toast.makeText(context, "El año debe estar entre 1900 y 2100", Toast.LENGTH_SHORT).show()
                    return@Button
                }
                scope.launch {
                    resultados = viewModel.buscarPorAnio(anio)
                    buscado = true
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Buscar")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (buscado) {
            if (resultados.isEmpty()) {
                Text("No hay películas registradas en ese año")
            } else {
                val cantidad = resultados.size
                Text("Se encontraron $cantidad ${if (cantidad == 1) "película" else "películas"}")
                Spacer(modifier = Modifier.height(8.dp))
                LazyColumn {
                    items(items = resultados, key = { it.id }) { pelicula ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(text = "Título: ${pelicula.titulo}")
                                Text(text = "Género: ${pelicula.genero}")
                                Text(text = "Año: ${pelicula.anio}")
                            }
                        }
                    }
                }
            }
        }
    }
}
