package com.example.smsgateway.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.smsgateway.welcome.WelcomeUser

//AppNavigation is used to manage app navigation
class AppNavigation {

    @Composable
    fun AppNavHost(navigation: NavHostController){
        NavHost(
            navController = navigation,
            startDestination = "signin"
        ){
            composable(route = "welcome") {
                WelcomeUser()
            }

        }
    }
}