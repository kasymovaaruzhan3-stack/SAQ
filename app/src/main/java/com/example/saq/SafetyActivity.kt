package com.example.saq

import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SafetyActivity : AppCompatActivity() {

    private val purple = Color.rgb(108, 60, 233)
    private val bgColor = Color.rgb(248, 246, 255)
    private val dark = Color.rgb(55, 48, 75)
    private val gray = Color.GRAY

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bgColor)
        }

        val scroll = ScrollView(this).apply {
            isFillViewport = true
        }

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(15), dp(20), dp(25))
        }

        val back = TextView(this).apply {
            text = "←  Артқа"
            textSize = 16f
            setTextColor(purple)
            typeface = Typeface.DEFAULT_BOLD
            setPadding(0, dp(10), 0, dp(20))
            setOnClickListener { finish() }
        }
        content.addView(back)

        val title = TextView(this).apply {
            text = "🛡️ Қауіпсіздік"
            textSize = 27f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(purple)
        }
        content.addView(title)

        val subtitle = TextView(this).apply {
            text = "Өзіңді қорғауды үйрен. Сенің қауіпсіздігің маңызды!"
            textSize = 15f
            setTextColor(gray)
            setPadding(0, dp(8), 0, dp(22))
        }
        content.addView(subtitle)

        // Баннер
        val banner = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(22), dp(20), dp(22))
            background = shape(purple, 22)
        }

        val bannerTitle = TextView(this).apply {
            text = "Есіңде сақта! 💜"
            textSize = 22f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
        }

        val bannerText = TextView(this).apply {
            text = "Қорлыққа, кемсітуге және қорқытуға ешкімнің құқығы жоқ. Сен құрметке лайықсың!"
            textSize = 15f
            setTextColor(Color.WHITE)
            setPadding(0, dp(9), 0, 0)
        }

        banner.addView(bannerTitle)
        banner.addView(bannerText)

        content.addView(
            banner,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = dp(24)
            }
        )

        addSectionTitle(content, "Қауіпсіздік ережелері")

        addRule(
            content,
            "💜",
            "1. Өзіңді бағала",
            "Өзіңді ешкіммен салыстырма. Сенің пікірің, сезімің және жеке шекараң маңызды."
        )

        addRule(
            content,
            "🛑",
            "2. Қорлыққа үндеме",
            "Егер біреу сені қорқытса немесе кемсітсе, үндемей қалма. Сенетін ересек адамға айт."
        )

        addRule(
            content,
            "📱",
            "3. Интернетте сақ бол",
            "Жеке мәліметтеріңді, мекенжайыңды және құпиясөзіңді бейтаныс адамдарға жіберме."
        )

        addRule(
            content,
            "📸",
            "4. Дәлелдерді сақта",
            "Интернеттегі қорлау жағдайында хабарламалардың скриншоттарын сақтап қой."
        )

        addRule(
            content,
            "🤝",
            "5. Көмек сұраудан қорықпа",
            "Ата-анаңа, мұғаліміңе немесе сенетін адамға хабарлас. Көмек сұрау — батылдық."
        )

        addRule(
            content,
            "🌷",
            "6. Басқаларды құрметте",
            "Өзгелерге дөрекі сөз айтпа. Әр адам мейірім мен сыйластыққа лайық."
        )

        addSectionTitle(content, "Қиын жағдайда не істеу керек?")

        addActionCard(
            content,
            "🏫",
            "Мектептегі буллинг",
            "Мұғалімге, сынып жетекшісіне немесе мектеп психологына хабарла."
        ) {
            showInfo(
                "Мектептегі буллинг",
                "• Қауіпсіз жерге бар.\n\n" +
                        "• Сенімді мұғалімге айт.\n\n" +
                        "• Ата-анаңа хабарла.\n\n" +
                        "• Болған оқиғаны нақты түсіндір."
            )
        }

        addActionCard(
            content,
            "🌐",
            "Кибербуллинг",
            "Қорлайтын хабарламаларды сақтап, аккаунтты бұғатта."
        ) {
            showInfo(
                "Кибербуллинг",
                "• Қорлайтын хабарламаларға жауап беруге міндетті емессің.\n\n" +
                        "• Скриншоттарды сақта.\n\n" +
                        "• Аккаунтты бұғатта.\n\n" +
                        "• Платформаға шағым жібер.\n\n" +
                        "• Сенетін ересек адамға айт."
            )
        }

        addActionCard(
            content,
            "🆘",
            "Тікелей қауіп төнсе",
            "Қауіпсіз жерге барып, жедел көмекке хабарлас."
        ) {
            showInfo(
                "Шұғыл көмек",
                "Егер өзіңе немесе басқа адамға дәл қазір қауіп төніп тұрса:\n\n" +
                        "• Қауіпсіз жерге бар.\n\n" +
                        "• Қазақстанда 112 нөміріне хабарлас.\n\n" +
                        "• Полиция көмегі қажет болса, 102 нөміріне қоңырау шал.\n\n" +
                        "• Жаныңдағы сенімді ересек адамға айт."
            )
        }

        val footer = TextView(this).apply {
            text = "SAQ 💜 Сен жалғыз емессің!"
            textSize = 15f
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            setTextColor(purple)
            setPadding(0, dp(22), 0, dp(10))
        }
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

    private fun addSectionTitle(
        parent: LinearLayout,
        text: String
    ) {
        val heading = TextView(this).apply {
            this.text = text
            textSize = 19f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(dark)
            setPadding(0, dp(5), 0, dp(15))
        }
        parent.addView(heading)
    }

    private fun addRule(
        parent: LinearLayout,
        emoji: String,
        heading: String,
        description: String
    ) {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(15), dp(17), dp(15), dp(17))
            background = shape(Color.WHITE, 19)
            elevation = dp(2).toFloat()
        }

        val icon = TextView(this).apply {
            text = emoji
            textSize = 26f
            gravity = Gravity.CENTER
        }

        card.addView(
            icon,
            LinearLayout.LayoutParams(dp(42), dp(45))
        )

        val texts = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), 0, 0, 0)
        }

        val title = TextView(this).apply {
            text = heading
            textSize = 16f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(purple)
        }

        val detail = TextView(this).apply {
            text = description
            textSize = 14f
            setTextColor(dark)
            setPadding(0, dp(7), 0, 0)
        }

        texts.addView(title)
        texts.addView(detail)

        card.addView(
            texts,
            LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1f
            )
        )

        parent.addView(
            card,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = dp(12)
            }
        )
    }

    private fun addActionCard(
        parent: LinearLayout,
        emoji: String,
        heading: String,
        description: String,
        action: () -> Unit
    ) {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(15), dp(17), dp(15), dp(17))
            background = shape(Color.WHITE, 19)
            elevation = dp(2).toFloat()
            isClickable = true
            isFocusable = true
            setOnClickListener { action() }
        }

        val icon = TextView(this).apply {
            text = emoji
            textSize = 27f
            gravity = Gravity.CENTER
        }

        card.addView(
            icon,
            LinearLayout.LayoutParams(dp(42), dp(45))
        )

        val texts = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), 0, 0, 0)
        }

        val title = TextView(this).apply {
            text = heading
            textSize = 16f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(purple)
        }

        val detail = TextView(this).apply {
            text = description
            textSize = 14f
            setTextColor(dark)
            setPadding(0, dp(7), 0, 0)
        }

        texts.addView(title)
        texts.addView(detail)

        card.addView(
            texts,
            LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1f
            )
        )

        val arrow = TextView(this).apply {
            text = "›"
            textSize = 26f
            setTextColor(purple)
        }
        card.addView(arrow)

        parent.addView(
            card,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = dp(12)
            }
        )
    }

    private fun showInfo(title: String, message: String) {
        AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton("Түсінікті", null)
            .show()
    }

    private fun shape(color: Int, radius: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }
    }
}