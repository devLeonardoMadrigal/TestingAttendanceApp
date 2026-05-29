package com.example.testingattendanceapp

import ads_mobile_sdk.c20
import android.annotation.SuppressLint
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.testingattendanceapp.ui.theme.TestingAttendanceAppTheme
import java.sql.Timestamp
import java.time.LocalDate
import java.time.temporal.ChronoUnit
import kotlin.collections.mutableListOf


/*

Develop an Android application for schools or companies
to manage attendance digitally using QR code scanning, GPS verification, and real-time reporting.

Features
User login/signup
QR code attendance
GPS location validation
Attendance history
Admin dashboard
Push notifications
 */

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestingAttendanceAppTheme {
                val navController = rememberNavController()
                var userList = remember { mutableListOf(
                    User(
                        userName = "Leo1",
                        password = "Leo1",
                        isAdmin = false,
                        lastAttendance = (LocalDate.now() ).minus(1, ChronoUnit.DAYS).toString()
                    ),
                    User(
                        userName = "Leo2",
                        password = "Leo2",
                        isAdmin = false,
                        lastAttendance = (LocalDate.now() ).minus(1, ChronoUnit.DAYS).toString()
                    ),
                    User(
                        userName = "Leo3",
                        password = "Leo3",
                        isAdmin = false,
                        lastAttendance = (LocalDate.now() ).minus(1, ChronoUnit.DAYS).toString()
                    )
                ) }

                Scaffold(modifier = Modifier.fillMaxSize()) {
                    NavHost(navController = navController, startDestination = "LoginScreen"){
                        composable(route = "LoginScreen", ){
                            LoginScreen(
                                navController = navController
                            )
                        }
                        composable(route = "MainUserScreen/{userName}",){ backStackEntry ->

                            val userName = backStackEntry.arguments?.getString("userName")

                            MainUserScreen(
                                navController = navController,
                                userName = userName,
                                userList = userList,
                            )
                        }
                        composable(route = "SignUpScreen", ){
                            SignUpScreen(
                                navController = navController
                            )
                        }
                        composable(route = "MainAdminScreen/{userName}", ){ backStackEntry ->
                            val userName = backStackEntry.arguments?.getString("userName")

                            MainAdminScreen(
                                navController = navController,
                                userName = userName,
                                userList = userList
                            )
                        }
                    }
                }
            }
        }
    }
}

data class User(
    val userName: String,
    val password: String,
    val isAdmin: Boolean = false,
    var lastAttendance: String
)

@Composable
fun LoginScreen(navController: NavController) {
    var userNameInput by remember { mutableStateOf("") }
    var passwordInput by remember { mutableStateOf("") }

    Column(
        Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF0c0e13),
                        Color(0xFF191c20),
                        Color(0xFF1d2024),
                    )
                )
            )
            .padding(20.dp)
        ,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Column(
            Modifier
                .fillMaxWidth()
                .background(
                    color = Color(0xFF565f71),
                    shape = RoundedCornerShape(20.dp))
                .padding(20.dp)
            ,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {



            Text("Attendance App", fontWeight = FontWeight.Bold, fontSize = 32.sp, color = Color.White)
            Spacer(Modifier.size(15.dp))

            OutlinedTextField(
                value = userNameInput,
                modifier = Modifier.height(60.dp),
                onValueChange = {userNameInput = it},
                label = {Text("Username", fontWeight = FontWeight.SemiBold)},
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color(0XFF37393e),
                    focusedContainerColor = Color(0XFF37393e),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    unfocusedLabelColor = Color.White,
                    focusedLabelColor = Color.White
                ),
                shape = RoundedCornerShape(10.dp)

            )
            Spacer(Modifier.size(10.dp))
            OutlinedTextField(
                modifier = Modifier.height(60.dp),
                value = passwordInput,
                onValueChange = {passwordInput = it},
                label = {Text("Password", fontWeight = FontWeight.SemiBold)},
                visualTransformation = PasswordVisualTransformation(),
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color(0XFF37393e),
                    focusedContainerColor = Color(0XFF37393e),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    unfocusedLabelColor = Color.White,
                    focusedLabelColor = Color.White,
                ),
                shape = RoundedCornerShape(10.dp)

            )
            Spacer(Modifier.size(20.dp))
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Button(
                    modifier = Modifier.width(130.dp).height(60.dp),
                    onClick = {
                        Log.d("MESSAGE",userNameInput)
                        Log.d("MESSAGE", (userNameInput == "Leo").toString())

                        if(userNameInput == "Leo"){
                            Log.d("MESSAGE",userNameInput)
                            navController.navigate("MainAdminScreen/$userNameInput")
                        } else{
                            navController.navigate("MainUserScreen/$userNameInput")
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF1d2024),
                    ),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text("Log In", fontSize = 21.sp, fontWeight = FontWeight.SemiBold)
                }
                Spacer(Modifier.size(20.dp))
                Button(
                    modifier = Modifier.width(130.dp).height(60.dp),
                    onClick = {
                        navController.navigate("SignUpScreen")
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF1d2024)
                    ),
                    shape = RoundedCornerShape(20.dp)

                ) {
                    Text("Sign Up", fontSize = 21.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
fun SignUpScreen(navController: NavController) {
    Column(
        Modifier.fillMaxSize()
            .background(
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color(0xFF0c0e13),
                    Color(0xFF191c20),
                    Color(0xFF1d2024),
                )
            )
        ).padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        var userNameInput by remember { mutableStateOf("") }
        var passwordInput by remember { mutableStateOf("") }
        var isAdminInput by remember { mutableStateOf(false) }

        Column(
            Modifier
                .fillMaxWidth()
                .background(
                    color = Color(0xFF565f71),
                    shape = RoundedCornerShape(20.dp))
                .padding(20.dp)
            ,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Sign Up Screen", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 24.sp)
            Spacer(Modifier.size(10.dp))
            OutlinedTextField(
                value = userNameInput,
                onValueChange = {userNameInput = it},
                label = {Text("Username")},
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color(0XFF37393e),
                    focusedContainerColor = Color(0XFF37393e),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    unfocusedLabelColor = Color.White,
                    focusedLabelColor = Color.White
                ),
                shape = RoundedCornerShape(10.dp)


            )
            Spacer(Modifier.size(10.dp))
            OutlinedTextField(
                value = passwordInput,
                onValueChange = {passwordInput = it},
                label = {Text("Password")},
                visualTransformation = PasswordVisualTransformation(),
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color(0XFF37393e),
                    focusedContainerColor = Color(0XFF37393e),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    unfocusedLabelColor = Color.White,
                    focusedLabelColor = Color.White
                ),
                shape = RoundedCornerShape(10.dp)


            )
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Are you an admin?", color = Color.White)
                Switch(
                    checked = isAdminInput,
                    onCheckedChange = {isAdminInput = it},
                    colors = SwitchDefaults.colors(
                        checkedTrackColor = Color(0XFF37393e),
                    ),
                    thumbContent = {Text(if(isAdminInput) "Y" else "N")}
                )
            }

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Button(
                    modifier = Modifier.width(130.dp).height(60.dp),
                    onClick = {
                        navController.navigate(if(isAdminInput) "MainAdminScreen/${userNameInput}" else "MainUserScreen/${userNameInput}")
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF1d2024)
                    ),
                    shape = RoundedCornerShape(20.dp)

                ) {
                    Text("Sign Up", fontSize = 21.sp, fontWeight = FontWeight.SemiBold)
                }

            }
        }

    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MainUserScreen(navController: NavController, userName: String?, userList: List<User>) {
    Column(
        Modifier.fillMaxSize()
            .background(
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color(0xFF0c0e13),
                    Color(0xFF191c20),
                    Color(0xFF1d2024),
                )
            )
        ).padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .background(
                    color = Color(0xFF565f71),
                    shape = RoundedCornerShape(20.dp))
                .padding(20.dp)
            ,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Welcome $userName",fontWeight = FontWeight.Bold, fontSize = 32.sp, color = Color.White)
            Spacer(Modifier.size(10.dp))
            Text("Please press the button below to confirm your attendance for today (${LocalDate.now()})!", color = Color.White, textAlign = TextAlign.Center, fontSize = 21.sp)
            Spacer(Modifier.size(10.dp))
            Spacer(Modifier.size(10.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {

                Button(
                    modifier = Modifier.width(170.dp).height(100.dp),
                    onClick = {
                        userList.find { it.userName == userName }?.lastAttendance = LocalDate.now().toString()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF1d2024)
                    ),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text("Confirm attendance", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 21.sp, textAlign = TextAlign.Center)
                }
                Spacer(Modifier.size(10.dp))
                Button(
                    modifier = Modifier.width(170.dp).height(100.dp),
                    onClick = {
                        navController.navigate("LoginScreen")
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFa94535)
                    ),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text("Log out", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 21.sp, textAlign = TextAlign.Center)
                }
            }
        }

    }
}


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MainAdminScreen(navController: NavController, userName: String? = "UserName", userList: List<User>) {

    Column(
        Modifier.fillMaxSize()
            .background(
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color(0xFF0c0e13),
                    Color(0xFF191c20),
                    Color(0xFF1d2024),
                )
            )
        ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Welcome admin $userName", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color.White)
        Spacer(Modifier.size(10.dp))
        Text("Attendance records: ", color = Color.White)
        Spacer(Modifier.size(10.dp))
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 80.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Username", fontWeight = FontWeight.SemiBold, color = Color.White)
            Spacer(Modifier.size(10.dp))
            Text("Last attendance", fontWeight = FontWeight.SemiBold, color = Color.White)
        }
        LazyColumn(
            Modifier.fillMaxWidth()
        ) {
            items(userList){ currentUser ->
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 80.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(currentUser.userName, color = Color.White)
                    Spacer(Modifier.size(5.dp))
                    Text(currentUser.lastAttendance,

                        color = if(currentUser.lastAttendance == LocalDate.now().toString()) Color.White else Color.Yellow)
                }
            }
        }
        Button(
            onClick = {
                navController.navigate("LoginScreen")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFa94535)
            ),
            shape = RoundedCornerShape(20.dp)
        ) {
            Text("Log out", color = Color.White)
        }
    }
}