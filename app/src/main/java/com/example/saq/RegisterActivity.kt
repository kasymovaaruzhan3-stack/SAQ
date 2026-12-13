package com.example.saq

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    private lateinit var databaseHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        databaseHelper = DatabaseHelper(this)

        val role = intent.getStringExtra("role") ?: "student"

        val tvRegisterRole =
            findViewById<TextView>(R.id.tvRegisterRole)
        val etEmail = findViewById<EditText>(R.id.etRegisterEmail)
        val etPassword =
            findViewById<EditText>(R.id.etRegisterPassword)
        val etConfirmPassword =
            findViewById<EditText>(R.id.etConfirmPassword)
        val btnRegister =
            findViewById<Button>(R.id.btnRegister)

        tvRegisterRole.text = if (role == "student") {
            "Оқушы ретінде тіркелу"
        } else {
            "Ата-ана ретінде тіркелу"
        }

        btnRegister.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()
            val confirmPassword = etConfirmPassword.text.toString()

            when {
                email.isEmpty() || password.isEmpty() ||
                        confirmPassword.isEmpty() -> {
                    showMessage("Барлық жолды толтырыңыз")
                }

                !android.util.Patterns.EMAIL_ADDRESS
                    .matcher(email).matches() -> {
                    showMessage("Email дұрыс енгізілмеген")
                }

                password.length < 6 -> {
                    showMessage("Құпиясөз кемінде 6 таңбадан тұруы керек")
                }

                password != confirmPassword -> {
                    showMessage("Құпиясөздер сәйкес келмейді")
                }

                else -> {
                    val saved = databaseHelper.registerUser(
                        email,
                        password,
                        role
                    )

                    if (saved) {
                        Toast.makeText(
                            this,
                            "Тіркелу сәтті аяқталды!",
                            Toast.LENGTH_LONG
                        ).show()

                        val intent = Intent(
                            this,
                            LoginActivity::class.java
                        )
                        intent.putExtra("role", role)
                        startActivity(intent)
                        finish()
                    } else {
                        showMessage("Бұл email бұрын тіркелген")
                    }
                }
            }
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