package com.example.noteapp.data.mapper

import com.example.noteapp.data.db.NoteDao
import com.example.noteapp.data.db.NoteEntity
import com.example.noteapp.domain.model.DomainModel

fun NoteEntity.toDomainModel(): DomainModel {
    return DomainModel(
        title,
        desc,
        id
    )
}