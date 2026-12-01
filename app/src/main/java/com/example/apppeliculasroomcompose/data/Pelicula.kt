package com.example.apppeliculasroomcompose.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// Entidad que representa una película en la base de datos.
@Entity(tableName = "peliculas")
data class Pelicula(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val titulo: String,
    val genero: String,
    val anio: Int
)
