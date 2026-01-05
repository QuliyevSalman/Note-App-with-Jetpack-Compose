package com.example.noteapp.domain.repository

import com.example.noteapp.domain.model.DomainModel
import kotlinx.coroutines.flow.Flow

interface Repository {
    suspend fun upsertNote(note: DomainModel)
    suspend fun deleteNote(note: DomainModel)
    suspend fun getAllNotes(): Flow<List<DomainModel>>
    fun getSelectedNote(id: Int): Flow<DomainModel>
}