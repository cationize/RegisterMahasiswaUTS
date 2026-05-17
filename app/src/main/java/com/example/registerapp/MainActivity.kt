package com.example.registerapp

import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.registerapp.ui.theme.RegisterAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // FITUR KEAMANAN (FLAG_SECURE):
        // Mencegah Screenshot, Screen Record, dan menyembunyikan tampilan di Recent Apps.
        window.setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        )

        enableEdgeToEdge()
        setContent {
            RegisterAppTheme {

                // NavController: pengendali navigasi antar halaman.
                // Berfungsi untuk berpindah halaman (navigate) dan kembali (popBackStack).
                val navController = rememberNavController()

                // userData: menyimpan data yang dikirim dari halaman Registrasi ke Profil
                var userData by remember { mutableStateOf<Map<String, String>>(emptyMap()) }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    // NavHost: container utama navigasi.
                    // Mendefinisikan semua halaman (route) yang ada dalam aplikasi.
                    // startDestination: halaman pertama yang ditampilkan saat aplikasi dibuka.
                    NavHost(
                        navController = navController,
                        startDestination = "registration",
                        modifier = Modifier.padding(innerPadding)
                    ) {

                        // Route "registration": halaman Form Pendaftaran
                        composable(route = "registration") {
                            RegistrationScreen(
                                onRegisterSuccess = { nim, nama, gender, kelas, phone, email ->
                                    // Simpan data dari form ke userData
                                    userData = mapOf(
                                        "nim" to nim,
                                        "nama" to nama,
                                        "gender" to gender,
                                        "kelas" to kelas,
                                        "phone" to phone,
                                        "email" to email
                                    )
                                    // Navigasi ke halaman profil setelah Register diklik
                                    navController.navigate("profile")
                                }
                            )
                        }

                        // Route "profile": halaman Profil Mahasiswa
                        composable(route = "profile") {
                            ProfileScreen(
                                nim = userData["nim"] ?: "",
                                nama = userData["nama"] ?: "",
                                gender = userData["gender"] ?: "",
                                kelas = userData["kelas"] ?: "",
                                phone = userData["phone"] ?: "",
                                email = userData["email"] ?: "",
                                // popBackStack: kembali ke route sebelumnya (registration)
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}