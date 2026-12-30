package com.afrifind.app

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, "dad.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE devices (id INTEGER PRIMARY KEY AUTOINCREMENT, imei TEXT, model TEXT, status TEXT)")
        db.execSQL("CREATE TABLE payments (id INTEGER PRIMARY KEY AUTOINCREMENT, phone TEXT, amount TEXT, date TEXT, status TEXT)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS devices")
        db.execSQL("DROP TABLE IF EXISTS payments")
        onCreate(db)
    }

    fun addDevice(imei: String, model: String, status: String): Boolean {
        val db = writableDatabase
        val values = ContentValues()
        values.put("imei", imei)
        values.put("model", model)
        values.put("status", status)
        val result = db.insert("devices", null, values)
        return result != -1L
    }

    fun addPayment(phone: String, amount: String, date: String, status: String): Boolean {
        val db = writableDatabase
        val values = ContentValues()
        values.put("phone", phone)
        values.put("amount", amount)
        values.put("date", date)
        values.put("status", status)
        val result = db.insert("payments", null, values)
        return result != -1L
    }
}
