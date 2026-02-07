package com.example.mathapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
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
import com.example.mathapp.navigation.Screen

@Composable
fun FrontPage(navController: NavController) {
    Column( modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Image(modifier = Modifier.size(200.dp),
            painter = painterResource(R.drawable.input_numbers),
            contentDescription = "Logo of numbers",
            contentScale = ContentScale.Fit)
        Spacer(modifier = Modifier.padding(25.dp))

        FrontPageButtons(navController)
    }
}

@Composable
fun FrontPageButtons(navController: NavController) {
    val buttonModifier = Modifier.padding(15.dp)
        .size(height = 65.dp, width = 330.dp)
    val iconModifier = Modifier.size(40.dp)
    val textSize = 25.sp

    Button(modifier = buttonModifier,
        onClick = { navController.navigate(Screen.MATH_PAGE) },
        shape = RoundedCornerShape(30.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Icon(imageVector =  Icons.Filled.PlayArrow, contentDescription = "Play Icon",
                modifier = iconModifier.align(Alignment.CenterStart))
            Text(text = stringResource(R.string.start_game), fontSize = textSize)
        }
    }
    Button(modifier = buttonModifier,
        onClick = { navController.navigate(Screen.ABOUT_PAGE) },
        shape = RoundedCornerShape(30.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Icon(imageVector =  Icons.Filled.Info, contentDescription = "Info Icon",
                modifier = iconModifier.align(Alignment.CenterStart))
            Text(text = stringResource(R.string.about_app), fontSize = textSize)
        }
    }
    Button(modifier = buttonModifier,
        onClick = { navController.navigate(Screen.PREFERENCES) },
        shape = RoundedCornerShape(30.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Icon(imageVector =  Icons.Filled.Settings, contentDescription = "Settings Icon",
                modifier = iconModifier.align(Alignment.CenterStart))
            Text(text = stringResource(R.string.preferences), fontSize = textSize)
        }
    }
}

@Preview(showBackground = true, locale = "en")
@Composable
fun FrontViewPreview() {
    FrontPage(rememberNavController())
}