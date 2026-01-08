package com.example.kotlinjetpacklearn.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost

import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.kotlinjetpacklearn.screens.HomeScreen
import com.example.kotlinjetpacklearn.screens.ProfileScreen
import com.example.kotlinjetpacklearn.screens.SettingsScreen

@Composable
fun NavGrap(navController: NavHostController,modifier: Modifier){

    NavHost(
        navController = navController,
        startDestination = NavRoute.Home.path
    ){
        addHomeScreen(
            navController = navController,
            navGraphBuilder = this
        )

        addProfileScreen(
            navController = navController,
            navGraphBuilder = this
        )

        addSettingsScreen(
            navController = navController,
            navGraphBuilder = this
        )
    }

}

fun addHomeScreen(navController: NavHostController,navGraphBuilder: NavGraphBuilder){
     navGraphBuilder.composable(
  route = NavRoute.Home.path
     ){
      HomeScreen(
          navigateToProfile = {
              id,showDetails->
              navController.navigate(NavRoute.Profile.createRoute(id,showDetails))
          }  ,
          navigateToSettings = {
              navController.navigate(NavRoute.Settings.path)
          }
      )
     }
}

fun addProfileScreen(navController: NavHostController,navGraphBuilder: NavGraphBuilder){
  navGraphBuilder.composable(
    route = NavRoute.Profile.path.plus("/{id}/{showDetails}"),
      arguments = listOf(
          navArgument("id"){
              type = NavType.IntType
          },
          navArgument("showDetails"){
              type = NavType.BoolType
          }
      )
  ){

      navBackStackEntry -> val args = navBackStackEntry.arguments
      ProfileScreen(
          id = args?.getInt("id")!!,
          showDetails = args?.getBoolean("showDetails")!!,
          navigateToSettings = {
              navController.navigate(NavRoute.Settings.path)
          }

      )
  }
}

fun addSettingsScreen(
    navController: NavHostController,
    navGraphBuilder: NavGraphBuilder
){
    navGraphBuilder.composable(
        route = NavRoute.Settings.path
    ){
        SettingsScreen(
            navigateToHome = {
                navController.navigate(NavRoute.Home.path)
            }
        )
    }
}
