package com.example.saq

import android.content.res.Configuration
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MasterDetailActivity : AppCompatActivity(),
    MasterFragment.OnItemSelectedListener {

    private val purple = Color.rgb(108, 60, 233)
    private val dark = Color.rgb(55, 48, 75)
    private val pageColor = Color.rgb(248, 246, 255)

    private val masterContainerId = 12001
    private val detailContainerId = 12002

    private var isTablet = false
    private var selectedTitle = "Бөлімді таңдаңыз"
    private var selectedDescription =
        "Ақпаратты көру үшін бөлімдер тізімінен біреуін таңдаңыз."

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        isTablet = resources.configuration.smallestScreenWidthDp >= 600

        selectedTitle = savedInstanceState?.getString("selected_title")
            ?: "Бөлімді таңдаңыз"

        selectedDescription = savedInstanceState?.getString("selected_description")
            ?: "Ақпаратты көру үшін бөлімдер тізімінен біреуін таңдаңыз."

        createLayout()

        if (savedInstanceState == null) {
            if (isTablet) {
                supportFragmentManager.beginTransaction()
                    .replace(masterContainerId, MasterFragment(), "MASTER")
                    .replace(
                        detailContainerId,
                        DetailFragment.newInstance(
                            selectedTitle,
                            selectedDescription
                        ),
                        "DETAIL"
                    )
                    .commit()
            } else {
                supportFragmentManager.beginTransaction()
                    .replace(masterContainerId, MasterFragment(), "MASTER")
                    .commit()
            }
        }
    }

    private fun createLayout() {

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(pageColor)
        }

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(16), dp(12), dp(16), dp(12))
            setBackgroundColor(Color.WHITE)
        }

        val back = TextView(this).apply {
            text = "← Артқа"
            textSize = 15f
            setTextColor(purple)
            setPadding(0, dp(8), dp(16), dp(8))
            setOnClickListener {
                onBackPressedDispatcher.onBackPressed()
            }
        }

        val heading = TextView(this).apply {
            text = "Master-Detail"
            textSize = 19f
            setTextColor(dark)
            setTypeface(null, android.graphics.Typeface.BOLD)
        }

        header.addView(back)
        header.addView(heading)

        root.addView(
            header,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(58)
            )
        )

        if (isTablet) {

            val content = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
            }

            val masterFrame = FrameLayout(this).apply {
                id = masterContainerId
                setBackgroundColor(pageColor)
            }

            val detailFrame = FrameLayout(this).apply {
                id = detailContainerId
                setBackgroundColor(pageColor)
            }

            content.addView(
                masterFrame,
                LinearLayout.LayoutParams(0, -1, 1f)
            )

            content.addView(
                detailFrame,
                LinearLayout.LayoutParams(0, -1, 1.4f)
            )

            root.addView(
                content,
                LinearLayout.LayoutParams(-1, 0, 1f)
            )

        } else {

            val masterFrame = FrameLayout(this).apply {
                id = masterContainerId
                setBackgroundColor(pageColor)
            }

            root.addView(
                masterFrame,
                LinearLayout.LayoutParams(-1, 0, 1f)
            )
        }

        setContentView(root)
    }

    override fun onItemSelected(
        title: String,
        description: String
    ) {

        selectedTitle = title
        selectedDescription = description

        val detail = DetailFragment.newInstance(
            title,
            description
        )

        if (isTablet) {

            supportFragmentManager.beginTransaction()
                .replace(detailContainerId, detail, "DETAIL")
                .commit()

        } else {

            supportFragmentManager.beginTransaction()
                .replace(masterContainerId, detail, "DETAIL")
                .addToBackStack("DETAIL")
                .commit()
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putString("selected_title", selectedTitle)
        outState.putString("selected_description", selectedDescription)
        super.onSaveInstanceState(outState)
    }
}