package com.example.saq

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import java.security.MessageDigest

data class ReportItem(
    val id: Int,
    val message: String,
    val date: String,
    val type: String = "",
    val place: String = "",
    val time: String = "",
    val phone: String = ""
)

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "SAQDatabase", null, 3) {

    override fun onCreate(db: SQLiteDatabase) {
        createUsersTable(db)
        createReportsTable(db)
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

    private fun createReportsTable(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS reports (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                message TEXT NOT NULL,
                date TEXT NOT NULL,
                type TEXT DEFAULT '',
                place TEXT DEFAULT '',
                time TEXT DEFAULT '',
                phone TEXT DEFAULT ''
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

        if (oldVersion < 3) {
            db.execSQL(
                "ALTER TABLE reports ADD COLUMN type TEXT DEFAULT ''"
            )
            db.execSQL(
                "ALTER TABLE reports ADD COLUMN place TEXT DEFAULT ''"
            )
            db.execSQL(
                "ALTER TABLE reports ADD COLUMN time TEXT DEFAULT ''"
            )
            db.execSQL(
                "ALTER TABLE reports ADD COLUMN phone TEXT DEFAULT ''"
            )
        }
    }

    private fun hashPassword(password: String): String {
        val bytes = MessageDigest
            .getInstance("SHA-256")
            .digest(password.toByteArray())

        return bytes.joinToString("") {
            "%02x".format(it)
        }
    }

    fun registerUser(
        email: String,
        password: String,
        role: String
    ): Boolean {
        return try {
            val values = ContentValues().apply {
                put("email", email.trim().lowercase())
                put("password", hashPassword(password))
                put("role", role)
            }

            writableDatabase.insert("users", null, values) != -1L
        } catch (e: Exception) {
            false
        }
    }

    fun loginUser(
        email: String,
        password: String,
        role: String
    ): Boolean {
        val cursor = readableDatabase.rawQuery(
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

        return cursor.use {
            it.moveToFirst()
        }
    }

    fun addReport(message: String): Boolean {
        return addReport(
            message,
            "",
            "",
            "",
            ""
        )
    }

    fun addReport(
        message: String,
        type: String,
        place: String,
        time: String,
        phone: String
    ): Boolean {
        if (message.isBlank()) return false

        return try {
            val values = ContentValues().apply {
                put("message", message.trim())
                put("date", System.currentTimeMillis().toString())
                put("type", type.trim())
                put("place", place.trim())
                put("time", time.trim())
                put("phone", phone.trim())
            }

            writableDatabase.insert(
                "reports",
                null,
                values
            ) != -1L
        } catch (e: Exception) {
            false
        }
    }

    fun getAllReportItems(): ArrayList<ReportItem> {
        val reports = ArrayList<ReportItem>()

        val cursor = readableDatabase.rawQuery(
            """
            SELECT id, message, date, type, place, time, phone
            FROM reports ORDER BY id DESC
            """.trimIndent(),
            null
        )

        cursor.use {
            while (it.moveToNext()) {
                reports.add(
                    ReportItem(
                        id = it.getInt(0),
                        message = it.getString(1) ?: "",
                        date = it.getString(2) ?: "",
                        type = it.getString(3) ?: "",
                        place = it.getString(4) ?: "",
                        time = it.getString(5) ?: "",
                        phone = it.getString(6) ?: ""
                    )
                )
            }
        }

        return reports
    }

    fun getAllReports(): ArrayList<String> {
        return ArrayList(
            getAllReportItems().map { it.message }
        )
    }

    fun getReportById(id: Int): ReportItem? {
        val cursor = readableDatabase.rawQuery(
            """
            SELECT id, message, date, type, place, time, phone
            FROM reports WHERE id = ?
            """.trimIndent(),
            arrayOf(id.toString())
        )

        return cursor.use {
            if (it.moveToFirst()) {
                ReportItem(
                    id = it.getInt(0),
                    message = it.getString(1) ?: "",
                    date = it.getString(2) ?: "",
                    type = it.getString(3) ?: "",
                    place = it.getString(4) ?: "",
                    time = it.getString(5) ?: "",
                    phone = it.getString(6) ?: ""
                )
            } else {
                null
            }
        }
    }

    // Бұрынғы әдіс сақталған
    fun updateReport(
        id: Int,
        newMessage: String
    ): Boolean {
        if (newMessage.isBlank()) return false

        val values = ContentValues().apply {
            put("message", newMessage.trim())
            put("date", System.currentTimeMillis().toString())
        }

        return try {
            writableDatabase.update(
                "reports",
                values,
                "id = ?",
                arrayOf(id.toString())
            ) > 0
        } catch (e: Exception) {
            false
        }
    }

    // Оқиғаның барлық мәліметтерін өзгерту
    fun updateReport(
        id: Int,
        message: String,
        type: String,
        place: String,
        time: String,
        phone: String
    ): Boolean {

        if (message.isBlank()) return false

        return try {
            val values = ContentValues().apply {
                put("message", message.trim())
                put("type", type.trim())
                put("place", place.trim())
                put("time", time.trim())
                put("phone", phone.trim())
                put("date", System.currentTimeMillis().toString())
            }

            writableDatabase.update(
                "reports",
                values,
                "id = ?",
                arrayOf(id.toString())
            ) > 0

        } catch (e: Exception) {
            false
        }
    }

    fun deleteReport(id: Int): Boolean {
        return try {
            writableDatabase.delete(
                "reports",
                "id = ?",
                arrayOf(id.toString())
            ) > 0
        } catch (e: Exception) {
            false
        }
    }

    fun searchReports(query: String): ArrayList<ReportItem> {
        val reports = ArrayList<ReportItem>()

        val cursor = readableDatabase.rawQuery(
            """
            SELECT id, message, date, type, place, time, phone
            FROM reports
            WHERE message LIKE ? OR place LIKE ? OR type LIKE ?
            ORDER BY id DESC
            """.trimIndent(),
            arrayOf(
                "%${query.trim()}%",
                "%${query.trim()}%",
                "%${query.trim()}%"
            )
        )

        cursor.use {
            while (it.moveToNext()) {
                reports.add(
                    ReportItem(
                        id = it.getInt(0),
                        message = it.getString(1) ?: "",
                        date = it.getString(2) ?: "",
                        type = it.getString(3) ?: "",
                        place = it.getString(4) ?: "",
                        time = it.getString(5) ?: "",
                        phone = it.getString(6) ?: ""
                    )
                )
            }
        }

        return reports
    }
}