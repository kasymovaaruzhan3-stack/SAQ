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
                return@setOnClickListener
            }

            val isValid = databaseHelper.loginUser(
                email,
                password,
                role
            )

            if (isValid) {

                Toast.makeText(
                    this,
                    "КІРУ СӘТТІ! HOME АШЫЛУДА",
                    Toast.LENGTH_LONG
                ).show()

                val homeIntent = Intent(
                    this,
                    HomeActivity::class.java
                )

                homeIntent.putExtra("language", "kk")
                homeIntent.putExtra("role", role)

                startActivity(homeIntent)

            } else {
                showMessage(
                    "Email немесе құпиясөз қате. Алдымен тіркеліңіз."
                )
            }
        }

        tvRegister.setOnClickListener {
            val registerIntent = Intent(
                this,
                RegisterActivity::class.java
            )

            registerIntent.putExtra("role", role)
            startActivity(registerIntent)
        }
    }

    private fun showMessage(message: String) {
        Toast.makeText(
            this,
            message,
            Toast.LENGTH_LONG
        ).show()
    }
}