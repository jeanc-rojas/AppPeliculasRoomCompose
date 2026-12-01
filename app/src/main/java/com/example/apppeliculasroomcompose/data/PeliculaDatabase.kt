package com.example.apppeliculasroomcompose.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// Base de datos Room de la aplicación (Singleton).
@Database(entities = [Pelicula::class], version = 1, exportSchema = false)
abstract class PeliculaDatabase : RoomDatabase() {
    abstract fun peliculaDao(): PeliculaDao

    companion object {
        @Volatile
        private var INSTANCIA: PeliculaDatabase? = null

        // Devuelve siempre la misma instancia de la base de datos.
        fun obtenerInstancia(context: Context): PeliculaDatabase {
            return INSTANCIA ?: synchronized(this) {
                INSTANCIA ?: Room.databaseBuilder(
                    context.applicationContext,
                    PeliculaDatabase::class.java,
                    "peliculas.db"
                ).build().also { INSTANCIA = it }
            }
        }
    }
}
