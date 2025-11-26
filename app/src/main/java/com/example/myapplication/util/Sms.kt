package com.example.myapplication.util

import android.content.Context
import android.content.Intent
import android.net.Uri

fun sendSMS(context: Context, phone: String, message: String) {
    val intent = Intent(Intent.ACTION_VIEW)
    intent.data = Uri.parse("smsto:$phone")
    intent.putExtra("sms_body", message)
    context.startActivity(intent)
}
