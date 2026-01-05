package com.example.noteapp.presentation.screens.fragments.notescreen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.noteapp.R
import com.example.noteapp.presentation.model.UIModel

@Composable
fun NoteItem(
    uiModel: UIModel,
    deleteNote: () -> Unit,
    openSelectedNote: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF252525)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier.weight(1f)
                    .clickable(
                        onClick = {
                            openSelectedNote()
                        }
                    )
            ) {
                Text(
                    uiModel.title ?: "",
                    fontSize = 24.sp,
                    fontFamily = FontFamily(
                        Font(R.font.nunitoregular)
                    ),
                    color = Color.White
                )
                Text(
                    uiModel.desc ?: "",
                    fontSize = 18.sp,
                    fontFamily = FontFamily(
                        Font(R.font.nunitoregular)
                    ),
                    modifier = Modifier.alpha(0.7f),
                    color = Color.White
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Box(
                contentAlignment = Alignment.Center
            ){
                Icon(
                    imageVector = Icons.Default.Delete, contentDescription = null,
                    modifier = Modifier
                        .size(24.dp)
                        .clickable(
                            onClick = {
                                deleteNote()
                            }
                        ),
                    tint = Color.White
                )
            }

        }
    }
}
