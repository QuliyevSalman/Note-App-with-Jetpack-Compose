package com.example.noteapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.noteapp.data.repositoryImpl.RepositoryImpl
import com.example.noteapp.domain.usecasemodel.UseCaseModel
import com.example.noteapp.domain.usecases.DeleteNoteUseCase
import com.example.noteapp.domain.usecases.GetAllNotesUseCase
import com.example.noteapp.domain.usecases.GetSelectedNoteUseCase
import com.example.noteapp.domain.usecases.UpsertNoteUseCase
import com.example.noteapp.presentation.screens.AddNoteScreen
import com.example.noteapp.presentation.screens.NoteScreen
import com.example.noteapp.presentation.screens.SelectedNote
import com.example.noteapp.presentation.viewmodel.NoteViewModel
import com.example.noteapp.presentation.viewmodel.NoteViewModelFactory
import com.example.noteapp.ui.theme.NoteAppTheme

class MainActivity : ComponentActivity() {
    private val db by lazy {
        (application as NoteApp).db
    }
    private val repository by lazy {  RepositoryImpl(db.dao()) }
    private val upsertNoteUseCase by lazy { UpsertNoteUseCase(repository) }
    private val deleteNoteUseCase by lazy { DeleteNoteUseCase(repository) }
    private val getAllNotesUseCase by lazy { GetAllNotesUseCase(repository) }
    private val getSelectedNote by lazy { GetSelectedNoteUseCase(repository) }
    private val useCaseModel by lazy {
        UseCaseModel(
            upsertNoteUseCase = upsertNoteUseCase,
            deleteNoteUseCase = deleteNoteUseCase,
            getAllNotesUseCase = getAllNotesUseCase,
            getSelectedNoteUseCase = getSelectedNote
        )
    }
    private val viewModel by viewModels<NoteViewModel> {
        NoteViewModelFactory(useCaseModel)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NoteAppTheme {
                val navController = rememberNavController()
                NavHost(navController, startDestination = "home_screen"){
                    composable(route = "home_screen") {
                        NoteScreen(
                            viewModel,
                            navController
                        )
                    }
                    composable(route = "add_note_screen") {
                        AddNoteScreen(
                            viewModel,
                            navController
                        )
                    }
                    composable(
                        route = "selected_note/{noteId}",
                        arguments = listOf(navArgument("noteId") {type = NavType.IntType})
                    ) {
                        val noteId = it.arguments?.getInt("noteId") ?: 0
                        SelectedNote(
                            viewModel,
                            navController,
                            noteId
                        )
                    }
                }
            }
        }
    }
}