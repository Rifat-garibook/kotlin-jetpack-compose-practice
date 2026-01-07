package com.example.kotlinjetpacklearn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.kotlinjetpacklearn.coreComponents.NetworkStateHandler
import com.example.kotlinjetpacklearn.coreComponents.NetworkStateListener

class MainActivity : ComponentActivity(), NetworkStateListener by NetworkStateHandler() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()

            NavHost(
                navController = navController,
                startDestination = "first"
            ) {

                composable("first") {
                    FirstScreen(navController)
                }

                composable(
                    route = "second/{userName}",
                    arguments = listOf(
                        navArgument("userName") {
                            type = NavType.StringType
                        }
                    )
                ) { backStackEntry ->

                    SecondScreen(
                        navController = navController,
                        userName = backStackEntry.arguments?.getString("userName")
                    )
                }
            }
        }

    }
}

@Composable
fun FirstScreen(navController: NavController){
    Column()  {

        Text(text = "This is first screen")
        var enteredText by remember{
            mutableStateOf("")
        }

        TextField(
            value = enteredText,
            onValueChange = { enteredText = it },
            modifier = Modifier.fillMaxWidth()

        )
        Button(
            onClick = {
             navController.navigate("second/$enteredText")
            }
        ) {
            Text("Go to 2nd Screen")
        }
    }
}
@Composable
fun SecondScreen(navController: NavController, userName: String?){
    Column()  {
        Text(" This Is Second Screen $userName")
        Button(
            onClick = {
                navController.navigate("first")
            }
        ) {
            Text("Go to 1st Screen")
        }
    }
}