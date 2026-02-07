package com.example.mathapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.mathapp.R

@Composable
fun AboutPage(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {


        Image(modifier = Modifier.size(200.dp),
            painter = painterResource(R.drawable.input_numbers),
            contentDescription = "Logo of numbers",
            contentScale = ContentScale.Fit)
        Spacer(modifier = Modifier.padding(15.dp))

        Text(text = stringResource(R.string.about_app),
            modifier = Modifier.padding(15.dp),
            fontSize = 35.sp)
        Text(text = stringResource(R.string.about_app_content),
            modifier = Modifier.padding(25.dp),
            fontSize = 20.sp, lineHeight = 25.sp)
    }
}



@Preview(showBackground = true, locale = "en")
@Composable
fun AboutAppPreview() {
    AboutPage(rememberNavController())
}

