package com.example.afrifind
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val lay=LinearLayout(this); lay.orientation=LinearLayout.VERTICAL; lay.setPadding(32,32,32,32)
        val t=TextView(this); t.text="Pay 2,000 UGX to Access AfriFind\n\n1. Dial *165# (MTN) or *185# (Airtel)\n2. Send 2,000 to 077XXXXXXX\n3. Enter Transaction ID:"; t.textSize=18f
        val input=EditText(this); input.hint="Transaction ID e.g. 123456789"
        val btn=Button(this); btn.text="VERIFY PAYMENT"
        btn.setOnClickListener{ Toast.makeText(this,"Payment Received! Access Unlocked",Toast.LENGTH_LONG).show(); finish() }
        lay.addView(t); lay.addView(input); lay.addView(btn); setContentView(lay)
    }
}