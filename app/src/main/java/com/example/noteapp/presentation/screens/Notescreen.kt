package com.example.noteapp.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import com.example.noteapp.presentation.screens.fragments.notescreen.EmptyNoteList
import com.example.noteapp.presentation.screens.fragments.notescreen.NoteAppTopAppBar
import com.example.noteapp.presentation.screens.fragments.notescreen.NoteItem
import com.example.noteapp.presentation.screens.fragments.notescreen.NoteScreenFloatActionButton
import com.example.noteapp.presentation.viewmodel.NoteViewModel

@Composable
fun NoteScreen(
    viewModel: NoteViewModel,
    navController: NavController
) {
    val state = viewModel.allNoteState.collectAsState()
    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        containerColor = Color(0xFF252525),
        topBar = {
            NoteAppTopAppBar()
        },
        floatingActionButton = {
            NoteScreenFloatActionButton {
                navController.navigate("add_note_screen")
            }
        }
    ) { paddingValues ->
        if (state.value.isEmpty()) {
            EmptyNoteList(paddingValues)
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .background(Color(0xFF252525))
            ) {
                items(state.value.size) { num ->
                    NoteItem(state.value[num],  deleteNote = {
                        val note = state.value[num]
                        viewModel.deleteNote(note)
                    },
                        openSelectedNote = {
                            val noteId = state.value[num].id
                            navController.navigate("selected_note/$noteId")
                    }
                    )
                }
            }
        }
    }
}