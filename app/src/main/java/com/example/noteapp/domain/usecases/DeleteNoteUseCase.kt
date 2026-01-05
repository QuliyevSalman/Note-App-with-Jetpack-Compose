package com.example.noteapp.domain.usecases

import com.example.noteapp.domain.model.DomainModel
import com.example.noteapp.domain.repository.Repository

class DeleteNoteUseCase(
    private val repository: Repository
) {
    suspend operator fun invoke(note: DomainModel){
        repository.deleteNote(note)
    }
}