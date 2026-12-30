package com.afrifind.app

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DeveloperSettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_developer_settings)

        val prefs = getSharedPreferences("AfriFindSettings", Context.MODE_PRIVATE)
        val mtnInput = findViewById<EditText>(R.id.mtnNumber)
        val airtelInput = findViewById<EditText>(R.id.airtelNumber)
        val priceInput = findViewById<EditText>(R.id.priceInput)
        val saveBtn = findViewById<Button>(R.id.saveBtn)

        mtnInput.setText(prefs.getString("MTN_NUMBER", ""))
        airtelInput.setText(prefs.getString("AIRTEL_NUMBER", ""))
        priceInput.setText(prefs.getString("PRICE", "2000"))

        saveBtn.setOnClickListener {
            prefs.edit()
                .putString("MTN_NUMBER", mtnInput.text.toString())
                .putString("AIRTEL_NUMBER", airtelInput.text.toString())
                .putString("PRICE", priceInput.text.toString())
                .apply()
            Toast.makeText(this, "Saved! Payments will now go to new number", Toast.LENGTH_SHORT).show()
        }
    }


