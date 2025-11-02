package com.vicente.cineplus.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favoritos")
data class PeliculaFavorita(
    @PrimaryKey val id: Int,
    val titulo: String,
    val genero: String,
    val imagen: String
)