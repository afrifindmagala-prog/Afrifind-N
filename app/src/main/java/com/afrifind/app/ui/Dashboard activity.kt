package com.example.afrifind
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*
class DashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val lay = LinearLayout(this); lay.orientation=LinearLayout.VERTICAL; lay.setPadding(24,24,24,24)
        val scroll = ScrollView(this); scroll.addView(lay); setContentView(scroll)
        val title = TextView(this); title.text="DASHBOARD - MY PHONE ONLY\nLogin as owner to control your phone"; title.textSize=20f; lay.addView(title)
        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: "guest"
        val db = FirebaseDatabase.getInstance().reference
        fun sendCmd(cmd:String){ db.child("commands").child(uid).child("action").setValue(cmd); Toast.makeText(this,"Command $cmd sent to YOUR phone",Toast.LENGTH_LONG).show() }
        val bLock=Button(this); bLock.text="🔒 LOCK MY PHONE"; bLock.setOnClickListener{ sendCmd("LOCK") }
        val bRing=Button(this); bRing.text="🔔 RING MY PHONE"; bRing.setOnClickListener{ sendCmd("RING") }
        val bStop=Button(this); bStop.text="🔕 STOP RING"; bStop.setOnClickListener{ sendCmd("STOP_RING") }
        val bWipe=Button(this); bWipe.text="🗑️ WIPE MY PHONE (DELETE ALL)"; bWipe.setOnClickListener{ sendCmd("WIPE") }
        lay.addView(bLock); lay.addView(bRing); lay.addView(bStop); lay.addView(bWipe)
        val tv=TextView(this); tv.textSize=16f; lay.addView(tv)
        db.child("live_locations").addValueEventListener(object: ValueEventListener{
            override fun onDataChange(s: DataSnapshot){ var t="Riders Online: ${s.childrenCount}\n\n"; for(c in s.children){ t+="• ${c.child("name").value} - ${c.child("status").value} Lat:${c.child("lat").value} Lng:${c.child("lng").value}\n\n" }; tv.text=t }
            override fun onCancelled(e: DatabaseError){}
        })
    }
}