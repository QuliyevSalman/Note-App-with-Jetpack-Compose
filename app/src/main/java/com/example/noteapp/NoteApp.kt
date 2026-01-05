package com.example.noteapp

import android.app.Application
import androidx.room.Room
import com.example.noteapp.data.db.NoteDatabase

class NoteApp: Application() {
    lateinit var db: NoteDatabase
        private set

    override fun onCreate() {
        super.onCreate()

        db = Room.databaseBuilder(
            applicationContext,
            NoteDatabase::class.java,
            "db"
        ).build()
    }
}