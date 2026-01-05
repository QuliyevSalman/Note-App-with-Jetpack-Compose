package com.example.noteapp.domain.usecases

import com.example.noteapp.domain.model.DomainModel
import com.example.noteapp.domain.repository.Repository
import kotlinx.coroutines.flow.Flow

class GetAllNotesUseCase(
    private val repository: Repository
) {
    suspend operator fun invoke(): Flow<List<DomainModel>>{
        return repository.getAllNotes()
    }
}