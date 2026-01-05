package com.example.noteapp.domain.usecasemodel

import com.example.noteapp.domain.usecases.DeleteNoteUseCase
import com.example.noteapp.domain.usecases.GetAllNotesUseCase
import com.example.noteapp.domain.usecases.GetSelectedNoteUseCase
import com.example.noteapp.domain.usecases.UpsertNoteUseCase

data class UseCaseModel(
    val upsertNoteUseCase: UpsertNoteUseCase,
    val deleteNoteUseCase: DeleteNoteUseCase,
    val getAllNotesUseCase: GetAllNotesUseCase,
    val getSelectedNoteUseCase: GetSelectedNoteUseCase
)