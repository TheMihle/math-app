package com.example.mathapp.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
// One row of buttons that fill the width.
fun NumberRow(modifier: Modifier = Modifier, list: List<Any>, callback: (text: String) -> Any) {
    Box(modifier = modifier) {
        Row(modifier = Modifier.fillMaxWidth().fillMaxHeight(1f)) {
        val buttonModifier = Modifier.padding(15.dp)
            .weight(1f).fillMaxHeight()

            for (item in list) {
                Button(modifier = buttonModifier,
                    onClick = {callback(item.toString())},
                    shape = RoundedCornerShape(30.dp)) {

                    Text(text = "$item", fontSize = 35.sp)
                }
            }
        }
    }
}

@Preview(showBackground = true, heightDp = 100)
@Composable
fun NumberRowPreview() {
    NumberRow(list =(1..3).toList()) {}
}