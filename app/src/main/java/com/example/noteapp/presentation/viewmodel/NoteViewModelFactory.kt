package com.example.noteapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.noteapp.domain.usecasemodel.UseCaseModel

@Suppress("UNCHECKED_CAST")
class NoteViewModelFactory(
    private val useCaseModel: UseCaseModel
): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return NoteViewModel(useCaseModel) as T
    }
}