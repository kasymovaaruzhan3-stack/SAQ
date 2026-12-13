package com.example.saq

import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AdminActivity : AppCompatActivity() {

    private lateinit var databaseHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        databaseHelper = DatabaseHelper(this)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 30, 24, 24)
            setBackgroundColor(0xFFF8F6FF.toInt())
        }

        val title = TextView(this).apply {
            text = "SAQ — Admin Panel"
            textSize = 26f
            setTextColor(0xFF6C3CE9.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 10, 0, 24)
        }

        val subtitle = TextView(this).apply {
            text = "Барлық келіп түскен хабарламалар"
            textSize = 16f
            setTextColor(0xFF333333.toInt())
            setPadding(0, 0, 0, 20)
        }

        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        val scrollView = ScrollView(this)
        scrollView.addView(container)

        root.addView(title)
        root.addView(subtitle)
        root.addView(
            scrollView,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        setContentView(root)

        val reports = databaseHelper.getAllReports()

        if (reports.isEmpty()) {
            val emptyText = TextView(this).apply {
                text = "Әзірге хабарламалар жоқ."
                textSize = 16f
                setTextColor(0xFF777777.toInt())
                gravity = Gravity.CENTER
            }
            container.addView(emptyText)
        } else {
            reports.forEachIndexed { index, report ->
                val card = TextView(this).apply {
                    text = "Хабарлама №${index + 1}\n\n$report"
                    textSize = 16f
                    setTextColor(0xFF333333.toInt())
                    setBackgroundColor(0xFFFFFFFF.toInt())
                    setPadding(20, 20, 20, 20)
                }

                val params = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                params.bottomMargin = 16

                container.addView(card, params)
            }
        }
    }
}