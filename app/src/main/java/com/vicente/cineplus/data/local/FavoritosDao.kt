package com.vicente.cineplus.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoritosDao {
    @Insert
    suspend fun insert(fav: PeliculaFavorita)

    @Query("DELETE FROM favoritos WHERE id = :id")
    suspend fun delete(id: Int)

    @Query("SELECT * FROM favoritos")
    fun getAll(): Flow<List<PeliculaFavorita>>
}