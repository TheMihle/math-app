package com.example.mathapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mathapp.R
import com.example.mathapp.ui.viewmodels.PrefViewModel

@Composable
// List of 3 radio buttons to change the number of math tasks in every round.
fun PreferencesRadioButtons() {
    val prefViewModel: PrefViewModel = viewModel()
    val selectedOption = remember { mutableStateOf(prefViewModel.getPref("task_number", "5")) }
    val options = listOf("5", "10", "15")

//    Selectable group for accessibility
    Column(modifier = Modifier.selectableGroup(),
        horizontalAlignment = Alignment.CenterHorizontally) {

        Text(text = stringResource(R.string.problems_number), fontSize = 30.sp)
        Spacer(modifier = Modifier.height(20.dp))

        for (option in options) {
            Row(modifier = Modifier.width(200.dp)
                    .selectable(
                        selected = selectedOption.value == option,
                        onClick = {
                            selectedOption.value = option
                            prefViewModel.setPref("task_number", option) })
                    .background(if (selectedOption.value == option) MaterialTheme.colorScheme.tertiary else Color.Transparent,
                            shape = RoundedCornerShape(10.dp)),
                verticalAlignment = Alignment.Companion.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween) {

                Text(modifier = Modifier.weight(1f).padding(14.dp),
                    text = option, fontSize = 25.sp)
                RadioButton(modifier = Modifier.scale(1.2f).padding(14.dp),
                    selected = selectedOption.value == option,
                    onClick = null)
//                For Accessibility, the row selectable handles the click and not the button
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RadioButtonsPreview() {
    PreferencesRadioButtons()
}