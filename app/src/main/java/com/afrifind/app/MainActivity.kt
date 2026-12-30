package com.example.afrifind

import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.location.Location
import android.media.Ringtone
import android.media.RingtoneManager
import android.net.Uri
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.firebase.database.FirebaseDatabase
import org.json.JSONObject

class MainActivity : AppCompatActivity() {
    private lateinit var mapWeb: WebView
    private lateinit var txt: TextView
    private lateinit var fused: FusedLocationProviderClient
    private val db = FirebaseDatabase.getInstance().reference
    private lateinit var dpm: DevicePolicyManager
    private lateinit var admin: ComponentName
    private var ringtone: Ringtone? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        mapWeb = findViewById(R.id.mapView)
        txt = findViewById(R.id.txtLocation)
        fused = LocationServices.getFusedLocationProviderClient(this)
        dpm = getSystemService(Context.DEVICE_POLICY_SERVICE) as DevicePolicyManager
        admin = ComponentName(this, MyAdmin::class.java)
        if (!dpm.isAdminActive(admin)) {
            val i = Intent(DevicePolicyManager.ACTION_ADD_DEVICE_ADMIN)
            i.putExtra(DevicePolicyManager.EXTRA_DEVICE_ADMIN, admin)
            i.putExtra(DevicePolicyManager.EXTRA_ADD_EXPLANATION, "Afrifind needs admin")
            startActivity(i)
        }

        mapWeb.settings.javaScriptEnabled = true
        mapWeb.webViewClient = WebViewClient()
        mapWeb.loadDataWithBaseURL(null, MAP_HTML, "text/html", "UTF-8", null)

        startLocation()
        listenCommands()
    }

    private fun startLocation() {
        try {
            fused.lastLocation.addOnSuccessListener { loc: Location? ->
                if (loc != null) updateMap(loc.latitude, loc.longitude)
            }
        } catch (e: SecurityException) { }
    }

    private fun updateMap(lat: Double, lng: Double) {
        txt.text = "Lat: $lat, Lng: $lng"
        val data = mapOf("lat" to lat, "lng" to lng, "time" to System.currentTimeMillis())
        db.child("locations").child("myphone").setValue(data)
        mapWeb.evaluateJavascript("javascript:updateMarker($lat, $lng)", null)
    }

    private fun listenCommands() {
        db.child("commands").child("myphone").get().addOnSuccessListener { snap ->
            val cmd = snap.child("action").getValue(String::class.java) ?: ""
            if (cmd == "ring") playRing()
            if (cmd == "lock") dpm.lockNow()
        }
    }

    private fun playRing() {
        try {
            val uri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)
            ringtone = RingtoneManager.getRingtone(this, uri)
            ringtone?.play()
        } catch (e: Exception) { }
    }

    companion object {
        const val MAP_HTML = """
        <!DOCTYPE html><html><head><meta name="viewport" content="width=device-width, initial-scale=1">
        <link rel="stylesheet" href="https://unpkg.com/leaflet@1.9.4/dist/leaflet.css"/>
        <script src="https://unpkg.com/leaflet@1.9.4/dist/leaflet.js"></script>
        <style>html,body,#map{height:100%;margin:0;padding:0}</style></head>
        <body><div id="map"></div><script>
        var map = L.map('map').setView([0.3476, 32.5825], 13);
        L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png',{maxZoom:19}).addTo(map);
        var marker = L.marker([0.3476, 32.5825]).addTo(map).bindPopup('Kampala');
        function updateMarker(lat,lng){ marker.setLatLng([lat,lng]); map.setView([lat,lng],15); }
        </script></body></html>
        """
    }
}