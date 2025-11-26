package com.example.myapplication
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.platform.LocalContext
import java.io.Serializable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar() {
    TopAppBar(
        title ={ Text("Danh Bạ Điện Thoại")},
        navigationIcon = {
            IconButton(onClick = { /* Xử lý nút quay lại */ }) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Quay lại"
                )
            }
        },
        actions = {
            IconButton(onClick = { /* Xử lý tìm kiếm */ }) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Tìm kiếm"
                )
            }
        },
        modifier = Modifier.background(Color.Blue)
    )
}

data class Contact(val id: Int, val name: String, val phoneNumber: String)

val sampleContacts = mutableStateListOf(
    Contact(1, "Nguyen Van A", "0123456789"),
    Contact(2, "Le Thi B", "0987654321"),
    Contact(3, "Tran Van C", "0121987654")
)

@Composable
fun ContactListScreen(context: Context) {
    // val context= LocalContext.current
    var name by remember { mutableStateOf(TextFieldValue()) }
    var phoneNumber by remember { mutableStateOf(TextFieldValue()) }
    var selectedContact by remember { mutableStateOf<Contact?>(null) }
    var isEditing by remember { mutableStateOf(false) }
    var editName by remember { mutableStateOf(TextFieldValue()) }
    var editPhone by remember { mutableStateOf(TextFieldValue()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        //Thanh ứng dụng
        TopBar()
        // Text("Danh Bạ Điện Thoại", fontSize = 24.sp, modifier = Modifier.padding(bottom = 16.dp))

        // Contact list section
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(sampleContacts.size) { index ->
                val contact = sampleContacts[index]
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .clickable { selectedContact = contact },
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(text = contact.name, fontSize = 18.sp)
                    Text(text = contact.phoneNumber, fontSize = 16.sp)
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        // Input fields
        TextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Tên liên hệ") },
            modifier = Modifier.fillMaxWidth().padding(8.dp)
        )
        TextField(
            value = phoneNumber,
            onValueChange = { phoneNumber = it },
            label = { Text("Số điện thoại") },
            modifier = Modifier.fillMaxWidth().padding(8.dp)
        )

        // Add contact button
        Button(
            onClick = {
                if (name.text.isNotBlank() && phoneNumber.text.isNotBlank()) {
                    val newContact = Contact(
                        id = (sampleContacts.maxOfOrNull { it.id } ?: 0) + 1,
                        name = name.text,
                        phoneNumber = phoneNumber.text
                    )
                    sampleContacts.add(newContact)
                    name = TextFieldValue("")
                    phoneNumber = TextFieldValue("")
                }
            },
            modifier = Modifier.padding(8.dp)
        ) {
            Text("Thêm liên hệ")
        }
    }
    // Contact Detail Dialog
    if (selectedContact != null) {
        AlertDialog(
            onDismissRequest = { selectedContact = null },
            confirmButton = {
                TextButton(onClick = { selectedContact = null }) {
                    Text("Đóng")
                }
                //thêm nút gọi vào hộp thoại để thực hiện chức năng gọi, nhưng chưa được
                TextButton(onClick = { makeCall(context,
                    phoneNumber = selectedContact?.phoneNumber.toString())  }) {
                    Text("Gọi")
                }
                TextButton(onClick = {
                    // Mở chế độ chỉnh sửa
                    editName = TextFieldValue(selectedContact!!.name)
                    editPhone = TextFieldValue(selectedContact!!.phoneNumber)
                    isEditing = true
                }) {
                    Text("Sửa")
                }
                TextButton(onClick = {
                    sampleContacts.remove(selectedContact)
                    selectedContact = null
                }) {
                    Text("Xóa", color = Color.Red)
                }
            },

            title = { Text("Chi tiết Liên Hệ") },
            text = {
                Column {
                    Text("Tên: ${selectedContact?.name}")
                    Text("Số điện thoại: ${selectedContact?.phoneNumber}")
                }
            }
        )
        if (isEditing && selectedContact != null) {
            AlertDialog(
                onDismissRequest = { isEditing = false },
                title = { Text("Sửa Liên Hệ") },
                text = {
                    Column {
                        TextField(
                            value = editName,
                            onValueChange = { editName = it },
                            label = { Text("Tên") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        TextField(
                            value = editPhone,
                            onValueChange = { editPhone = it },
                            label = { Text("Số điện thoại") },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                },
                confirmButton = {
                    TextButton(onClick = {
                        val nameInput = editName.text.trim()
                        val phoneInput = editPhone.text.trim()
                        val phoneRegex = Regex("^0[0-9]{9}$")

                        when {
                            nameInput.isEmpty() -> {
                                Toast.makeText(context, "Tên không được để trống", Toast.LENGTH_SHORT).show()
                            }
                        }

                        val index = sampleContacts.indexOfFirst { it.id == selectedContact!!.id }
                        if (index != -1) {
                            sampleContacts[index] =
                                sampleContacts[index].copy(
                                    name = editName.text,
                                    phoneNumber = editPhone.text
                                )
                        }
                        isEditing = false
                        selectedContact = null
                    }) {
                        Text("Lưu")
                    }
                },
                dismissButton = {
                    TextButton(onClick = {
                        isEditing = false
                        selectedContact = null
                    }) {
                        Text("Hủy")
                    }
                }
            )
        }

    }
}

//fun makeCall(context: Context, phoneNumber: String) {
//    val intent = Intent(Intent.ACTION_CALL)
//    intent.data = Uri.parse("tel:$phoneNumber")
//    context.startActivity(intent)
//}

fun makeCall(context: Context, phoneNumber: String) {
    val intent = Intent(Intent.ACTION_DIAL)
    intent.data = Uri.parse("tel:$phoneNumber")
    context.startActivity(intent)
}


fun sendSMS(context: Context, phone: String, message: String) {
    val intent = Intent(Intent.ACTION_VIEW)
    intent.data = Uri.parse("sms:$phone")
    intent.putExtra("sms_body", message)
    context.startActivity(intent)
}

