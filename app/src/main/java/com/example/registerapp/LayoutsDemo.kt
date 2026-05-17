package com.example.registerapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * LAYOUTS DEMO: Memahami dasar penyusunan UI.
 *
 * Column: Menyusun elemen dari atas ke bawah (Vertikal).
 * Row: Menyusun elemen dari kiri ke kanan (Horizontal).
 */

@Composable
fun ColumnDemo() {
    // Column adalah container vertikal (seperti LinearLayout vertical)
    Column(
        modifier = Modifier
            .fillMaxSize() // Memenuhi seluruh layar yang tersedia
            .background(Color(0xFFF5F5F5)) // Memberi warna latar belakang abu-abu
            .padding(16.dp), // Memberi jarak dari dalam sebesar 16dp
        // Mengatur jarak antar item di dalam Column
        verticalArrangement = Arrangement.spacedBy(16.dp),
        // Menyelaraskan item ke tengah secara horizontal
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Teks judul dengan ukuran font 24sp (scale-independent pixels)
        Text("Column Demo", fontSize = 24.sp)

        // Item 1: Menggunakan Box sebagai container berwarna
        Box(
            modifier = Modifier
                .fillMaxWidth() // Lebar mengikuti container induk
                .height(80.dp) // Tinggi tetap 80dp
                .background(Color(0xFF6200EE)), // Warna Ungu
            contentAlignment = Alignment.Center // Teks di dalam box berada di tengah
        ) {
            Text("Item 1", color = Color.White, fontSize = 18.sp)
        }

        // Item 2
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .background(Color(0xFF03DAC6)),
            contentAlignment = Alignment.Center
        ) {
            Text("Item 2", color = Color.Black, fontSize = 18.sp)
        }

        // Item 3
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .background(Color(0xFFBB86FC)),
            contentAlignment = Alignment.Center
        ) {
            Text("Item 3", color = Color.White, fontSize = 18.sp)
        }
    }
}


@Composable
fun RowDemo() {
// Row adalah container horizontal (seperti LinearLayout horizontal)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF5F5F5))
            .padding(16.dp), // Memberi jarak antar item di dalam Row sebesar 8dp
        horizontalArrangement = Arrangement.spacedBy(8.dp), // Menyelaraskan item agar berdjarak
        verticalAlignment = Alignment.CenterVertically // Menyelaraskan item agar berada di tengah secara vertikal
    ) {

        /**
         * PENGGUNAAN WEIGHT:
         * Modifier.weight() artinya elemen mengambil ruang proporsional.
         * Jika total weight adalah 4 (1+2+1), maka Box ke-2 (2f) akan mengambil 50% lebar.
         */

        Box(
            modifier = Modifier
                .weight(1f) // Mengambil 1 bagian dari total proporsi
                .height(100.dp)
                .background(Color(0xFF6200EE)),
            contentAlignment = Alignment.Center
        ) {
            Text("1x", color = Color.White)
        }

        Box(
            modifier = Modifier
                .weight(2f) // Mengambil 2 bagian (lebih lebar dari yang lain)
                .height(100.dp)
                .background(Color(0xFF03DAC6)),
            contentAlignment = Alignment.Center
        ) {
            Text("2x", color = Color.Black)
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .height(100.dp)
                .background(Color(0xFFBB86FC)),
            contentAlignment = Alignment.Center
        ) {
            Text("1x", color = Color.White)
        }
    }
}
@Preview(showBackground = true)
@Composable
fun ColumnDemoPreview() {
        // ColumnDemo()
        // RowDemo()
}