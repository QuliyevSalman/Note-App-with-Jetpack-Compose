package com.example.noteapp.presentation.mapper

import com.example.noteapp.domain.model.DomainModel
import com.example.noteapp.presentation.model.UIModel

fun UIModel.toDomainModel(): DomainModel{
    return DomainModel(
        title ?: "",
        desc ?: "",
        id
    )
}