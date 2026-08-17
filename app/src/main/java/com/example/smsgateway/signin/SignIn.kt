package com.example.smsgateway.signin

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.windowInsetsBottomHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.smsgateway.ui.theme.SmsGatewayTheme

@Composable
fun SignIn(navController: NavController){
    val context = LocalContext.current
    Column(
        Modifier
            .fillMaxSize()
            .background(Color(0xFFF1F1F1))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            Box(
                modifier = Modifier
                    .weight(1f) // Fills remaining space and pushes the row down
                    .fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center
                ) {
                    SignInForm()
            }
            }
            Row(
                modifier = Modifier.background(Color.Black)
            ) {
                Text(
                    "v 0.1",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(3.dp)
                        .background(Color(0xFF07071E)),
                    color = Color(0xFFEAC002),
                    textAlign = TextAlign.End,
                )
            }
        }

    }
}

@Composable
fun SignInForm() {
    var usernameState by remember {
        mutableStateOf("")
    }
    var passwordState by remember {
        mutableStateOf("")
    }

    var email by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .padding(10.dp)
            .fillMaxWidth()
            .border(1.dp, color = Color(0xFFFFFFFF), shape = RoundedCornerShape(5.dp))
            .shadow(
                elevation = 4.dp,
                ambientColor = Color.Green,
                spotColor = Color.DarkGray
            )
            .background(Color.White)
            .padding(10.dp)
    ) {

        TextField(
            value = usernameState,
            onValueChange = {uname -> usernameState = uname},
            label = {Text(
                "Username",
                color = Color.Black
            )},
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(size = 5.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color(0xFFF7E181),
                unfocusedContainerColor = Color(0xFFFAE175),
                errorContainerColor = Color.Red,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            )
        )
        Spacer(
            modifier = Modifier.padding(15.dp)
        )
        TextField(
            value = passwordState,
            onValueChange = {passwd -> passwordState = passwd},
            label = {Text(
                "Password",
                color = Color.Black
            )},
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(size = 5.dp),
            visualTransformation = PasswordVisualTransformation(),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color(0xFFF7E181),
                unfocusedContainerColor = Color(0xFFFAE175),
                errorContainerColor = Color.Red,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            )
        )


        Spacer(
            modifier = Modifier.padding(20.dp)
        )

        Button(
            onClick = {},
            shape = RoundedCornerShape(
                size = 5.dp
            ),
            modifier = Modifier.align(Alignment.End),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFE88F02),
                contentColor = Color.Black
            )
        ) {
            Text("Submit")
        }

        Spacer(
            modifier = Modifier.size(10.dp)
        )
        Text(usernameState,
            color = Color.Red)


    }
}

@Preview(showBackground = true)
@Composable
fun SignInPreview(){
    SmsGatewayTheme {
        val navController = rememberNavController()
        SignIn(navController)
    }
}