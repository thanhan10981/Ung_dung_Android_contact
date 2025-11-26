package com.example.myapplication.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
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
    val contact = sampleContacts.firstOrNull { it.id == id }

    if (contact == null) {
        // Trường hợp không tìm thấy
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
            Box(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Không tìm thấy liên hệ")
            }
        }
        return
    }

    var isEditing by remember { mutableStateOf(false) }
    var editName by remember { mutableStateOf(contact.name) }
    var editPhone by remember { mutableStateOf(contact.phoneNumber) }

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
            // Thông tin chính
            Text("Tên: ${contact.name}", fontSize = 24.sp)
            Text("Số điện thoại: ${contact.phoneNumber}", fontSize = 22.sp)

            // Nút hành động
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
                onClick = { isEditing = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("✏️ Sửa liên hệ")
            }

            Button(
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                onClick = {
                    sampleContacts.remove(contact)
                    nav.popBackStack() // quay lại danh sách
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Xóa liên hệ", color = Color.White)
            }
        }
    }

    // Dialog sửa
    if (isEditing) {
        AlertDialog(
            onDismissRequest = { isEditing = false },
            title = { Text("Sửa liên hệ") },
            text = {
                Column {
                    OutlinedTextField(
                        value = editName,
                        onValueChange = { editName = it },
                        label = { Text("Tên") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = editPhone,
                        onValueChange = { editPhone = it },
                        label = { Text("Số điện thoại") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val index = sampleContacts.indexOfFirst { it.id == contact.id }
                    if (index != -1) {
                        sampleContacts[index] =
                            sampleContacts[index].copy(
                                name = editName,
                                phoneNumber = editPhone
                            )
                    }
                    isEditing = false
                }) {
                    Text("Lưu")
                }
            },
            dismissButton = {
                TextButton(onClick = { isEditing = false }) {
                    Text("Hủy")
                }
            }
        )
    }
}
