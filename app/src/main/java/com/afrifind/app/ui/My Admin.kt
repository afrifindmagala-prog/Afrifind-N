package com.example.afrifind
import android.app.admin.DeviceAdminReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast
class MyAdmin : DeviceAdminReceiver() {
    override fun onEnabled(c: Context, i: Intent){ Toast.makeText(c,"AfriFind Device Admin ON - Only you can lock your phone",Toast.LENGTH_LONG).show() }
