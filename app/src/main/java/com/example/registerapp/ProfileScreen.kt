package com.example.registerapp

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.launch
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.core.graphics.drawable.toBitmap

private val Primary = Color(0xFF4A7C9E)
private val BtnShape = RoundedCornerShape(14.dp)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    nim: String,
    nama: String,
    gender: String,
    kelas: String,
    phone: String,
    email: String,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var imageBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var showDialog by remember { mutableStateOf(false) }

    // Launcher kamera
    val cameraLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap -> if (bitmap != null) imageBitmap = bitmap }

    // Launcher galeri (buka picker)
    val galleryLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let {
            val drawable = context.contentResolver.openInputStream(it)?.use { stream ->
                android.graphics.drawable.Drawable.createFromStream(stream, uri.toString())
            }
            imageBitmap = drawable?.toBitmap()
        }
    }

    // Launcher izin kamera
    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) cameraLauncher.launch()
        else Toast.makeText(context, "Izin kamera diperlukan", Toast.LENGTH_SHORT).show()
    }

    // Launcher izin galeri
    val galleryPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) galleryLauncher.launch("image/*")
        else Toast.makeText(context, "Izin penyimpanan diperlukan", Toast.LENGTH_SHORT).show()
    }

    // Fungsi buka galeri dengan cek izin
    fun openGallery() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            // Android 13+ gunakan READ_MEDIA_IMAGES
            val granted = ContextCompat.checkSelfPermission(context, Manifest.permission.READ_MEDIA_IMAGES)
            if (granted == PackageManager.PERMISSION_GRANTED) galleryLauncher.launch("image/*")
            else galleryPermissionLauncher.launch(Manifest.permission.READ_MEDIA_IMAGES)
        } else {
            // Android 12 ke bawah gunakan READ_EXTERNAL_STORAGE
            val granted = ContextCompat.checkSelfPermission(context, Manifest.permission.READ_EXTERNAL_STORAGE)
            if (granted == PackageManager.PERMISSION_GRANTED) galleryLauncher.launch("image/*")
            else galleryPermissionLauncher.launch(Manifest.permission.READ_EXTERNAL_STORAGE)
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            shape = RoundedCornerShape(20.dp),
            containerColor = Color.White,
            title = {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    Box(
                        modifier = Modifier.size(56.dp).clip(CircleShape).background(Color(0xFFE8EEF5)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.CameraAlt, contentDescription = null, tint = Primary, modifier = Modifier.size(28.dp))
                    }
                    Spacer(Modifier.height(12.dp))
                    Text("Foto Profil", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF1A1C1E))
                    Text("Pilih sumber foto", fontSize = 13.sp, color = Color.Gray)
                }
            },
            text = {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Tombol Kamera
                    Surface(
                        modifier = Modifier.weight(1f).clickable {
                            showDialog = false
                            val granted = ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA)
                            if (granted == PackageManager.PERMISSION_GRANTED) cameraLauncher.launch()
                            else cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                        },
                        shape = RoundedCornerShape(14.dp),
                        color = Color(0xFFE8EEF5)
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier.size(44.dp).clip(CircleShape).background(Primary),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.CameraAlt, contentDescription = null, tint = Color.White, modifier = Modifier.size(22.dp))
                            }
                            Text("Kamera", fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = Primary)
                        }
                    }
                    // Tombol Galeri
                    Surface(
                        modifier = Modifier.weight(1f).clickable {
                            showDialog = false
                            openGallery()
                        },
                        shape = RoundedCornerShape(14.dp),
                        color = Color(0xFFE8EEF5)
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier.size(44.dp).clip(CircleShape).background(Primary),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Image, contentDescription = null, tint = Color.White, modifier = Modifier.size(22.dp))
                            }
                            Text("Galeri", fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = Primary)
                        }
                    }
                }
            },
            confirmButton = {},
            dismissButton = {
                TextButton(onClick = { showDialog = false }, modifier = Modifier.fillMaxWidth()) {
                    Text("Batal", color = Color.Gray, fontSize = 14.sp)
                }
            }
        )
    }

    Column(modifier = Modifier.fillMaxSize()) {

        // Header
        Surface(color = Primary, modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(horizontal = 20.dp, vertical = 16.dp)) {
                Text("Profil Mahasiswa", color = Color.White, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text("Politeknik Negeri Cilacap", color = Color.White.copy(alpha = 0.75f), style = MaterialTheme.typography.bodySmall)
            }
        }

        // Konten scroll
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .background(Color(0xFFF7F8FA)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(32.dp))

            // Foto Profil
            Box(
                modifier = Modifier.size(120.dp).clickable { showDialog = true },
                contentAlignment = Alignment.BottomEnd
            ) {
                Box(
                    modifier = Modifier.fillMaxSize().clip(CircleShape)
                        .background(Color(0xFFD0DFF0)).border(3.dp, Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    if (imageBitmap != null) {
                        Image(bitmap = imageBitmap!!.asImageBitmap(), contentDescription = null,
                            modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                    } else {
                        Icon(Icons.Default.Person, contentDescription = null,
                            modifier = Modifier.size(72.dp), tint = Primary)
                    }
                }
                Surface(
                    modifier = Modifier.size(34.dp).offset(x = (-2).dp, y = (-2).dp),
                    shape = CircleShape, color = Primary, border = BorderStroke(2.dp, Color.White)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.CameraAlt, contentDescription = null,
                            tint = Color.White, modifier = Modifier.size(17.dp))
                    }
                }
            }

            Spacer(Modifier.height(14.dp))
            Text(nama.ifEmpty { "Nama Mahasiswa" }, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1A1C1E))
            Text(kelas, fontSize = 14.sp, color = Color.Gray)

            Spacer(Modifier.height(20.dp))

            // Card Data
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(Modifier.padding(20.dp)) {
                    Text("Data Mahasiswa", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Primary)
                    HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp), color = Color(0xFFF0F0F0))
                    ProfileDataRow("NIM", nim)
                    ProfileDataRow("Nama Lengkap", nama)
                    ProfileDataRow("Jenis Kelamin", gender)
                    ProfileDataRow("Kelas", kelas)
                    ProfileDataRow("No. Telepon", phone)
                    ProfileDataRow("Email", email)
                }
            }

            Spacer(Modifier.height(20.dp))
        }

        // Tombol selalu terlihat di bawah
        HorizontalDivider()
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = onBack,
                modifier = Modifier.weight(1f).height(50.dp),
                shape = BtnShape
            ) { Text("Kembali", fontWeight = FontWeight.Medium) }

            Button(
                onClick = { Toast.makeText(context, "Menampilkan Halaman Beranda", Toast.LENGTH_SHORT).show() },
                modifier = Modifier.weight(1f).height(50.dp),
                shape = BtnShape,
                colors = ButtonDefaults.buttonColors(containerColor = Primary)
            ) { Text("Beranda", fontWeight = FontWeight.SemiBold) }
        }
    }
}

@Composable
fun ProfileDataRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, modifier = Modifier.weight(1.2f), color = Color.Gray, fontSize = 14.sp)
        Text(value, modifier = Modifier.weight(2f), fontWeight = FontWeight.SemiBold, color = Color(0xFF1A1C1E), fontSize = 14.sp)
    }
}