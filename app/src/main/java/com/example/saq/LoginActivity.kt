package com.example.saq

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var databaseHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        databaseHelper = DatabaseHelper(this)

        val role = intent.getStringExtra("role") ?: "student"

        val tvLoginRole = findViewById<TextView>(R.id.tvLoginRole)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvRegister = findViewById<TextView>(R.id.tvRegister)

        tvLoginRole.text = if (role == "student") {
            "Оқушы ретінде кіру"
        } else {
            "Ата-ана ретінде кіру"
        }

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                showMessage("Email мен құпиясөзді енгізіңіз")
            } else {
                val isValid = databaseHelper.loginUser(
                    email,
                    password,
                    role
                )

                if (isValid) {
                    val intent = Intent(this, HomeActivity::class.java)
                    intent.putExtra("language", "kk")
                    intent.putExtra("role", role)
                    startActivity(intent)
                    finish()
                } else {
                    showMessage(
                        "Email немесе құпиясөз қате. Алдымен тіркеліңіз."
                    )
                }
            }
        }

        tvRegister.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            intent.putExtra("role", role)
            startActivity(intent)
        }
    }

    private fun showMessage(message: String) {
        Toast.makeText(
            this,
            message,
            Toast.LENGTH_SHORT
        ).show()
    }
}