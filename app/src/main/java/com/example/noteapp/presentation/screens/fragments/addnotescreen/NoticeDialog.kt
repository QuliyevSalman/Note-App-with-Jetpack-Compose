package com.example.noteapp.presentation.screens.fragments.addnotescreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.ui.window.Dialog
import com.example.noteapp.R

@Composable
fun NoticeDialogFragment(
    onNoticeDialog: () -> Unit
) {
    Dialog(
        onDismissRequest = {
            onNoticeDialog()
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                painter = painterResource(R.drawable.info),
                contentDescription = null,
                modifier = Modifier.size(36.dp),
                tint = Color(0xFF606060)
            )
            Text(
                "Fill inputs!",
                fontSize = 23.sp,
                fontFamily = FontFamily(
                    Font(R.font.nunitoregular)
                ),
                color = Color(0xFFCFCFCF)
            )
            Button(
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFF0000)
                ),
                onClick = {
                    onNoticeDialog()
                }
            ) {
                Text(
                    "Okay",
                    fontSize = 18.sp,
                    fontFamily = FontFamily(
                        Font(R.font.nunitoregular)
                    ),
                    color = Color.White
                )
            }
        }
    }
}