package com.example.saq

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import java.security.MessageDigest

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "SAQDatabase", null, 2) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE reports (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                message TEXT,
                date TEXT
            )
            """.trimIndent()
        )

        createUsersTable(db)
    }

    private fun createUsersTable(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS users (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                email TEXT UNIQUE,
                password TEXT,
                role TEXT
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        if (oldVersion < 2) {
            createUsersTable(db)
        }
    }

    private fun hashPassword(password: String): String {
        val bytes = MessageDigest
            .getInstance("SHA-256")
            .digest(password.toByteArray())

        return bytes.joinToString("") { "%02x".format(it) }
    }

    fun registerUser(
        email: String,
        password: String,
        role: String
    ): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("email", email.trim().lowercase())
            put("password", hashPassword(password))
            put("role", role)
        }

        val result = db.insert("users", null, values)
        db.close()

        return result != -1L
    }

    fun loginUser(
        email: String,
        password: String,
        role: String
    ): Boolean {
        val db = readableDatabase

        val cursor = db.rawQuery(
            """
            SELECT id FROM users
            WHERE email = ? AND password = ? AND role = ?
            """.trimIndent(),
            arrayOf(
                email.trim().lowercase(),
                hashPassword(password),
                role
            )
        )

        val exists = cursor.moveToFirst()

        cursor.close()
        db.close()

        return exists
    }

    fun addReport(message: String): Boolean {
        val db = writableDatabase

        val values = ContentValues().apply {
            put("message", message)
            put("date", System.currentTimeMillis().toString())
        }

        val result = db.insert("reports", null, values)
        db.close()

        return result != -1L
    }

    fun getAllReports(): ArrayList<String> {
        val reports = ArrayList<String>()
        val db = readableDatabase

        val cursor = db.rawQuery(
            "SELECT message FROM reports ORDER BY id DESC",
            null
        )

        if (cursor.moveToFirst()) {
            do {
                reports.add(cursor.getString(0))
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()

        return reports
    }
}