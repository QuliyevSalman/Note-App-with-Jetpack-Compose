package com.example.noteapp.presentation.mapper

import com.example.noteapp.domain.model.DomainModel
import com.example.noteapp.presentation.model.UIModel

fun DomainModel.toUIModel(): UIModel{
    return UIModel(
        title,
        desc,
        id
    )
}