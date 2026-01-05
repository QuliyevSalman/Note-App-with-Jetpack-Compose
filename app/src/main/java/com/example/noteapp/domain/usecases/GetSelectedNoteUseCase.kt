package com.example.noteapp.domain.usecases

import com.example.noteapp.domain.model.DomainModel
import com.example.noteapp.domain.repository.Repository
import kotlinx.coroutines.flow.Flow

class GetSelectedNoteUseCase(
    private val repository: Repository
) {
    operator fun invoke(id: Int): Flow<DomainModel>{
        return repository.getSelectedNote(id)
    }
}