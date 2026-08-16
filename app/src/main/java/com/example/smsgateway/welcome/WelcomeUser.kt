package com.example.smsgateway.welcome

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

//WelcomeUser is used to display the users
class WelcomeUser {

    @Composable
    fun DisplayUser() {
        Column {
            Text("Users, please welcome")
        }
    }
}