package com.example.noteapp.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {
    @Upsert
    suspend fun upsertNote(note: NoteEntity)
    @Delete
    suspend fun deleteNote(note: NoteEntity)
    @Query("SELECT * FROM noteentity")
    fun getAllNote(): Flow<List<NoteEntity>>
    @Query("SELECT * FROM NOTEENTITY WHERE id = :id")
    fun getSelectedNote(id: Int): Flow<NoteEntity>
}