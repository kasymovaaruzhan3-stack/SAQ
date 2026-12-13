package com.example.saq

import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment

class SafetyTipFragment : Fragment() {

    private val purple = Color.rgb(108, 60, 233)
    private val dark = Color.rgb(55, 48, 75)
    private val gray = Color.rgb(115, 108, 130)

    companion object {
        private const val ARG_TITLE = "fragment_title"
        private const val ARG_MESSAGE = "fragment_message"

        fun newInstance(
            title: String,
            message: String
        ): SafetyTipFragment {

            return SafetyTipFragment().apply {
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

    override fun onCreateView(
        inflater: android.view.LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val title = arguments?.getString(ARG_TITLE)
            ?: "Қауіпсіздік кеңесі"

        val message = arguments?.getString(ARG_MESSAGE)
            ?: "Өзіңді қорғау маңызды!"

        val card = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(17), dp(16), dp(17), dp(16))

            background = GradientDrawable().apply {
                setColor(Color.WHITE)
                cornerRadius = dp(18).toFloat()
            }

            elevation = dp(2).toFloat()
        }

        val icon = TextView(requireContext()).apply {
            text = "💜"
            textSize = 25f
            gravity = Gravity.CENTER_VERTICAL
        }

        val heading = TextView(requireContext()).apply {
            text = title
            textSize = 16f
            setTextColor(purple)
            setTypeface(null, Typeface.BOLD)
            setPadding(0, dp(7), 0, dp(6))
        }

        val description = TextView(requireContext()).apply {
            text = message
            textSize = 14f
            setTextColor(dark)
            setLineSpacing(dp(3).toFloat(), 1f)
        }

        val label = TextView(requireContext()).apply {
            text = "SAQ | Қауіпсіз кеңістік"
            textSize = 11f
            setTextColor(gray)
            setPadding(0, dp(12), 0, 0)
        }

        card.addView(icon)
        card.addView(heading)
        card.addView(description)
        card.addView(label)

        return card
    }
}