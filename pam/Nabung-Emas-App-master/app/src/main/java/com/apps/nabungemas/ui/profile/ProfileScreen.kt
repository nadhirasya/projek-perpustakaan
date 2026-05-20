// ProfileScreen.kt
package com.apps.nabungemas.ui.profile

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.apps.nabungemas.R
import com.apps.nabungemas.ui.navigation.NavItem
import com.apps.nabungemas.ui.theme.*

// ── Data class sederhana untuk state profil ──────────────────────────────────
data class ProfileData(
    val namaLengkap: String = "Nama Pengguna",
    val email: String = "pengguna@email.com",
    val nomorHp: String = "08123456789",
    val fotoUri: Uri? = null
)

@Composable
fun ProfileScreen(navController: NavController) {
    // State utama profil
    var profileData by remember {
        mutableStateOf(ProfileData())
    }
    var isEditMode by remember { mutableStateOf(false) }

    // State form edit (temporary sebelum disimpan)
    var editNama by remember { mutableStateOf(profileData.namaLengkap) }
    var editEmail by remember { mutableStateOf(profileData.email) }
    var editNomorHp by remember { mutableStateOf(profileData.nomorHp) }
    var editFotoUri by remember { mutableStateOf(profileData.fotoUri) }

    // State ubah password
    var showPasswordDialog by remember { mutableStateOf(false) }

    // Launcher untuk pilih foto dari galeri
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) editFotoUri = uri
    }

    // Dialog Ubah Password
    if (showPasswordDialog) {
        UbahPasswordDialog(onDismiss = { showPasswordDialog = false })
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (isEditMode) "Edit Profil" else "Profil",
                        color = Color.White,
                        style = MaterialTheme.typography.h6
                    )
                },
                navigationIcon = {
                    if (isEditMode) {
                        IconButton(onClick = {
                            // Batalkan edit, kembalikan data lama
                            editNama = profileData.namaLengkap
                            editEmail = profileData.email
                            editNomorHp = profileData.nomorHp
                            editFotoUri = profileData.fotoUri
                            isEditMode = false
                        }) {
                            Icon(
                                imageVector = Icons.Filled.ArrowBack,
                                contentDescription = "Batal",
                                tint = Color.White
                            )
                        }
                    }
                },
                actions = {
                    if (!isEditMode) {
                        IconButton(onClick = { isEditMode = true }) {
                            Icon(
                                imageVector = Icons.Filled.Edit,
                                contentDescription = "Edit Profil",
                                tint = Color.White
                            )
                        }
                    }
                },
                backgroundColor = Yellow500,
                elevation = 0.dp
            )
        },
        backgroundColor = Grey100
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // ── Header foto profil ────────────────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Yellow500)
                    .padding(bottom = 32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Spacer(modifier = Modifier.height(16.dp))

                    // Avatar
                    Box(
                        modifier = Modifier.size(100.dp),
                        contentAlignment = Alignment.BottomEnd
                    ) {
                        if (editFotoUri != null) {
                            AsyncImage(
                                model = ImageRequest.Builder(LocalContext.current)
                                    .data(editFotoUri)
                                    .crossfade(true)
                                    .build(),
                                contentDescription = "Foto Profil",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(100.dp)
                                    .clip(CircleShape)
                                    .border(3.dp, Color.White, CircleShape)
                            )
                        } else {
                            // Placeholder avatar
                            Box(
                                modifier = Modifier
                                    .size(100.dp)
                                    .clip(CircleShape)
                                    .background(Yellow700)
                                    .border(3.dp, Color.White, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = profileData.namaLengkap
                                        .split(" ")
                                        .take(2)
                                        .joinToString("") { it.first().uppercase() },
                                    fontSize = 32.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }

                        // Tombol kamera (muncul saat edit mode)
                        if (isEditMode) {
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(CircleShape)
                                    .background(Color.White)
                                    .clickable { photoPickerLauncher.launch("image/*") },
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    painter = painterResource(id = R.drawable.ic_add),
                                    contentDescription = "Ganti Foto",
                                    tint = Yellow700,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }

                    // Nama di bawah avatar (tampil mode view)
                    if (!isEditMode) {
                        Text(
                            text = profileData.namaLengkap,
                            style = MaterialTheme.typography.h6.copy(fontWeight = FontWeight.Bold),
                            color = Color.White,
                            modifier = Modifier.padding(top = 12.dp)
                        )
                        Text(
                            text = profileData.email,
                            style = MaterialTheme.typography.body2,
                            color = Color.White.copy(alpha = 0.85f),
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ── Card informasi / form edit ────────────────────────────────────
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(12.dp),
                elevation = 4.dp
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (isEditMode) "Edit Informasi" else "Informasi Akun",
                        style = MaterialTheme.typography.h6.copy(fontWeight = FontWeight.Bold),
                        color = Color(0xFF1A1A1A)
                    )
                    Divider(
                        modifier = Modifier.padding(vertical = 12.dp),
                        color = Grey200
                    )

                    if (isEditMode) {
                        // ── Mode Edit ─────────────────────────────────────────
                        ProfileEditField(
                            label = "Nama Lengkap",
                            value = editNama,
                            onValueChange = { editNama = it },
                            placeholder = "Masukkan nama lengkap"
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        ProfileEditField(
                            label = "Email",
                            value = editEmail,
                            onValueChange = { editEmail = it },
                            placeholder = "Masukkan email",
                            keyboardType = KeyboardType.Email
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        ProfileEditField(
                            label = "Nomor HP",
                            value = editNomorHp,
                            onValueChange = { editNomorHp = it },
                            placeholder = "Masukkan nomor HP",
                            keyboardType = KeyboardType.Phone
                        )
                        Spacer(modifier = Modifier.height(24.dp))

                        // Tombol Simpan
                        Button(
                            onClick = {
                                profileData = profileData.copy(
                                    namaLengkap = editNama,
                                    email = editEmail,
                                    nomorHp = editNomorHp,
                                    fotoUri = editFotoUri
                                )
                                isEditMode = false
                            },
                            enabled = editNama.isNotBlank() && editEmail.isNotBlank(),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(
                                backgroundColor = Yellow500,
                                contentColor = Color.White,
                                disabledBackgroundColor = Yellow500.copy(alpha = 0.4f)
                            )
                        ) {
                            Text(
                                text = "Simpan Perubahan",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                        }
                    } else {
                        // ── Mode View ─────────────────────────────────────────
                        ProfileInfoRow(label = "Nama Lengkap", value = profileData.namaLengkap)
                        Divider(modifier = Modifier.padding(vertical = 10.dp), color = Grey200)
                        ProfileInfoRow(label = "Email", value = profileData.email)
                        Divider(modifier = Modifier.padding(vertical = 10.dp), color = Grey200)
                        ProfileInfoRow(label = "Nomor HP", value = profileData.nomorHp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ── Card Keamanan ─────────────────────────────────────────────────
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(12.dp),
                elevation = 4.dp
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Keamanan",
                        style = MaterialTheme.typography.h6.copy(fontWeight = FontWeight.Bold),
                        color = Color(0xFF1A1A1A)
                    )
                    Divider(
                        modifier = Modifier.padding(vertical = 12.dp),
                        color = Grey200
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showPasswordDialog = true }
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_saving_gold),
                            contentDescription = null,
                            tint = Yellow700,
                            modifier = Modifier.size(24.dp)
                        )
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(start = 12.dp)
                        ) {
                            Text(
                                text = "Ubah Kata Sandi",
                                style = MaterialTheme.typography.body1.copy(
                                    fontWeight = FontWeight.Medium
                                ),
                                color = Color(0xFF1A1A1A)
                            )
                            Text(
                                text = "Perbarui kata sandi akun Anda",
                                style = MaterialTheme.typography.caption,
                                color = Grey500
                            )
                        }
                        Icon(
                            painter = painterResource(id = R.drawable.ic_add),
                            contentDescription = null,
                            tint = Grey500,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ── Tombol Keluar ─────────────────────────────────────────────────
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(12.dp),
                elevation = 4.dp
            ) {
                TextButton(
                    onClick = {
                        navController.navigate(NavItem.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                ) {
                    Text(
                        text = "Keluar",
                        color = Red500,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

// ── Komponen baris info (mode view) ──────────────────────────────────────────
@Composable
private fun ProfileInfoRow(label: String, value: String) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.caption,
            color = Grey500
        )
        Text(
            text = value,
            style = MaterialTheme.typography.body1.copy(fontWeight = FontWeight.Medium),
            color = Color(0xFF1A1A1A),
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

// ── Komponen field edit ───────────────────────────────────────────────────────
@Composable
private fun ProfileEditField(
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

// ── Dialog Ubah Password ──────────────────────────────────────────────────────
@Composable
private fun UbahPasswordDialog(onDismiss: () -> Unit) {
    var passwordLama by remember { mutableStateOf("") }
    var passwordBaru by remember { mutableStateOf("") }
    var konfirmasiPasswordBaru by remember { mutableStateOf("") }
    var passwordLamaVisible by remember { mutableStateOf(false) }
    var passwordBaruVisible by remember { mutableStateOf(false) }

    val isValid = passwordLama.isNotBlank()
        && passwordBaru.length >= 8
        && passwordBaru == konfirmasiPasswordBaru

    AlertDialog(
        onDismissRequest = onDismiss,
        backgroundColor = Color.White,
        shape = RoundedCornerShape(12.dp),
        title = {
            Text(
                text = "Ubah Kata Sandi",
                style = MaterialTheme.typography.h6.copy(fontWeight = FontWeight.Bold)
            )
        },
        text = {
            Column {
                // Kata sandi lama
                Text(
                    text = "Kata Sandi Lama",
                    style = MaterialTheme.typography.body2.copy(fontWeight = FontWeight.Medium),
                    color = Color(0xFF1A1A1A)
                )
                OutlinedTextField(
                    value = passwordLama,
                    onValueChange = { passwordLama = it },
                    placeholder = { Text("Masukkan kata sandi lama", color = Grey500) },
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
                    visualTransformation = if (passwordLamaVisible) VisualTransformation.None
                    else PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    trailingIcon = {
                        TextButton(
                            onClick = { passwordLamaVisible = !passwordLamaVisible },
                            contentPadding = PaddingValues(horizontal = 8.dp)
                        ) {
                            Text(
                                text = if (passwordLamaVisible) "Semb." else "Lihat",
                                style = MaterialTheme.typography.caption,
                                color = Grey500
                            )
                        }
                    }
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Kata sandi baru
                Text(
                    text = "Kata Sandi Baru",
                    style = MaterialTheme.typography.body2.copy(fontWeight = FontWeight.Medium),
                    color = Color(0xFF1A1A1A)
                )
                OutlinedTextField(
                    value = passwordBaru,
                    onValueChange = { passwordBaru = it },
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
                    visualTransformation = if (passwordBaruVisible) VisualTransformation.None
                    else PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    trailingIcon = {
                        TextButton(
                            onClick = { passwordBaruVisible = !passwordBaruVisible },
                            contentPadding = PaddingValues(horizontal = 8.dp)
                        ) {
                            Text(
                                text = if (passwordBaruVisible) "Semb." else "Lihat",
                                style = MaterialTheme.typography.caption,
                                color = Grey500
                            )
                        }
                    }
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Konfirmasi kata sandi baru
                Text(
                    text = "Konfirmasi Kata Sandi Baru",
                    style = MaterialTheme.typography.body2.copy(fontWeight = FontWeight.Medium),
                    color = Color(0xFF1A1A1A)
                )
                OutlinedTextField(
                    value = konfirmasiPasswordBaru,
                    onValueChange = { konfirmasiPasswordBaru = it },
                    placeholder = { Text("Ulangi kata sandi baru", color = Grey500) },
                    isError = konfirmasiPasswordBaru.isNotEmpty() && passwordBaru != konfirmasiPasswordBaru,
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
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
                )

                if (konfirmasiPasswordBaru.isNotEmpty() && passwordBaru != konfirmasiPasswordBaru) {
                    Text(
                        text = "Kata sandi tidak cocok",
                        style = MaterialTheme.typography.caption,
                        color = Red500,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss, // TODO: implementasi simpan password
                enabled = isValid,
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Yellow500,
                    contentColor = Color.White,
                    disabledBackgroundColor = Yellow500.copy(alpha = 0.4f)
                )
            ) {
                Text(text = "Simpan", fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(text = "Batal", color = Grey700)
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    MyApplicationTheme(darkTheme = false) {
        ProfileScreen(navController = rememberNavController())
    }
}
