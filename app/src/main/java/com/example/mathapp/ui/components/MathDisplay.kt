package com.example.mathapp.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mathapp.ui.viewmodels.MathViewModel
import androidx.compose.ui.graphics.Color

@Composable
// The display part of the math task screen, with field for task and field for input from numpad
fun MathDisplay(mathViewModel: MathViewModel, modifier: Modifier = Modifier) {
    Column(modifier = modifier,
        horizontalAlignment = Alignment.Companion.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(modifier = Modifier.height(80.dp),
            text = mathViewModel.task.value + " ?", fontSize = 60.sp)
        Spacer(modifier = Modifier.height(30.dp))
        TextField(modifier = Modifier.width(300.dp),
            readOnly = true,
            onValueChange = {},
            value = mathViewModel.input.value,
            singleLine = true,
            shape = RoundedCornerShape(20.dp),
            textStyle = TextStyle(fontSize = 60.sp,
                textAlign = TextAlign.Center),
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
        ))

//        Text(text = mathViewModel.input.value, fontSize = 60.sp, modifier = textModifier)
    }
}

