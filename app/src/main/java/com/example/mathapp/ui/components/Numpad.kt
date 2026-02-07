package com.example.mathapp.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
// Numpad of 4 rows of buttons with numbers.
fun Numpad(modifier: Modifier = Modifier, callback: (text: String) -> Any) {
    Column( modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally) {

        NumberRow(modifier = Modifier.weight(1f),
            list = (1..3).toList(),
            callback = callback)
        NumberRow(modifier = Modifier.weight(1f),
            list =(4..6).toList(),
            callback = callback)
        NumberRow(modifier = Modifier.weight(1f),
            list = (7..9).toList(),
            callback = callback)
        NumberRow(modifier = Modifier.weight(1f),
            list = listOf("\u21E4","0", "\u2192"),
            callback = callback)
    }
}

@Preview(showBackground = true, heightDp = 400)
@Composable
fun NumpadPreview() {
        Numpad(modifier = Modifier.padding(10.dp).fillMaxSize(), callback = {})
}