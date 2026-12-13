package com.example.saq

import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.fragment.app.Fragment

class MasterFragment : Fragment() {

    interface OnItemSelectedListener {
        fun onItemSelected(
            title: String,
            description: String
        )
    }

    private var listener: OnItemSelectedListener? = null

    private val purple = Color.rgb(108, 60, 233)
    private val dark = Color.rgb(55, 48, 75)
    private val gray = Color.rgb(115, 108, 130)
    private val pageColor = Color.rgb(248, 246, 255)

    private data class Section(
        val emoji: String,
        val title: String,
        val description: String
    )

    private val sections = listOf(
        Section(
            "🛡",
            "Қауіпсіздік",
            "Өзіңді қорғау ережелері мен қауіпсіз орта қалыптастыру жолдары."
        ),
        Section(
            "📋",
            "Буллинг туралы",
            "Буллингтің белгілері, себептері және оның алдын алу жолдары."
        ),
        Section(
            "💜",
            "Психологиялық қолдау",
            "Қиын жағдайда өзіңді қалай сезіну және көмек сұрау туралы кеңестер."
        ),
        Section(
            "👨‍👩‍👧",
            "Ата-ана қолдауы",
            "Ата-ананың баланы тыңдауы, түсінуі және қолдауы туралы ақпарат."
        ),
        Section(
            "📱",
            "Кибербуллинг",
            "Интернеттегі қорлау мен қауіптен қорғану жолдары."
        ),
        Section(
            "📞",
            "Көмек алу",
            "Қауіп туындаған жағдайда сенімді ересек адамға немесе тиісті қызметке жүгіну."
        )
    )

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)

        listener = context as? OnItemSelectedListener
            ?: throw IllegalStateException(
                "Activity MasterFragment.OnItemSelectedListener интерфейсін іске асыруы керек"
            )
    }

    override fun onDetach() {
        super.onDetach()
        listener = null
    }

    override fun onCreateView(
        inflater: android.view.LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val root = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(16), dp(16), dp(16))
            setBackgroundColor(pageColor)
        }

        val heading = TextView(requireContext()).apply {
            text = "Бөлімдер 📚"
            textSize = 22f
            setTextColor(dark)
            setTypeface(null, Typeface.BOLD)
            setPadding(0, 0, 0, dp(8))
        }

        val subtitle = TextView(requireContext()).apply {
            text = "Ақпарат алу үшін бөлімді таңдаңыз"
            textSize = 13f
            setTextColor(gray)
            setPadding(0, 0, 0, dp(14))
        }

        root.addView(heading)
        root.addView(subtitle)

        val scrollView = ScrollView(requireContext()).apply {
            isFillViewport = true
        }

        val listContainer = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL
        }

        for (section in sections) {

            val card = LinearLayout(requireContext()).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(dp(14), dp(17), dp(14), dp(17))

                background = GradientDrawable().apply {
                    setColor(Color.WHITE)
                    cornerRadius = dp(16).toFloat()
                }

                elevation = dp(2).toFloat()
                isClickable = true
                isFocusable = true
            }

            val icon = TextView(requireContext()).apply {
                text = section.emoji
                textSize = 27f
                gravity = Gravity.CENTER
            }

            val title = TextView(requireContext()).apply {
                text = section.title
                textSize = 15f
                setTextColor(dark)
                setTypeface(null, Typeface.BOLD)
                setPadding(dp(12), 0, 0, 0)
            }

            card.addView(
                icon,
                LinearLayout.LayoutParams(dp(42), dp(45))
            )

            card.addView(
                title,
                LinearLayout.LayoutParams(
                    0,
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    1f
                )
            )

            card.setOnClickListener {
                listener?.onItemSelected(
                    section.title,
                    section.description
                )
            }

            val params = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )

            params.bottomMargin = dp(10)

            listContainer.addView(card, params)
        }

        scrollView.addView(
            listContainer,
            ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        root.addView(
            scrollView,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        return root
    }
}