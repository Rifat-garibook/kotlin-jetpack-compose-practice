package com.example.kotlinjetpacklearn.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    navigateToProfile: (Int, Boolean)->Unit,
    navigateToSettings: () -> Unit
){
    Column(
        modifier = Modifier.fillMaxWidth().padding(40.dp),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        Text("Home Screen")
        Button(
            onClick = {
    navigateToProfile(1,true)
            }
        ) {
            Text("Profile")
        }

        //for settings screen
        Button(
            onClick = {
   navigateToSettings()
            }
        ) {
            Text("Settings")
        }
    }
}