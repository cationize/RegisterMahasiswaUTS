package com.example.registerapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.*
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

private val Primary = Color(0xFF4A7C9E)
private val FieldShape = RoundedCornerShape(10.dp)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistrationScreen(
    onRegisterSuccess: (String, String, String, String, String, String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: RegistrationViewModel = viewModel()
) {
    val nim             by viewModel.nim.collectAsState()
    val name            by viewModel.name.collectAsState()
    val phone           by viewModel.phone.collectAsState()
    val gender          by viewModel.gender.collectAsState()
    val kelas           by viewModel.kelas.collectAsState()
    val email           by viewModel.email.collectAsState()
    val password        by viewModel.password.collectAsState()
    val confirmPassword by viewModel.confirmPassword.collectAsState()
    val nimError        by viewModel.nimError.collectAsState()
    val nameError       by viewModel.nameError.collectAsState()
    val phoneError      by viewModel.phoneError.collectAsState()
    val emailError      by viewModel.emailError.collectAsState()
    val passwordError   by viewModel.passwordError.collectAsState()
    val confirmPasswordError by viewModel.confirmPasswordError.collectAsState()
    val canSubmit       by viewModel.canSubmit.collectAsState()

    var nimFocused    by remember { mutableStateOf(false) }
    var nameFocused   by remember { mutableStateOf(false) }
    var phoneFocused  by remember { mutableStateOf(false) }
    var passVisible   by remember { mutableStateOf(false) }
    var confVisible   by remember { mutableStateOf(false) }
    var kelasExpanded by remember { mutableStateOf(false) }

    val kelasOptions = listOf("RKS 2A", "RKS 2B", "RKS 2C")

    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = Primary,
        unfocusedBorderColor = Color(0xFFDDDDDD),
        focusedLabelColor = Primary,
        cursorColor = Primary
    )

    Column(modifier = modifier.fillMaxSize()) {

        // Header
        Surface(color = Primary, modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(horizontal = 20.dp, vertical = 16.dp)) {
                Text("Form Registrasi", color = Color.White, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text("Politeknik Negeri Cilacap", color = Color.White.copy(alpha = 0.75f), style = MaterialTheme.typography.bodySmall)
            }
        }

        // Scrollable fields
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                OutlinedTextField(
                    value = nim, onValueChange = { viewModel.updateNim(it) },
                    label = { Text("NIM") },
                    placeholder = { if (nimFocused) Text("Contoh: 220102030") },
                    isError = nimError != null,
                    supportingText = { nimError?.let { Text(it) } },
                    modifier = Modifier.fillMaxWidth().onFocusChanged { nimFocused = it.isFocused },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true, shape = FieldShape, colors = fieldColors
                )
            }
            item {
                OutlinedTextField(
                    value = name, onValueChange = { viewModel.updateName(it) },
                    label = { Text("Nama Lengkap") },
                    placeholder = { if (nameFocused) Text("Contoh: Budi Santoso") },
                    isError = nameError != null,
                    supportingText = { nameError?.let { Text(it) } },
                    modifier = Modifier.fillMaxWidth().onFocusChanged { nameFocused = it.isFocused },
                    singleLine = true, shape = FieldShape, colors = fieldColors
                )
            }
            item {
                Text("Jenis Kelamin", style = MaterialTheme.typography.labelMedium, color = Color.Gray)
                Row(Modifier.selectableGroup()) {
                    listOf("Laki-laki", "Perempuan").forEach { opt ->
                        Row(
                            Modifier
                                .selectable(selected = opt == gender, onClick = { viewModel.updateGender(opt) }, role = Role.RadioButton)
                                .padding(end = 16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(selected = opt == gender, onClick = null,
                                colors = RadioButtonDefaults.colors(selectedColor = Primary))
                            Text(opt, modifier = Modifier.padding(start = 4.dp), style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
            item {
                ExposedDropdownMenuBox(expanded = kelasExpanded, onExpandedChange = { kelasExpanded = !kelasExpanded }) {
                    OutlinedTextField(
                        value = kelas, onValueChange = {}, readOnly = true,
                        label = { Text("Kelas") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = kelasExpanded) },
                        modifier = Modifier.menuAnchor().fillMaxWidth(),
                        shape = FieldShape, colors = fieldColors
                    )
                    ExposedDropdownMenu(expanded = kelasExpanded, onDismissRequest = { kelasExpanded = false }) {
                        kelasOptions.forEach { opt ->
                            DropdownMenuItem(text = { Text(opt) }, onClick = { viewModel.updateKelas(opt); kelasExpanded = false })
                        }
                    }
                }
            }
            item {
                OutlinedTextField(
                    value = phone, onValueChange = { viewModel.updatePhone(it) },
                    label = { Text("Nomor Telepon") },
                    placeholder = { if (phoneFocused) Text("Contoh: 081234567890") },
                    isError = phoneError != null,
                    supportingText = { phoneError?.let { Text(it) } },
                    modifier = Modifier.fillMaxWidth().onFocusChanged { phoneFocused = it.isFocused },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    singleLine = true, shape = FieldShape, colors = fieldColors
                )
            }
            item {
                OutlinedTextField(
                    value = email, onValueChange = { viewModel.updateEmail(it) },
                    label = { Text("Email") },
                    isError = emailError != null,
                    supportingText = { emailError?.let { Text(it) } },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    singleLine = true, shape = FieldShape, colors = fieldColors
                )
            }
            item {
                OutlinedTextField(
                    value = password, onValueChange = { viewModel.updatePassword(it) },
                    label = { Text("Password") },
                    isError = passwordError != null,
                    supportingText = { passwordError?.let { Text(it) } },
                    modifier = Modifier.fillMaxWidth(),
                    visualTransformation = if (passVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        IconButton(onClick = { passVisible = !passVisible }) {
                            Icon(if (passVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff, null, tint = Color.Gray)
                        }
                    },
                    shape = FieldShape, colors = fieldColors
                )
            }
            item {
                OutlinedTextField(
                    value = confirmPassword, onValueChange = { viewModel.updateConfirmPassword(it) },
                    label = { Text("Konfirmasi Password") },
                    isError = confirmPasswordError != null,
                    supportingText = { confirmPasswordError?.let { Text(it) } },
                    modifier = Modifier.fillMaxWidth(),
                    visualTransformation = if (confVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        IconButton(onClick = { confVisible = !confVisible }) {
                            Icon(if (confVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff, null, tint = Color.Gray)
                        }
                    },
                    shape = FieldShape, colors = fieldColors
                )
            }
        }

        // Tombol selalu terlihat di bawah
        HorizontalDivider()
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = { viewModel.resetForm() },
                modifier = Modifier.weight(1f),
                shape = FieldShape
            ) { Text("Cancel") }

            Button(
                onClick = { if (canSubmit) onRegisterSuccess(nim, name, gender, kelas, phone, email) },
                modifier = Modifier.weight(1f),
                enabled = canSubmit,
                shape = FieldShape,
                colors = ButtonDefaults.buttonColors(containerColor = Primary)
            ) { Text("Register") }
        }
    }
}