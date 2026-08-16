package com.example.smsgateway.screen

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.*
import androidx.navigation.compose.rememberNavController
import com.example.smsgateway.profile.Profile
import com.example.smsgateway.route.AppRoutes
import com.example.smsgateway.signin.SignIn
import com.example.smsgateway.signup.SignUp

//AppScreen is used to define the screens of the application
@Composable
fun AppScreen(){

    val navController = rememberNavController()

    //NavHost is used to manage different navigation
    NavHost(navController = navController, startDestination = AppRoutes.SignIn.routes){
        composable(AppRoutes.SignUp.routes) {
            SignUp(navController)
        }

        composable(AppRoutes.Profile.routes){
            Profile()
        }

        composable(AppRoutes.SignIn.routes) {
            SignIn(navController)
        }

    }
}