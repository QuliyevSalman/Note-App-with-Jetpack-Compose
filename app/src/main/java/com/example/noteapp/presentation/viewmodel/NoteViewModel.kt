package com.example.noteapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.noteapp.domain.usecasemodel.UseCaseModel
import com.example.noteapp.presentation.mapper.toDomainModel
import com.example.noteapp.presentation.mapper.toUIModel
import com.example.noteapp.presentation.model.UIModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class NoteViewModel(
    private val useCaseModel: UseCaseModel
): ViewModel() {
    private val _allNoteState = MutableStateFlow<List<UIModel>>(emptyList())
    val allNoteState = _allNoteState
    fun upsertNote(note: UIModel){
        viewModelScope.launch {
            useCaseModel.upsertNoteUseCase(note.toDomainModel())
        }
    }
    fun deleteNote(note: UIModel){
        viewModelScope.launch {
            useCaseModel.deleteNoteUseCase(note.toDomainModel())
        }
    }
    suspend fun getAllNotes(): Flow<List<UIModel>>{
        return useCaseModel.getAllNotesUseCase().map {
            list ->
            list.map {
                content ->
                content.toUIModel()
            }
        }
    }
    fun getSelectedNote(id: Int): Flow<UIModel>{
        return useCaseModel.getSelectedNoteUseCase(id).map {
            selectedNote ->
            selectedNote.toUIModel()
        }
    }
    init {
        viewModelScope.launch {
            getAllNotes().collect {
                list ->
                allNoteState.value = list
            }
        }
    }
}