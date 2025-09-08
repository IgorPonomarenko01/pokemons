package com.example.pokemontestbyponomarenkoigor.data.main

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PokDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(pokemons: List<PokEntity>)
    @Query(
        """
        SELECT * FROM pokemons
        ORDER BY id ASC
    """
    )
    fun getAllPoks(): Flow<List<PokEntity>>
    @Query("SELECT * FROM pokemons WHERE id = :pokId")
    suspend fun getPokById(pokId: Int): PokEntity
    @Query("SELECT * FROM pokemons ORDER BY id ASC")
    suspend fun getAllOnce(): List<PokEntity>
    @Query("DELETE FROM pokemons")
    suspend fun deleteAllPokemons()
}