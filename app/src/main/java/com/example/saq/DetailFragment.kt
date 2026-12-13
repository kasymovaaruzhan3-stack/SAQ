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

class DetailFragment : Fragment() {

    private val purple = Color.rgb(108, 60, 233)
    private val dark = Color.rgb(55, 48, 75)
    private val gray = Color.rgb(115, 108, 130)

    companion object {
        private const val ARG_TITLE = "detail_title"
        private const val ARG_DESCRIPTION = "detail_description"

        fun newInstance(
            title: String,
            description: String
        ): DetailFragment {
            return DetailFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_TITLE, title)
                    putString(ARG_DESCRIPTION, description)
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
            ?: "Бөлімді таңдаңыз"

        val description = arguments?.getString(ARG_DESCRIPTION)
            ?: "Ақпаратты көру үшін сол жақтағы тізімнен бөлім таңдаңыз."

        val root = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.TOP
            setPadding(dp(20), dp(20), dp(20), dp(20))
            setBackgroundColor(Color.rgb(248, 246, 255))
        }

        val card = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(22), dp(20), dp(22))

            background = GradientDrawable().apply {
                setColor(Color.WHITE)
                cornerRadius = dp(20).toFloat()
            }

            elevation = dp(3).toFloat()
        }

        val icon = TextView(requireContext()).apply {
            text = "💜"
            textSize = 34f
            gravity = Gravity.CENTER
        }

        val heading = TextView(requireContext()).apply {
            text = title
            textSize = 21f
            setTextColor(purple)
            setTypeface(null, Typeface.BOLD)
            setPadding(0, dp(14), 0, dp(12))
        }

        val divider = View(requireContext()).apply {
            setBackgroundColor(Color.rgb(230, 224, 245))
        }

        val descriptionText = TextView(requireContext()).apply {
            text = description
            textSize = 16f
            setTextColor(dark)
            setLineSpacing(dp(5).toFloat(), 1f)
            setPadding(0, dp(16), 0, dp(16))
        }

        val footer = TextView(requireContext()).apply {
            text = "SAQ • Қауіпсіз кеңістік"
            textSize = 12f
            setTextColor(gray)
            gravity = Gravity.END
        }

        card.addView(icon)
        card.addView(heading)

        card.addView(
            divider,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                dp(1)
            )
        )

        card.addView(descriptionText)
        card.addView(footer)

        root.addView(
            card,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        return root
    }
}