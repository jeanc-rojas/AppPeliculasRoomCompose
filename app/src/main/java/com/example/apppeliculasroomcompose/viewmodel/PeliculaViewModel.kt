package com.example.apppeliculasroomcompose.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apppeliculasroomcompose.data.Pelicula
import com.example.apppeliculasroomcompose.data.PeliculaDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

// ViewModel que expone las operaciones de películas a la interfaz.
class PeliculaViewModel(private val dao: PeliculaDao) : ViewModel() {
    // Lista de películas observada desde la base de datos.
    val listaPeliculas: Flow<List<Pelicula>> = dao.obtenerTodas()

    // Inserta una película nueva.
    fun agregarPelicula(titulo: String, genero: String, anio: Int) {
        viewModelScope.launch {
            dao.insertar(Pelicula(titulo = titulo, genero = genero, anio = anio))
        }
    }

    // Actualiza una película existente.
    fun actualizarPelicula(id: Int, titulo: String, genero: String, anio: Int) {
        viewModelScope.launch {
            dao.actualizar(Pelicula(id, titulo, genero, anio))
        }
    }

    // Elimina una película.
    fun eliminarPelicula(pelicula: Pelicula) {
        viewModelScope.launch {
            dao.eliminar(pelicula)
        }
    }

    // Devuelve la película con ese id, o null si no existe.
    suspend fun obtenerPelicula(id: Int): Pelicula? = dao.obtenerPeliculaPorId(id)

    // Devuelve las películas de un año, o una lista vacía si no hay.
    suspend fun buscarPorAnio(anio: Int): List<Pelicula> = dao.buscarPorAnio(anio)
}
