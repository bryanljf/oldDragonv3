package com.olddragon.app.data.dao

import androidx.room.*
import com.olddragon.app.data.entity.PersonagemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PersonagemDao {

    @Query("SELECT * FROM personagens ORDER BY dataCriacao DESC")
    fun getAllPersonagens(): Flow<List<PersonagemEntity>>

    @Query("SELECT * FROM personagens WHERE id = :id")
    suspend fun getPersonagemById(id: Long): PersonagemEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPersonagem(personagem: PersonagemEntity): Long

    @Update
    suspend fun updatePersonagem(personagem: PersonagemEntity)

    @Delete
    suspend fun deletePersonagem(personagem: PersonagemEntity)

    @Query("DELETE FROM personagens WHERE id = :id")
    suspend fun deletePersonagemById(id: Long)

    @Query("SELECT COUNT(*) FROM personagens")
    suspend fun getPersonagensCount(): Int
}