package com.example.myapplication.screens

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.myapplication.Contact
import com.example.myapplication.sampleContacts

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactListScreen(nav: NavController) {
    val context = LocalContext.current

    var search by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }

    // Lọc danh bạ
    val filtered = sampleContacts.filter {
        it.name.contains(search, ignoreCase = true) ||
        it.phoneNumber.contains(search)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Danh Bạ Điện Thoại") },
                navigationIcon = {
                    IconButton(onClick = { nav.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    Icon(Icons.Default.Search, contentDescription = null)
                }
            )
        }
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(10.dp)
        ) {
            // Ô tìm kiếm
            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                label = { Text("Tìm kiếm") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))

            // Danh sách
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(filtered.size) { index ->
                    val contact = filtered[index]
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .padding(12.dp)
                            .clickable {
                                // 👉 chuyển sang DetailScreen
                                nav.navigate("detail/${contact.id}")
                            },
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(contact.name, fontSize = 18.sp)
                        Text(contact.phoneNumber, fontSize = 16.sp)
                    }
                    Divider()
                }
            }

            // Thêm liên hệ
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Tên liên hệ") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = phone,
                onValueChange = { phone = it },
                label = { Text("Số điện thoại") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            )

            Button(
                onClick = {
                    if (name.isNotBlank() && phone.isNotBlank()) {
                        val new = Contact(
                            id = (sampleContacts.maxOfOrNull { it.id } ?: 0) + 1,
                            name = name,
                            phoneNumber = phone
                        )
                        sampleContacts.add(new)
                        name = ""
                        phone = ""
                    } else {
                        Toast.makeText(
                            context,
                            "Không được để trống!",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp)
            ) {
                Text("Thêm liên hệ")
            }
        }
    }
}
