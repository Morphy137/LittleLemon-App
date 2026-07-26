package com.example.littlelemon.composables

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.littlelemon.HomeDestination
import com.example.littlelemon.OnboardingDestination
import com.example.littlelemon.R
import com.example.littlelemon.UserPreferences
import com.example.littlelemon.ui.theme.LittleLemonTheme

private val LittleLemonGreen = Color(0xFF495E57)
private val LittleLemonYellow = Color(0xFFF4CE14)
private val OnboardingText = Color(0xFF1C1B1F)

@Composable
fun Onboarding(navController: NavHostController, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val preferences = remember {
        context.getSharedPreferences(UserPreferences.FILE_NAME, 0)
    }
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var registrationMessage by remember { mutableStateOf("") }
    var registrationFailed by remember { mutableStateOf(false) }
    val textFieldColors = OutlinedTextFieldDefaults.colors(
        focusedTextColor = OnboardingText,
        unfocusedTextColor = OnboardingText,
        focusedContainerColor = Color.White,
        unfocusedContainerColor = Color.White,
        cursorColor = LittleLemonGreen,
        focusedBorderColor = LittleLemonGreen,
        unfocusedBorderColor = OnboardingText,
        focusedLabelColor = LittleLemonGreen,
        unfocusedLabelColor = OnboardingText
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .verticalScroll(rememberScrollState())
    ) {
        Image(
            painter = painterResource(R.drawable.logo),
            contentDescription = "Little Lemon logo",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .height(96.dp)
                .padding(horizontal = 48.dp, vertical = 20.dp)
        )

        Text(
            text = "Let's get to know you",
            color = Color.White,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .background(LittleLemonGreen)
                .padding(horizontal = 24.dp, vertical = 36.dp)
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(24.dp)
        ) {
            Text(
                text = "Personal information",
                color = OnboardingText,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold
            )

            OutlinedTextField(
                value = firstName,
                onValueChange = { firstName = it },
                label = { Text("First name") },
                colors = textFieldColors,
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = lastName,
                onValueChange = { lastName = it },
                label = { Text("Last name") },
                colors = textFieldColors,
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email address") },
                colors = textFieldColors,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            if (registrationMessage.isNotEmpty()) {
                Text(
                    text = registrationMessage,
                    color = if (registrationFailed) Color(0xFFB3261E) else LittleLemonGreen,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    if (firstName.isBlank() || lastName.isBlank() || email.isBlank()) {
                        registrationFailed = true
                        registrationMessage = "Registration unsuccessful. Please enter all data."
                    } else {
                        preferences.edit()
                            .putString(UserPreferences.FIRST_NAME, firstName.trim())
                            .putString(UserPreferences.LAST_NAME, lastName.trim())
                            .putString(UserPreferences.EMAIL, email.trim())
                            .apply()
                        registrationFailed = false
                        registrationMessage = "Registration successful!"
                        Toast.makeText(context, registrationMessage, Toast.LENGTH_SHORT).show()
                        navController.navigate(HomeDestination.route) {
                            popUpTo(OnboardingDestination.route) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = LittleLemonYellow,
                    contentColor = Color(0xFF333333)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Text("Register", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 800)
@Composable
private fun OnboardingPreview() {
    LittleLemonTheme(dynamicColor = false) {
        Onboarding(navController = rememberNavController())
    }
}
