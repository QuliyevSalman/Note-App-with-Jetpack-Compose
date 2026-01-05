package com.example.noteapp.presentation.screens.fragments.selectednotescreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.noteapp.R
import com.example.noteapp.presentation.viewmodel.NoteViewModel

@Composable
fun SelectedNoteScreenTopBar(
    viewModel: NoteViewModel,
    navController: NavController
){
    Row(
        modifier = Modifier.fillMaxWidth()
            .background(Color(0xFF252525))
            .padding(
                vertical = 24.dp,
                horizontal = 12.dp
            )
    ) {
        IconButton(
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = Color(0xFF3B3B3B)
            ),
            modifier = Modifier.size(48.dp),
            onClick = {
                navController.popBackStack()
            }
        ) {
            Icon(
                painter = painterResource(R.drawable.arrow),
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(
                    width = 14.dp,
                    height = 22.dp
                )
            )
        }
        Spacer(modifier = Modifier.weight(1f))
        IconButton(
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = Color(0xFF3B3B3B)
            ),
            modifier = Modifier.size(48.dp),
            onClick = {
                navController.popBackStack()
            }
        ) {
            Icon(
                painter = painterResource(R.drawable.save),
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}
