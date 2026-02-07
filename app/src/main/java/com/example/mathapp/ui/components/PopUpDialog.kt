package com.example.mathapp.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mathapp.R

@Composable
// Dialog used for wrong answer, finished round and exit
fun PopUpDialog(
    onDismissRequest: () -> Unit,
    onConfirmation: () -> Unit,
    dialogTitle: String,
    dialogText: String,
    icon: ImageVector = Icons.Filled.Info,
    dismissButton: Boolean = true)
{
    AlertDialog(
        icon = { icon?.let { Icon(it,
            contentDescription = "Dialog Icon",
            modifier = Modifier.size(60.dp))}},
        title = { Text(text = dialogTitle, fontSize = 35.sp) },
        text = { Text(text = dialogText, fontSize = 25.sp, lineHeight = 35.sp) },
        onDismissRequest = { onDismissRequest() },
        confirmButton = {
            TextButton(onClick = { onConfirmation() }) {
                Text(text = stringResource(R.string.button_confirm), fontSize = 25.sp)
            }
        },
        dismissButton = {
            if (dismissButton){
                TextButton(onClick = { onDismissRequest() }) {
                    Text(text = stringResource(R.string.button_dismiss), fontSize = 25.sp)
                }
            }
        }
    )
}
