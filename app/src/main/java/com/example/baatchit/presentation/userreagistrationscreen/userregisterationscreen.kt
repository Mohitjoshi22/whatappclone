@file:Suppress("KotlinConstantConditions")

package com.example.baatchit.presentation.userreagistrationscreen

import android.annotation.SuppressLint
import android.app.Activity
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.baatchit.R
import com.example.baatchit.presentation.navigation.routes
import com.example.baatchit.presentation.viewmodel.Authstate
import com.example.baatchit.presentation.viewmodel.Authstate.ideal
import com.example.baatchit.presentation.viewmodel.phoneauthviewmodel

@SuppressLint("ContextCastToActivity")
@Composable
fun userregisterationscreen(
    navController: NavHostController,
    phoneauthviewmodel: phoneauthviewmodel = hiltViewModel()
) {
    val authstate = phoneauthviewmodel.authstate.collectAsState()
    val currentState = authstate.value
    val context = LocalContext.current
    val activity = LocalContext.current as Activity

    var otp by remember { mutableStateOf("") }
    var verificationId by remember { mutableStateOf<String?>(null) }

    var selectedCountry by remember { mutableStateOf("India") }
    var expanded by remember { mutableStateOf(false) }
    var selectedCountryCode by remember { mutableStateOf("+91") }
    var phoneNumber by remember { mutableStateOf("") }

    val countryList = listOf(
        "India" to "+91",
        "United States" to "+1",
        "United Kingdom" to "+44",
        "Canada" to "+1",
        "Australia" to "+61"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
            .padding(32.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(50.dp))

        Text(
            text = "Enter your phone number",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Baatchit will need to verify your phone number.",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Country Selector
        TextButton(onClick = { expanded = true }) {
            Box(modifier = Modifier.width(280.dp)) {
                Text(
                    text = selectedCountry,
                    modifier = Modifier.align(Alignment.Center),
                    fontSize = 18.sp
                )
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = "Dropdown Arrow",
                    modifier = Modifier.align(Alignment.CenterEnd)
                )
            }
        }

        HorizontalDivider(
            modifier = Modifier.padding(horizontal = 66.dp), thickness = 2.dp
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.fillMaxWidth()
        ) {
            countryList.forEach { (country, code) ->
                DropdownMenuItem(
                    text = { Text("$country ($code)") },
                    onClick = {
                        selectedCountry = country
                        selectedCountryCode = code
                        expanded = false
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        when (currentState) {
            Authstate.ideal, Authstate.loading -> {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .border(BorderStroke(1.dp, Color.Gray), RoundedCornerShape(8.dp))
                        .clip(RoundedCornerShape(8.dp)),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .width(100.dp)
                            .fillMaxHeight()
                            .background(Color.Transparent),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(selectedCountryCode, fontSize = 18.sp, color = Color.Black)
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    TextField(
                        value = phoneNumber,
                        onValueChange = { phoneNumber = it },
                        placeholder = { Text("Phone Number") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            disabledContainerColor = Color.Transparent
                        )
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        if (phoneNumber.isNotEmpty()) {
                            val fullPhone = "$selectedCountryCode$phoneNumber"
                            phoneauthviewmodel.sendverificationCode(fullPhone, activity)
                        } else {
                            Toast.makeText(context, "Enter Valid Phone Number", Toast.LENGTH_SHORT).show()
                        }
                    },
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(colorResource(R.color.orange))
                ) {
                    Text("Send OTP")
                }

                if (currentState == Authstate.loading) {
                    Spacer(modifier = Modifier.height(16.dp))
                    CircularProgressIndicator()
                }
            }

            is Authstate.CodeSent -> {
                verificationId = currentState.verificationId

                Spacer(modifier = Modifier.height(32.dp))
                Text("OTP Sent", fontSize = 20.sp, fontWeight = FontWeight.Bold)

                Spacer(modifier = Modifier.height(8.dp))
                TextField(
                    value = otp,
                    onValueChange = { otp = it },
                    placeholder = { Text("Enter OTP") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        disabledContainerColor = Color.Transparent
                    )
                )

                Spacer(modifier = Modifier.height(24.dp))
                Button(
                    onClick = {
                        if (otp.isNotEmpty() && verificationId != null) {
                            phoneauthviewmodel.verifyCode(otp, activity)
                        } else {
                            Toast.makeText(context, "Enter Valid OTP", Toast.LENGTH_SHORT).show()
                        }
                    },
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(colorResource(R.color.orange))
                ) {
                    Text("Verify OTP")
                }

                if (currentState == Authstate.loading) {
                    Spacer(modifier = Modifier.height(16.dp))
                    CircularProgressIndicator()
                }
            }

            is Authstate.Error -> {
                Toast.makeText(context, currentState.message, Toast.LENGTH_SHORT).show()
            }

            is Authstate.Sucess -> {
                phoneauthviewmodel.resetAuthstate()
                navController.navigate(routes.userprofilesetscreen) {
                    popUpTo<routes.userregistrationscreen> {
                        inclusive = true
                    }
                }
            }
        }
    }
}
