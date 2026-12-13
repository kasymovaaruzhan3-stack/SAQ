package com.example.saq

import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SafeTypeActivity : AppCompatActivity() {

    private val purple = Color.rgb(108, 60, 233)
    private val backgroundColor = Color.rgb(248, 246, 255)
    private val dark = Color.rgb(55, 48, 75)
    private val green = Color.rgb(35, 150, 100)
    private val red = Color.rgb(220, 65, 85)

    private lateinit var textInput: EditText
    private lateinit var resultText: TextView

    private val badWords = listOf(
        "ақымақ",
        "топас",
        "жексұрын",
        "идиот",
        "мал",
        "оңбаған",
        "надан",
        "құтырған"
    )

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    private fun rounded(color: Int, radius: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(backgroundColor)
        }

        val scroll = ScrollView(this)

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(15), dp(18), dp(25))
        }

        val back = TextView(this).apply {
            text = "←  Артқа"
            textSize = 15f
            setTextColor(purple)
            typeface = Typeface.DEFAULT_BOLD
            setPadding(0, dp(8), 0, dp(18))
            setOnClickListener { finish() }
        }

        val title = TextView(this).apply {
            text = "🛡️ Қауіпсіз мәтін"
            textSize = 25f
            setTextColor(purple)
            typeface = Typeface.DEFAULT_BOLD
        }

        val subtitle = TextView(this).apply {
            text = "Жазған мәтініңді тексеріп көр!"
            textSize = 14f
            setTextColor(Color.GRAY)
            setPadding(0, dp(7), 0, dp(18))
        }

        val infoCard = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(18), dp(18), dp(18))
            background = rounded(Color.WHITE, 22)
            elevation = dp(2).toFloat()
        }

        val infoTitle = TextView(this).apply {
            text = "💜 Бұл бөлім не үшін керек?"
            textSize = 17f
            setTextColor(dark)
            typeface = Typeface.DEFAULT_BOLD
        }

        val infoDescription = TextView(this).apply {
            text = "Мұнда мәтініңді қорлайтын сөздерге " +
                    "тексере аласың. Біз бір-бірімізге " +
                    "мейірімді болуды қолдаймыз!"
            textSize = 14f
            setTextColor(Color.GRAY)
            setPadding(0, dp(10), 0, 0)
        }

        infoCard.addView(infoTitle)
        infoCard.addView(infoDescription)

        val inputTitle = TextView(this).apply {
            text = "✍️ Мәтініңді енгіз"
            textSize = 17f
            setTextColor(dark)
            typeface = Typeface.DEFAULT_BOLD
            setPadding(0, dp(22), 0, dp(10))
        }

        textInput = EditText(this).apply {
            hint = "Мәтінді осында жаз..."
            textSize = 15f
            minLines = 4
            gravity = Gravity.TOP
            setPadding(dp(15), dp(14), dp(15), dp(14))
            setTextColor(dark)
            background = rounded(Color.WHITE, 18)
        }

        val checkButton = Button(this).apply {
            text = "🔍  Мәтінді тексеру"
            textSize = 15f
            isAllCaps = false
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            background = rounded(purple, 18)
            elevation = 0f
        }

        resultText = TextView(this).apply {
            textSize = 15f
            setTextColor(dark)
            setPadding(dp(16), dp(16), dp(16), dp(16))
            background = rounded(Color.WHITE, 18)
            visibility = android.view.View.GONE
        }

        val tipCard = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(17), dp(17), dp(17), dp(17))
            background = rounded(Color.WHITE, 20)
        }

        val tipTitle = TextView(this).apply {
            text = "🌷 SAQ кеңесі"
            textSize = 16f
            setTextColor(purple)
            typeface = Typeface.DEFAULT_BOLD
        }

        val tipText = TextView(this).apply {
            text = "Сөздеріңмен адамдарға қуаныш сыйла. " +
                    "Әр адам құрмет пен мейірімге лайық!"
            textSize = 14f
            setTextColor(dark)
            setPadding(0, dp(8), 0, 0)
        }

        tipCard.addView(tipTitle)
        tipCard.addView(tipText)

        content.addView(back)
        content.addView(title)
        content.addView(subtitle)
        content.addView(infoCard)
        content.addView(inputTitle)
        content.addView(
            textInput,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                dp(135)
            )
        )

        content.addView(
            checkButton,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                dp(55)
            ).apply {
                topMargin = dp(15)
                bottomMargin = dp(15)
            }
        )

        content.addView(
            resultText,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = dp(15)
            }
        )

        content.addView(tipCard)

        scroll.addView(content)

        root.addView(
            scroll,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        )

        setContentView(root)

        ViewCompat.setOnApplyWindowInsetsListener(root) { view, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )
            view.setPadding(0, bars.top, 0, bars.bottom)
            insets
        }

        ViewCompat.requestApplyInsets(root)

        checkButton.setOnClickListener {
            checkText()
        }
    }

    private fun checkText() {
        val text = textInput.text.toString().trim()

        if (text.isEmpty()) {
            textInput.error = "Алдымен мәтін енгіз!"
            return
        }

        val words = text.lowercase()
            .replace(Regex("[^а-яәіңғүұқөһa-z0-9\\s]"), " ")
            .split(Regex("\\s+"))

        val foundWords = words.filter { word ->
            badWords.contains(word)
        }.distinct()

        if (foundWords.isNotEmpty()) {
            resultText.text =
                "⚠️ Қорлайтын сөздер анықталды!\n\n" +
                        "Табылған сөздер: ${foundWords.joinToString(", ")}\n\n" +
                        "Мәтінді қайта қарап, ренжітетін сөздерді " +
                        "алып тастағаның дұрыс. 💜"

            resultText.setTextColor(red)
            resultText.background = rounded(
                Color.rgb(255, 238, 240),
                18
            )
        } else {
            resultText.text =
                "✅ Керемет! Тексерілген сөздер тізімінен " +
                        "қорлайтын сөз табылмады.\n\n" +
                        "Мейірімді сөздерді қолдануды жалғастыр! 💜"

            resultText.setTextColor(green)
            resultText.background = rounded(
                Color.rgb(232, 250, 240),
                18
            )
        }

        resultText.visibility = android.view.View.VISIBLE
    }
}