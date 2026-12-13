package com.example.saq

import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment

class DynamicFragmentActivity : AppCompatActivity() {

    private val purple = Color.rgb(108, 60, 233)
    private val dark = Color.rgb(55, 48, 75)
    private val backgroundColor = Color.rgb(248, 246, 255)

    private val containerId = 13001

    private lateinit var statusText: TextView

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        createLayout()

        if (savedInstanceState == null) {
            updateStatus("Fragment қосу үшін ADD батырмасын басыңыз.")
        } else {
            updateStatus()
        }
    }

    private fun createLayout() {

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(12), dp(16), dp(16))
            setBackgroundColor(backgroundColor)
        }

        val back = TextView(this).apply {
            text = "← Артқа"
            textSize = 16f
            setTextColor(purple)
            setPadding(0, dp(8), 0, dp(12))

            setOnClickListener {
                finish()
            }
        }

        val heading = TextView(this).apply {
            text = "Dynamic Fragments"
            textSize = 23f
            setTextColor(dark)
            setTypeface(null, Typeface.BOLD)
        }

        val description = TextView(this).apply {
            text = "Fragment-терді динамикалық басқару"
            textSize = 14f
            setTextColor(Color.GRAY)
            setPadding(0, dp(5), 0, dp(15))
        }

        root.addView(back)
        root.addView(heading)
        root.addView(description)

        statusText = TextView(this).apply {
            textSize = 13f
            setTextColor(dark)
            setPadding(dp(12), dp(12), dp(12), dp(12))
            background = roundedBackground(Color.WHITE, 14)
        }

        root.addView(
            statusText,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = dp(12)
            }
        )

        val addButton = createButton("ADD — Қосу")
        val replaceButton = createButton("REPLACE — Ауыстыру")
        val removeButton = createButton("REMOVE — Жою")
        val backStackButton = createButton("BACK STACK — Қайту")
        val nestedButton = createButton("NESTED — Ішкі Fragment")

        root.addView(addButton)
        root.addView(replaceButton)
        root.addView(removeButton)
        root.addView(backStackButton)
        root.addView(nestedButton)

        val fragmentContainer = FrameLayout(this).apply {
            id = containerId
            background = roundedBackground(Color.WHITE, 18)
        }

        root.addView(
            fragmentContainer,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            ).apply {
                topMargin = dp(12)
            }
        )

        setContentView(root)

        addButton.setOnClickListener {
            addFragment()
        }

        replaceButton.setOnClickListener {
            replaceFragment()
        }

        removeButton.setOnClickListener {
            removeFragment()
        }

        backStackButton.setOnClickListener {
            goBackStack()
        }

        nestedButton.setOnClickListener {
            openNestedFragment()
        }
    }

    private fun createButton(textValue: String): Button {
        return Button(this).apply {
            text = textValue
            textSize = 12f
            isAllCaps = false
            setTextColor(Color.WHITE)
            background = roundedBackground(purple, 12)

            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                dp(48)
            ).apply {
                bottomMargin = dp(7)
            }
        }
    }

    private fun roundedBackground(
        color: Int,
        radius: Int
    ): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }
    }

    private fun addFragment() {

        val fragment = DynamicContentFragment.newInstance(
            "ADD операциясы",
            "Жаңа Fragment экранға қосылды. Бұл ADD операциясының мысалы."
        )

        supportFragmentManager.beginTransaction()
            .add(containerId, fragment)
            .addToBackStack("ADD")
            .commit()

        updateStatus("ADD: жаңа Fragment қосылды.")
    }

    private fun replaceFragment() {

        val fragment = DynamicContentFragment.newInstance(
            "REPLACE операциясы",
            "Алдыңғы Fragment жаңа Fragment-пен ауыстырылды."
        )

        supportFragmentManager.beginTransaction()
            .replace(containerId, fragment)
            .addToBackStack("REPLACE")
            .commit()

        updateStatus("REPLACE: Fragment ауыстырылды.")
    }

    private fun removeFragment() {

        val fragment = supportFragmentManager
            .findFragmentById(containerId)

        if (fragment == null) {
            Toast.makeText(
                this,
                "Жоятын Fragment жоқ",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        supportFragmentManager.beginTransaction()
            .remove(fragment)
            .addToBackStack("REMOVE")
            .commit()

        updateStatus("REMOVE: Fragment жойылды.")
    }

    private fun goBackStack() {

        if (supportFragmentManager.backStackEntryCount > 0) {
            supportFragmentManager.popBackStack()
            updateStatus("BACK STACK: алдыңғы күйге қайту орындалды.")
        } else {
            Toast.makeText(
                this,
                "Back Stack бос",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun openNestedFragment() {

        val fragment = supportFragmentManager
            .findFragmentById(containerId)

        if (fragment is DynamicContentFragment) {
            fragment.openNestedFragment()
            updateStatus("NESTED: ішкі Fragment қосылды.")
        } else {
            Toast.makeText(
                this,
                "Алдымен ADD батырмасын басыңыз",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun updateStatus(message: String? = null) {

        val count = supportFragmentManager.backStackEntryCount

        statusText.text = message
            ?: "Fragment Back Stack саны: $count"
    }
}


// Негізгі динамикалық Fragment
class DynamicContentFragment : Fragment() {

    companion object {
        private const val ARG_TITLE = "dynamic_title"
        private const val ARG_MESSAGE = "dynamic_message"

        private const val NESTED_CONTAINER_ID = 13002

        fun newInstance(
            title: String,
            message: String
        ): DynamicContentFragment {

            return DynamicContentFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_TITLE, title)
                    putString(ARG_MESSAGE, message)
                }
            }
        }
    }

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    fun openNestedFragment() {

        val nested = NestedInfoFragment()

        childFragmentManager.beginTransaction()
            .replace(NESTED_CONTAINER_ID, nested)
            .addToBackStack("NESTED_FRAGMENT")
            .commit()
    }

    override fun onCreateView(
        inflater: android.view.LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val root = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(18), dp(18), dp(18), dp(18))
            setBackgroundColor(Color.WHITE)
        }

        val title = TextView(requireContext()).apply {
            text = arguments?.getString(ARG_TITLE) ?: "Fragment"
            textSize = 21f
            setTextColor(Color.rgb(108, 60, 233))
            setTypeface(null, Typeface.BOLD)
            gravity = Gravity.CENTER
        }

        val message = TextView(requireContext()).apply {
            text = arguments?.getString(ARG_MESSAGE) ?: ""
            textSize = 14f
            setTextColor(Color.rgb(55, 48, 75))
            gravity = Gravity.CENTER
            setPadding(0, dp(12), 0, dp(12))
        }

        val nestedContainer = FrameLayout(requireContext()).apply {
            id = NESTED_CONTAINER_ID
        }

        root.addView(title)
        root.addView(message)

        root.addView(
            nestedContainer,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                dp(180)
            )
        )

        return root
    }
}


// Ішкі Fragment
class NestedInfoFragment : Fragment() {

    override fun onCreateView(
        inflater: android.view.LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        return TextView(requireContext()).apply {
            text = "💜 Ішкі Fragment\n\nБұл Fragment басқа Fragment ішінде орналасқан.\n\nNESTED FRAGMENT іске қосылды!"
            textSize = 17f
            gravity = Gravity.CENTER
            setTextColor(Color.rgb(55, 48, 75))
            setPadding(16, 16, 16, 16)
            setBackgroundColor(Color.rgb(248, 246, 255))
        }
    }
}