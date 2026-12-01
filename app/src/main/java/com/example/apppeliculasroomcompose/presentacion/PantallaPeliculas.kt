package com.example.apppeliculasroomcompose.presentacion

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.apppeliculasroomcompose.data.Pelicula
import com.example.apppeliculasroomcompose.viewmodel.PeliculaViewModel

// Pantalla de registro y listado de películas.
@Composable
fun PantallaPeliculas(navController: NavController, viewModel: PeliculaViewModel) {
    val context = LocalContext.current
    var titulo by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }
    var anio by remember { mutableStateOf("") }
    var peliculaAEliminar by remember { mutableStateOf<Pelicula?>(null) }
    val peliculas by viewModel.listaPeliculas.collectAsStateWithLifecycle(initialValue = emptyList())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(text = "Registro de películas", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = titulo,
            onValueChange = { titulo = it },
            label = { Text("Título") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = genero,
            onValueChange = { genero = it },
            label = { Text("Género") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = anio,
            onValueChange = { anio = it },
            label = { Text("Año") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                if (titulo.isBlank() || genero.isBlank() || anio.isBlank()) {
                    Toast.makeText(context, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show()
                    return@Button
                }
                val anioEntero = anio.trim().toIntOrNull()
                if (anioEntero == null || anioEntero !in 1900..2100) {
                    Toast.makeText(context, "El año debe estar entre 1900 y 2100", Toast.LENGTH_SHORT).show()
                    return@Button
                }
                viewModel.agregarPelicula(titulo.trim(), genero.trim(), anioEntero)
                titulo = ""
                genero = ""
                anio = ""
                Toast.makeText(context, "Película agregada", Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Agregar Película")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (peliculas.isEmpty()) {
            Text("No hay películas registradas")
        } else {
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(items = peliculas, key = { it.id }) { pelicula ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = "Título: ${pelicula.titulo}")
                                Text(text = "Género: ${pelicula.genero}")
                                Text(text = "Año: ${pelicula.anio}")
                                Text(text = "ID: ${pelicula.id}")
                            }

                            IconButton(onClick = { navController.navigate("editar/${pelicula.id}") }) {
                                Icon(
                                    imageVector = Icons.Filled.Edit,
                                    contentDescription = "Editar película"
                                )
                            }

                            IconButton(onClick = { peliculaAEliminar = pelicula }) {
                                Icon(
                                    imageVector = Icons.Filled.Delete,
                                    contentDescription = "Eliminar película"
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    peliculaAEliminar?.let { pelicula ->
        AlertDialog(
            onDismissRequest = { peliculaAEliminar = null },
            title = { Text("Eliminar película") },
            text = { Text("¿Eliminar la película ${pelicula.titulo}?") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.eliminarPelicula(pelicula)
                    Toast.makeText(context, "Película eliminada", Toast.LENGTH_SHORT).show()
                    peliculaAEliminar = null
                }) {
                    Text("Eliminar")
                }
            },
            dismissButton = {
                TextButton(onClick = { peliculaAEliminar = null }) {
                    Text("Cancelar")
                }
            }
        )
    }
}
