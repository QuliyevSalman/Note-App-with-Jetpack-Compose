package com.example.noteapp.presentation.screens.fragments.notescreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.noteapp.R

@Composable
fun NoteAppTopAppBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                vertical = 24.dp,
                horizontal = 12.dp
            )
            .height(50.dp)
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

            }
        ) {
            Icon(
                painter = painterResource(R.drawable.search), contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = Color.White
            )
        }
        IconButton(
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = Color(0xFF3B3B3B)
            ),
            onClick = {

            }
        ) {
            Icon(
                painter = painterResource(R.drawable.info_outline), contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = Color.White
            )
        }
    }
}