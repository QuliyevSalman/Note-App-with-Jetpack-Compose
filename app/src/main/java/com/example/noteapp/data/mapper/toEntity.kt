package com.example.noteapp.data.mapper

import com.example.noteapp.data.db.NoteEntity
import com.example.noteapp.domain.model.DomainModel

fun DomainModel.toEntity(): NoteEntity{
    return NoteEntity(
        title,
        desc,
        id
    )
}