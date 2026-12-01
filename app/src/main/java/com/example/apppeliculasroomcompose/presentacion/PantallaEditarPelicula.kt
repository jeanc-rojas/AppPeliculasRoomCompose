package com.example.apppeliculasroomcompose.presentacion

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.apppeliculasroomcompose.viewmodel.PeliculaViewModel

// Pantalla para editar una película existente.
@Composable
fun PantallaEditarPelicula(id: Int, navController: NavController, viewModel: PeliculaViewModel) {
    val context = LocalContext.current
    var titulo by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }
    var anio by remember { mutableStateOf("") }
    var cargado by remember { mutableStateOf(false) }

    // Carga los datos de la película al entrar en la pantalla.
    LaunchedEffect(id) {
        val pelicula = viewModel.obtenerPelicula(id)
        if (pelicula == null) {
            Toast.makeText(context, "Película no encontrada", Toast.LENGTH_SHORT).show()
            navController.popBackStack()
        } else {
            titulo = pelicula.titulo
            genero = pelicula.genero
            anio = pelicula.anio.toString()
            cargado = true
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(text = "Editar película", style = MaterialTheme.typography.titleLarge)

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
                if (titulo.trim().isEmpty() || genero.trim().isEmpty() || anio.trim().isEmpty()) {
                    Toast.makeText(context, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show()
                    return@Button
                }
                val anioEntero = anio.trim().toIntOrNull()
                if (anioEntero == null || anioEntero !in 1900..2100) {
                    Toast.makeText(context, "El año debe estar entre 1900 y 2100", Toast.LENGTH_SHORT).show()
                    return@Button
                }
                viewModel.actualizarPelicula(id, titulo.trim(), genero.trim(), anioEntero)
                Toast.makeText(context, "Película actualizada", Toast.LENGTH_SHORT).show()
                navController.popBackStack()
            },
            enabled = cargado,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Actualizar")
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedButton(
            onClick = { navController.popBackStack() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cancelar")
        }
    }
}
