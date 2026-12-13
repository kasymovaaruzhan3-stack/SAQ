package com.example.saq

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AdminLoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 30, 30, 30)
            setBackgroundColor(0xFFF8F6FF.toInt())
        }

        val title = TextView(this).apply {
            text = "SAQ ADMIN"
            textSize = 28f
            setTextColor(0xFF6C3CE9.toInt())
            gravity = Gravity.CENTER
        }

        val description = TextView(this).apply {
            text = "Әкімші панеліне кіру"
            textSize = 17f
            gravity = Gravity.CENTER
            setPadding(0, 15, 0, 25)
        }

        val password = EditText(this).apply {
            hint = "Құпиясөзді енгізіңіз"
            inputType = 129
            setSingleLine(true)
        }

        val loginButton = Button(this).apply {
            text = "Кіру"
        }

        layout.addView(title)
        layout.addView(description)
        layout.addView(password)
        layout.addView(loginButton)

        setContentView(layout)

        loginButton.setOnClickListener {
            if (password.text.toString() == "SAQ2026") {
                startActivity(
                    Intent(this, AdminActivity::class.java)
                )
            } else {
                Toast.makeText(
                    this,
                    "Құпиясөз қате!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}