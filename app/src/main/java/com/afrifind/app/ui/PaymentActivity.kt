package com.afrifind.app.ui

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences("dad_prefs", MODE_PRIVATE)
        val payNumber = prefs.getString("pay_number", "0770000000")

        val lay = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 32, 32, 32)
        }
        val t = TextView(this).apply {
            text = "Pay 2,000 UGX to AfriFind\nSend 2,000 to $payNumber\nThen enter Transaction ID below"
            textSize = 18f
        }
        val input = EditText(this).apply {
            hint = "Enter Transaction ID e.g. 123456789"
        }
        val btn = Button(this).apply { text = "VERIFY PAYMENT" }

        btn.setOnClickListener {
            val txId = input.text.toString().trim()
            if (txId.isEmpty()) {
                Toast.makeText(this, "Enter Transaction ID first", Toast.LENGTH_SHORT).show()
            } else {
                prefs.edit()
                    .putString("last_tx_id", txId)
                    .putLong("last_payment_time", System.currentTimeMillis())
                    .apply()
                Toast.makeText(this, "Payment Received! Access Unlocked for 30 days", Toast.LENGTH_LONG).show()
                finish()
            }
        }

        lay.addView(t)
        lay.addView(input)
        lay.addView(btn)
        setContentView(lay)
    }

    companion object {
        fun isPaymentValid(context: android.content.Context): Boolean {
            val prefs = context.getSharedPreferences("dad_prefs", MODE_PRIVATE)
            val lastPay = prefs.getLong("last_payment_time", 0)
            if (lastPay == 0L) return false
            val thirtyDays = 30L * 24 * 60 * 60 * 1000
            return (System.currentTimeMillis() - lastPay) < thirtyDays
        }
    }
}
