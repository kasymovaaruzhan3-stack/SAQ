package com.example.saq

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val cardStudent = findViewById<MaterialCardView>(R.id.cardStudent)
        val cardParent = findViewById<MaterialCardView>(R.id.cardParent)

        cardStudent.setOnClickListener {
            openLogin("student")
        }

        cardParent.setOnClickListener {
            openLogin("parent")
        }
    }

    private fun openLogin(role: String) {
        val intent = Intent(this, LoginActivity::class.java)
        intent.putExtra("role", role)
        startActivity(intent)
    }
}