package com.example.mathapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.mathapp.R
import com.example.mathapp.ui.components.PreferencesRadioButtons

@Composable
fun Preferences(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {

        Image(modifier = Modifier.size(200.dp),
            painter = painterResource(R.drawable.abacus),
            contentDescription = "Icon of Abacus",
            contentScale = ContentScale.Fit)
        Spacer(modifier = Modifier.padding(25.dp))
        PreferencesRadioButtons()
    }
}


@Preview(showBackground = true, locale = "en")
@Composable
fun PreferencesPreview() {
    Preferences(rememberNavController())
}


