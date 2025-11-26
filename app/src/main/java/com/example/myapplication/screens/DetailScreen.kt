package com.example.myapplication.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.myapplication.sampleContacts
import com.example.myapplication.util.makeCall
import com.example.myapplication.util.sendSMS

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(nav: NavController, id: Int) {
    val context = LocalContext.current
    val contact = sampleContacts.first { it.id == id }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Chi tiết liên hệ") },
                navigationIcon = {
                    IconButton(onClick = { nav.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(20.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            Text("Tên: ${contact.name}", fontSize = 22.sp)
            Text("Số điện thoại: ${contact.phoneNumber}", fontSize = 22.sp)

            Button(
                onClick = { makeCall(context, contact.phoneNumber) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("📞 Gọi ngay")
            }

            Button(
                onClick = { sendSMS(context, contact.phoneNumber, "Xin chào!") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("💬 Nhắn tin")
            }

            Button(
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                onClick = {
                    sampleContacts.remove(contact)
                    nav.popBackStack()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Xóa liên hệ", color = Color.White)
            }
        }
    }
}
