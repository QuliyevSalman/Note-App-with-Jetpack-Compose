package com.example.noteapp.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.noteapp.R
import com.example.noteapp.presentation.model.UIModel
import com.example.noteapp.presentation.viewmodel.NoteViewModel

@Composable
fun AddNoteScreen(
    viewModel: NoteViewModel,
    navController: NavController
) {
    var title by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    Scaffold(
        containerColor = Color(0xFF252525),
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        vertical = 24.dp,
                        horizontal = 12.dp
                    )
                    .background(Color(0xFF252525)),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Note App",
                    fontSize = 43.sp,
                    fontFamily = FontFamily(
                        Font(resId = R.font.nunitosemibold)
                    ),
                    color = Color(0xFFFFFFFF)
                )
                Spacer(modifier = Modifier.weight(1f))
                IconButton(
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = Color(0xFF3B3B3B)
                    ),
                    onClick = {
                        if (title.isNotEmpty() && desc.isNotEmpty()) {
                            val note = UIModel(
                                title = title,
                                desc = desc
                            )
                            viewModel.upsertNote(note)
                            navController.popBackStack()
                        }
                    }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.save), contentDescription = null,
                        modifier = Modifier.size(24.dp),
                        tint = Color.White
                    )
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color(0xFF252525))
                .padding(12.dp)
        ) {
            OutlinedTextField(
                value = title,
                onValueChange = {
                    title = it
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                maxLines = 1,
                placeholder = {
                    Text("Title", color = Color(0xFF9A9A9A))
                },
                colors = OutlinedTextFieldDefaults.colors(Color.White, Color.White),

                )
            OutlinedTextField(
                value = desc,
                onValueChange = {
                    desc = it
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                maxLines = 4,
                placeholder = {
                    Text("Description", color = Color(0xFF9A9A9A))
                },
                colors = OutlinedTextFieldDefaults.colors(Color.White, Color.White),
                keyboardActions = KeyboardActions(
                    onDone = {
                        if (title.isNotEmpty() && desc.isNotEmpty()) {
                            val note = UIModel(
                                title = title,
                                desc = desc
                            )
                            viewModel.upsertNote(note)
                            navController.popBackStack()
                        }
                    }
                )
            )
        }
    }
}
