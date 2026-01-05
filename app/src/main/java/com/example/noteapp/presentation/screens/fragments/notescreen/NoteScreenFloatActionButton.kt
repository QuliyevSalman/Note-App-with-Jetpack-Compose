package com.example.noteapp.presentation.screens.fragments.notescreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.noteapp.R

@Composable
fun NoteScreenFloatActionButton(
    addNoteAction: () -> Unit
) {
    FloatingActionButton(
        modifier = Modifier
            .padding(12.dp)
            .shadow(40.dp, RoundedCornerShape(50.dp)),
        containerColor = Color(0xFF252525),
        onClick = {
            addNoteAction()
        }
    ) {
        Icon(
            painter = painterResource(R.drawable.add),
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(48.dp)
        )
    }
}
