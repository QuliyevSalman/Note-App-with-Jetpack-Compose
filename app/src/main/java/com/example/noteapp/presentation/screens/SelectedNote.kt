package com.example.noteapp.presentation.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.noteapp.R
import com.example.noteapp.presentation.screens.fragments.selectednotescreen.SelectedNoteScreenTopBar
import com.example.noteapp.presentation.viewmodel.NoteViewModel

@Composable
fun SelectedNote(
    viewModel: NoteViewModel,
    navController: NavController,
    noteId: Int
){
    val selectedNote = viewModel.getSelectedNote(noteId).collectAsStateWithLifecycle(initialValue = null)
    Scaffold(
        containerColor = Color(0xFF252525),
        topBar = {
            SelectedNoteScreenTopBar(
                viewModel,
                navController,
                )
        }
    ) {
        paddingValues ->
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(paddingValues)
                .padding(12.dp)
        ) {
            Text(
                selectedNote.value?.title.toString(),
                fontSize = 35.sp,
                fontFamily = FontFamily(
                    Font(R.font.nunitoregular)
                ),
                color = Color.White
            )
            Text(
                selectedNote.value?.desc.toString(),
                fontSize = 23.sp,
                fontFamily = FontFamily(
                    Font(R.font.nunitoregular)
                ),
                color = Color.White,
                modifier = Modifier.padding(top = 24.dp)
            )
        }
    }

}