package com.apps.nabungemas.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.apps.nabungemas.R
import com.apps.nabungemas.ui.navigation.NavItem
import com.apps.nabungemas.ui.theme.*

@Composable
fun LoginScreen(navController: NavController) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(48.dp))

        // Logo & App Name
        Icon(
            painter = painterResource(id = R.drawable.ic_saving_gold),
            contentDescription = "Logo NabungEmas",
            modifier = Modifier.size(72.dp),
            tint = Color.Unspecified
        )
        Text(
            text = "NabungEmas",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Yellow500,
            modifier = Modifier.padding(top = 8.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Selamat Datang",
            style = MaterialTheme.typography.h5.copy(fontWeight = FontWeight.Bold),
            color = Color(0xFF1A1A1A),
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            text = "Silakan masuk ke akun Nabung Emas Anda.",
            style = MaterialTheme.typography.body2,
            color = Grey500,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Field Email
        Text(
            text = "Email atau Nomor HP",
            style = MaterialTheme.typography.body2.copy(fontWeight = FontWeight.Medium),
            color = Color(0xFF1A1A1A),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            placeholder = { Text("Contoh: name@email.com", color = Grey500) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 6.dp),
            shape = RoundedCornerShape(10.dp),
            colors = TextFieldDefaults.outlinedTextFieldColors(
                backgroundColor = Color.White,
                focusedBorderColor = Yellow500,
                unfocusedBorderColor = Grey200
            ),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Field Kata Sandi
        Text(
            text = "Kata Sandi",
            style = MaterialTheme.typography.body2.copy(fontWeight = FontWeight.Medium),
            color = Color(0xFF1A1A1A),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            placeholder = { Text("Masukkan kata sandi", color = Grey500) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 6.dp),
            shape = RoundedCornerShape(10.dp),
            colors = TextFieldDefaults.outlinedTextFieldColors(
                backgroundColor = Color.White,
                focusedBorderColor = Yellow500,
                unfocusedBorderColor = Grey200
            ),
            singleLine = true,
            visualTransformation = if (passwordVisible) VisualTransformation.None
            else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            trailingIcon = {
                // Gunakan teks "👁" sebagai toggle, tidak butuh icons-extended
                TextButton(
                    onClick = { passwordVisible = !passwordVisible },
                    contentPadding = PaddingValues(horizontal = 8.dp)
                ) {
                    Text(
                        text = if (passwordVisible) "Semb." else "Lihat",
                        style = MaterialTheme.typography.caption,
                        color = Grey500
                    )
                }
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Tombol Masuk
        Button(
            onClick = {
                navController.navigate(NavItem.Home.route) {
                    popUpTo(NavItem.Login.route) { inclusive = true }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
                backgroundColor = Yellow500,
                contentColor = Color.White
            )
        ) {
            Text(text = "Masuk", fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }

        Text(
            text = "Lupa Kata Sandi?",
            style = MaterialTheme.typography.body2.copy(fontWeight = FontWeight.Medium),
            color = Color(0xFF1A1A1A),
            modifier = Modifier
                .padding(top = 16.dp)
                .clickable { }
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Divider(modifier = Modifier.weight(1f), color = Grey200)
            Text(text = "  atau  ", style = MaterialTheme.typography.caption, color = Grey500)
            Divider(modifier = Modifier.weight(1f), color = Grey200)
        }

        OutlinedButton(
            onClick = { },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                backgroundColor = Color.White,
                contentColor = Color(0xFF1A1A1A)
            )
        ) {
            Text(text = "G  ", fontWeight = FontWeight.Bold, color = Color(0xFF4285F4))
            Text(text = "Masuk dengan Google", fontWeight = FontWeight.Medium)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = buildAnnotatedString {
                append("Belum punya akun? ")
                withStyle(style = SpanStyle(color = Yellow700, fontWeight = FontWeight.Bold)) {
                    append("Daftar di sini")
                }
            },
            style = MaterialTheme.typography.body2,
            modifier = Modifier.clickable {
                navController.navigate(NavItem.Register.route)
            }
        )

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {   // ← nama Preview dibuat unik
    MyApplicationTheme(darkTheme = false) {
        LoginScreen(navController = rememberNavController())
    }
}
