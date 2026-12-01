package com.example.apppeliculasroomcompose.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

// Operaciones de acceso a la tabla de películas.
@Dao
interface PeliculaDao {
    // Inserta una película nueva.
    @Insert
    suspend fun insertar(pelicula: Pelicula)

    // Observa todas las películas, de la más reciente a la más antigua.
    @Query("SELECT * FROM peliculas ORDER BY id DESC")
    fun obtenerTodas(): Flow<List<Pelicula>>

    // Actualiza una película existente.
    @Update
    suspend fun actualizar(pelicula: Pelicula)

    // Elimina una película.
    @Delete
    suspend fun eliminar(pelicula: Pelicula)

    // Busca una película por su identificador.
    @Query("SELECT * FROM peliculas WHERE id = :id")
    suspend fun obtenerPeliculaPorId(id: Int): Pelicula?

    // Busca películas por año, ordenadas por título.
    @Query("SELECT * FROM peliculas WHERE anio = :anio ORDER BY titulo")
    suspend fun buscarPorAnio(anio: Int): List<Pelicula>
}
