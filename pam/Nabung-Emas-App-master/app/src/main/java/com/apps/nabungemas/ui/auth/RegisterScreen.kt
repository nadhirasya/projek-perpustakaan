// RegisterScreen.kt
package com.apps.nabungemas.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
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
import androidx.compose.ui.text.style.TextAlign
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
fun RegisterScreen(navController: NavController) {
    var namaLengkap by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var nomorHp by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var konfirmasiPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var konfirmasiPasswordVisible by remember { mutableStateOf(false) }
    var setujuSyarat by remember { mutableStateOf(false) }

    val isFormValid = namaLengkap.isNotBlank()
        && email.isNotBlank()
        && nomorHp.isNotBlank()
        && password.length >= 8
        && password == konfirmasiPassword
        && setujuSyarat

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "NabungEmas",
                        color = Yellow500,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Kembali",
                            tint = Color(0xFF1A1A1A)
                        )
                    }
                },
                backgroundColor = Color.White,
                elevation = 0.dp
            )
        },
        backgroundColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Icon lingkaran kuning dengan ic_saving_gold di tengah
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .background(color = Yellow500, shape = RoundedCornerShape(36.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_saving_gold),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(40.dp)
                )
            }

            Text(
                text = "Buat Akun Baru",
                style = MaterialTheme.typography.h5.copy(fontWeight = FontWeight.Bold),
                color = Color(0xFF1A1A1A),
                modifier = Modifier.padding(top = 16.dp)
            )
            Text(
                text = "Mulai perjalanan investasi emas Anda dengan mudah dan aman.",
                style = MaterialTheme.typography.body2,
                color = Grey500,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp, bottom = 24.dp)
            )

            // Field Nama Lengkap
            RegisterInputField(
                label = "Nama Lengkap",
                value = namaLengkap,
                onValueChange = { namaLengkap = it },
                placeholder = "Masukkan nama lengkap"
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Field Email
            RegisterInputField(
                label = "Email",
                value = email,
                onValueChange = { email = it },
                placeholder = "contoh@email.com",
                keyboardType = KeyboardType.Email
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Field Nomor HP
            RegisterInputField(
                label = "Nomor HP",
                value = nomorHp,
                onValueChange = { nomorHp = it },
                placeholder = "0812xxxxxxxx",
                keyboardType = KeyboardType.Phone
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
                placeholder = { Text("Min. 8 karakter", color = Grey500) },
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
            Spacer(modifier = Modifier.height(16.dp))

            // Field Konfirmasi Kata Sandi
            Text(
                text = "Konfirmasi Kata Sandi",
                style = MaterialTheme.typography.body2.copy(fontWeight = FontWeight.Medium),
                color = Color(0xFF1A1A1A),
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = konfirmasiPassword,
                onValueChange = { konfirmasiPassword = it },
                placeholder = { Text("Ulangi kata sandi", color = Grey500) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 6.dp),
                shape = RoundedCornerShape(10.dp),
                isError = konfirmasiPassword.isNotEmpty() && password != konfirmasiPassword,
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    backgroundColor = Color.White,
                    focusedBorderColor = Yellow500,
                    unfocusedBorderColor = Grey200
                ),
                singleLine = true,
                visualTransformation = if (konfirmasiPasswordVisible) VisualTransformation.None
                else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                trailingIcon = {
                    TextButton(
                        onClick = { konfirmasiPasswordVisible = !konfirmasiPasswordVisible },
                        contentPadding = PaddingValues(horizontal = 8.dp)
                    ) {
                        Text(
                            text = if (konfirmasiPasswordVisible) "Semb." else "Lihat",
                            style = MaterialTheme.typography.caption,
                            color = Grey500
                        )
                    }
                }
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Checkbox Syarat & Ketentuan
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = setujuSyarat,
                    onCheckedChange = { setujuSyarat = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = Yellow500,
                        uncheckedColor = Grey500
                    )
                )
                Text(
                    text = buildAnnotatedString {
                        append("Saya menyetujui ")
                        withStyle(style = SpanStyle(color = Yellow700, fontWeight = FontWeight.Bold)) {
                            append("Syarat & Ketentuan")
                        }
                        append(" serta Kebijakan Privasi yang berlaku.")
                    },
                    style = MaterialTheme.typography.caption,
                    color = Color(0xFF1A1A1A)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Tombol Daftar Sekarang
            Button(
                onClick = {
                    navController.navigate(NavItem.Login.route) {
                        popUpTo(NavItem.Register.route) { inclusive = true }
                    }
                },
                enabled = isFormValid,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Yellow500,
                    contentColor = Color.White,
                    disabledBackgroundColor = Yellow500.copy(alpha = 0.4f),
                    disabledContentColor = Color.White
                )
            ) {
                Text(text = "Daftar Sekarang", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Divider(modifier = Modifier.weight(1f), color = Grey200)
                Text(
                    text = "  Atau daftar dengan  ",
                    style = MaterialTheme.typography.caption,
                    color = Grey500
                )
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
                Text(text = "Google", fontWeight = FontWeight.Medium)
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = buildAnnotatedString {
                    append("Sudah punya akun? ")
                    withStyle(style = SpanStyle(color = Yellow700, fontWeight = FontWeight.Bold)) {
                        append("Masuk di sini")
                    }
                },
                style = MaterialTheme.typography.body2,
                modifier = Modifier.clickable { navController.navigateUp() }
            )

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
private fun RegisterInputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    Text(
        text = label,
        style = MaterialTheme.typography.body2.copy(fontWeight = FontWeight.Medium),
        color = Color(0xFF1A1A1A),
        modifier = Modifier.fillMaxWidth()
    )
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder, color = Grey500) },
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
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType)
    )
}

@Preview(showBackground = true)
@Composable
fun RegisterScreenPreview() {   // ← nama unik, bukan "RegisterPreview"
    MyApplicationTheme(darkTheme = false) {
        RegisterScreen(navController = rememberNavController())
    }
}
