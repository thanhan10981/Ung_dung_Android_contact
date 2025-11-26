package com.example.myapplication.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(nav: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Trang chủ") })
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(onClick = { nav.navigate("contacts") }) {
                Text("📒 Danh bạ")
            }

            Button(onClick = { /* sau này bạn thêm chức năng */ }) {
                Text("⚙️ Cài đặt")
            }

            Button(onClick = { /* thêm màn hình thống kê */ }) {
                Text("📊 Thống kê")
            }
        }
    }
}
