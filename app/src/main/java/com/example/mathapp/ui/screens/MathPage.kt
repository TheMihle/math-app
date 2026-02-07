package com.example.mathapp.ui.screens

import com.example.mathapp.R
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Warning
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.mathapp.ui.viewmodels.MathViewModel
import com.example.mathapp.ui.components.MathDisplay
import com.example.mathapp.ui.components.Numpad
import com.example.mathapp.ui.components.PopUpDialog

@Composable
fun MathPage(navController: NavController) {
    val mathViewModel: MathViewModel = viewModel()

//    Popup dialog when trying to exit to confirm exit
    BackHandler {
        mathViewModel.setExitDialog(true)
    }
//    Dialog for pressing back button
    if (mathViewModel.exitDialog.value) {
        PopUpDialog(onConfirmation = {
            navController.popBackStack()
            mathViewModel.setExitDialog(false) },
            onDismissRequest = {mathViewModel.setExitDialog(false)},
            dialogTitle = stringResource(R.string.exit_title),
           dialogText = stringResource(R.string.exit_text),
            icon = Icons.Filled.Warning)
    }

//    Dialog for completing a round
    if (mathViewModel.completeDialog.value) {
        PopUpDialog(onConfirmation = {
            mathViewModel.resetViewController() },
            onDismissRequest = {
                mathViewModel.setCompleteDialog(false)
                navController.popBackStack() },
            dialogTitle = stringResource(R.string.complete_title),
            dialogText = stringResource(R.string.complete_text),
            icon = Icons.Filled.Star)
    }

//    Dialog for wrong answer
    if (mathViewModel.wrongDialog.value) {
        PopUpDialog(onConfirmation = {
            mathViewModel.setWrongDialog(false) },
            onDismissRequest = { mathViewModel.setWrongDialog(false) },
            dialogTitle = stringResource(R.string.wrong_title),
            dialogText = stringResource(R.string.wrong_text) + "\n" + mathViewModel.task.value + " " + mathViewModel.getSolution(),
            icon = Icons.Filled.Clear,
            dismissButton = false)
    }

//    Numpad logic
    val callback = { it: String ->
        when (it) {
            "\u21E4" -> { mathViewModel.removeNum() }
            "\u2192" -> { mathViewModel.submit() }
            else -> { mathViewModel.addNum(it) }
        }
    }

//    Actual ui
    Column(modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        MathDisplay(
            mathViewModel = mathViewModel,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f))
        Numpad(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f), callback)
    }
}

@Preview(showBackground = true, locale = "de")
@Composable
fun MathPagePreview() {
    MathPage(rememberNavController())
}
