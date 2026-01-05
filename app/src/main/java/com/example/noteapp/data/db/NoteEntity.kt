package com.example.noteapp.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class NoteEntity(
    val title: String,
    val desc: String,
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0
)