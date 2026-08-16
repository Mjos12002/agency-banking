package com.example.smsgateway.route

//AppRoutes is used to manage the routes of the application
sealed class AppRoutes(val routes: String) {

    data object SignIn: AppRoutes("signin")
    data object SignUp: AppRoutes("signup")
    data object Profile: AppRoutes("profile")

}