package com.example.noteapp.data.repositoryImpl

import com.example.noteapp.data.db.NoteDao
import com.example.noteapp.data.mapper.toDomainModel
import com.example.noteapp.data.mapper.toEntity
import com.example.noteapp.domain.model.DomainModel
import com.example.noteapp.domain.repository.Repository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RepositoryImpl(
    private val dao: NoteDao
): Repository {
    override suspend fun upsertNote(note: DomainModel) {
        dao.upsertNote(note.toEntity())
    }

    override suspend fun deleteNote(note: DomainModel) {
        dao.deleteNote(note.toEntity())
    }

    override suspend fun getAllNotes(): Flow<List<DomainModel>> {
        return dao.getAllNote().map {
            listEntities ->
            listEntities.map {
                entity ->
                entity.toDomainModel()
            }
        }
    }

    override fun getSelectedNote(id: Int): Flow<DomainModel> {
        return dao.getSelectedNote(id).map {
            entity ->
            entity.toDomainModel()
        }
    }
}