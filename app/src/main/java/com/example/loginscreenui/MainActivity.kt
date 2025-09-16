package com.example.loginscreenui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.loginscreenui.ui.theme.LoginScreenUITheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoginScreenUITheme {
                Scaffold { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        LoginUser()
                    }
                }
            }
        }
    }
}

@Composable
fun LoginUser(modifier: Modifier = Modifier) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showResult by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(bottom = 160.dp, top = 200.dp, start = 40.dp, end = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.login),
            style = MaterialTheme.typography.displaySmall
        )
        Spacer(modifier = Modifier.height(30.dp))

        TextField(
            value = username,
            onValueChange = { username = it },
            modifier = modifier.fillMaxWidth(),
            label = { Text(stringResource(R.string.first_name)) },
            singleLine = true
        )
        Spacer(modifier = Modifier.height(20.dp))

        TextField(
            value = password,
            onValueChange = { password = it },
            modifier = modifier.fillMaxWidth(),
            label = { Text(stringResource(R.string.password)) },
            singleLine = true
        )
        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = { showResult = true }) {
            Text("Login")
        }

        if (showResult) {
            Spacer(modifier = Modifier.height(20.dp))
            Text("Username: $username")
            Text("Password: $password")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LoginScreenUITheme {
        LoginUser()
    }
}
