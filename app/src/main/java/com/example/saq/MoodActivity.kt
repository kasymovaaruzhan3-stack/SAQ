package com.example.saq

import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MoodActivity : AppCompatActivity() {

    private val purple = Color.rgb(108, 60, 233)
    private val background = Color.rgb(248, 246, 255)
    private val dark = Color.rgb(55, 48, 75)

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setBackgroundColor(background)

        val scroll = ScrollView(this)
        scroll.isFillViewport = true

        val content = LinearLayout(this)
        content.orientation = LinearLayout.VERTICAL
        content.setPadding(dp(20), dp(15), dp(20), dp(25))

        val back = TextView(this)
        back.text = "←  Артқа"
        back.textSize = 16f
        back.typeface = Typeface.DEFAULT_BOLD
        back.setTextColor(purple)
        back.setPadding(0, dp(10), 0, dp(20))
        back.setOnClickListener { finish() }

        content.addView(back)

        val title = TextView(this)
        title.text = "💜 Менің көңіл күйім"
        title.textSize = 26f
        title.typeface = Typeface.DEFAULT_BOLD
        title.setTextColor(purple)

        content.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "Бүгін өзіңді қалай сезініп тұрсың?"
        subtitle.textSize = 16f
        subtitle.setTextColor(Color.GRAY)
        subtitle.setPadding(0, dp(8), 0, dp(22))

        content.addView(subtitle)

        val banner = LinearLayout(this)
        banner.orientation = LinearLayout.VERTICAL
        banner.setPadding(dp(20), dp(20), dp(20), dp(20))
        banner.background = shape(purple, 22)

        val bannerTitle = TextView(this)
        bannerTitle.text = "Сенің сезімдерің маңызды! 💜"
        bannerTitle.textSize = 20f
        bannerTitle.typeface = Typeface.DEFAULT_BOLD
        bannerTitle.setTextColor(Color.WHITE)

        val bannerText = TextView(this)
        bannerText.text =
            "Қандай көңіл күйде болсаң да, өзіңе мейірімді бол."
        bannerText.textSize = 14f
        bannerText.setTextColor(Color.WHITE)
        bannerText.setPadding(0, dp(8), 0, 0)

        banner.addView(bannerTitle)
        banner.addView(bannerText)

        content.addView(
            banner,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = dp(25)
            }
        )

        val sectionTitle = TextView(this)
        sectionTitle.text = "Көңіл күйіңді таңда"
        sectionTitle.textSize = 20f
        sectionTitle.typeface = Typeface.DEFAULT_BOLD
        sectionTitle.setTextColor(dark)
        sectionTitle.setPadding(0, 0, 0, dp(15))

        content.addView(sectionTitle)

        val resultCard = LinearLayout(this)
        resultCard.orientation = LinearLayout.VERTICAL
        resultCard.setPadding(dp(18), dp(18), dp(18), dp(18))
        resultCard.background = shape(Color.WHITE, 20)
        resultCard.elevation = dp(3).toFloat()
        resultCard.visibility = LinearLayout.GONE

        val resultTitle = TextView(this)
        resultTitle.textSize = 19f
        resultTitle.typeface = Typeface.DEFAULT_BOLD
        resultTitle.setTextColor(purple)

        val resultText = TextView(this)
        resultText.textSize = 15f
        resultText.setTextColor(dark)
        resultText.setPadding(0, dp(10), 0, 0)

        resultCard.addView(resultTitle)
        resultCard.addView(resultText)

        val moods = listOf(
            Triple(
                "😊",
                "Көңілдімін",
                "Керемет! Осы қуанышыңды сақта. Жақындарыңмен жақсы сәттеріңді бөліс! 💜"
            ),
            Triple(
                "😌",
                "Сабырлымын",
                "Өте жақсы! Өзіңе уақыт бөліп, осы тыныштықты бағала. 🌷"
            ),
            Triple(
                "😔",
                "Көңілсізбін",
                "Көңілсіз болу — қалыпты жағдай. Өзіңе уақыт бер. Сен жалғыз емессің. 💜"
            ),
            Triple(
                "😡",
                "Ашулымын",
                "Терең тыныс алып көр. Сезіміңді сөзбен жеткізуге тырыс. Бәрі біртіндеп реттеледі."
            ),
            Triple(
                "😰",
                "Мазасызбын",
                "Асықпа. Баяу тыныс ал. Сенетін адамыңмен сөйлесіп, қолдау сұрауыңа болады. 💜"
            ),
            Triple(
                "🥰",
                "Бақыттымын",
                "Қандай керемет! Бақытты сәттерің көп болсын. Жақсылығың айналаңа таралсын! 💜"
            )
        )

        moods.forEach { mood ->

            val card = LinearLayout(this)
            card.orientation = LinearLayout.HORIZONTAL
            card.gravity = Gravity.CENTER_VERTICAL
            card.setPadding(dp(17), dp(15), dp(17), dp(15))
            card.background = shape(Color.WHITE, 20)
            card.elevation = dp(3).toFloat()

            val emoji = TextView(this)
            emoji.text = mood.first
            emoji.textSize = 32f
            emoji.gravity = Gravity.CENTER

            card.addView(
                emoji,
                LinearLayout.LayoutParams(dp(50), dp(50))
            )

            val name = TextView(this)
            name.text = mood.second
            name.textSize = 16f
            name.typeface = Typeface.DEFAULT_BOLD
            name.setTextColor(dark)
            name.setPadding(dp(12), 0, 0, 0)

            card.addView(
                name,
                LinearLayout.LayoutParams(
                    0,
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    1f
                )
            )

            val arrow = TextView(this)
            arrow.text = "›"
            arrow.textSize = 28f
            arrow.setTextColor(purple)
            card.addView(arrow)

            card.setOnClickListener {
                resultTitle.text = "${mood.first}  ${mood.second}"
                resultText.text = mood.third
                resultCard.visibility = LinearLayout.VISIBLE
            }

            content.addView(
                card,
                LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = dp(12)
                }
            )
        }

        content.addView(
            resultCard,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                topMargin = dp(10)
            }
        )

        val footer = TextView(this)
        footer.text = "SAQ 💜 Сенің көңіл күйің маңызды!"
        footer.textSize = 14f
        footer.typeface = Typeface.DEFAULT_BOLD
        footer.gravity = Gravity.CENTER
        footer.setTextColor(purple)
        footer.setPadding(0, dp(25), 0, dp(10))

        content.addView(footer)

        scroll.addView(content)
        root.addView(scroll)

        setContentView(root)

        ViewCompat.setOnApplyWindowInsetsListener(root) { view, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )
            view.setPadding(0, bars.top, 0, bars.bottom)
            insets
        }

        ViewCompat.requestApplyInsets(root)
    }

    private fun shape(color: Int, radius: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }
    }
}