package com.example.myapplication.util

import android.content.Context
import android.content.Intent
import android.net.Uri

fun makeCall(context: Context, phone: String) {
    val intent = Intent(Intent.ACTION_DIAL)
    intent.data = Uri.parse("tel:$phone")
    context.startActivity(intent)
}
