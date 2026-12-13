package com.example.saq

import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class InfoActivity : AppCompatActivity() {

    private val purple = Color.rgb(108, 60, 233)
    private val backgroundColor = Color.rgb(248, 246, 255)
    private val dark = Color.rgb(55, 48, 75)
    private val gray = Color.rgb(115, 108, 130)

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    private fun rounded(
        color: Int,
        radius: Int
    ): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }
    }

    private fun text(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) {
                setTypeface(null, Typeface.BOLD)
            }
            setLineSpacing(dp(4).toFloat(), 1f)
        }
    }

    private fun addSection(
        parent: LinearLayout,
        emoji: String,
        heading: String,
        description: String
    ) {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(16), dp(18), dp(16))
            background = rounded(Color.WHITE, 20)
        }

        val title = text(
            "$emoji  $heading",
            17f,
            purple,
            true
        )

        val body = text(
            description,
            14f,
            dark
        ).apply {
            setPadding(0, dp(10), 0, 0)
        }

        card.addView(title)
        card.addView(body)

        parent.addView(
            card,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = dp(13)
            }
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val emoji = intent.getStringExtra("emoji") ?: "💜"
        val title = intent.getStringExtra("title") ?: "Ата-анаға көмек"

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(backgroundColor)
        }

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(12), dp(20), dp(18))
        }

        val back = text("←  Артқа", 16f, purple, true)
        back.setPadding(0, dp(8), 0, dp(18))
        back.setOnClickListener {
            finish()
        }

        val heading = text(
            "$emoji  $title",
            24f,
            dark,
            true
        )

        header.addView(back)
        header.addView(heading)

        root.addView(header)

        val scroll = ScrollView(this)

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(5), dp(18), dp(24))
        }

        val banner = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(20), dp(20), dp(20))
            background = rounded(purple, 22)
        }

        banner.addView(
            text(
                "Құрметті ата-ана! 💜",
                20f,
                Color.WHITE,
                true
            )
        )

        banner.addView(
            text(
                "Балаңыздың қауіпсіздігі, көңіл күйі және " +
                        "сенімді ортасы — біздің ортақ мақсатымыз.",
                14f,
                Color.WHITE
            ).apply {
                setPadding(0, dp(10), 0, 0)
            }
        )

        content.addView(
            banner,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = dp(18)
            }
        )

        when (title.lowercase()) {

            "хабарландыру" -> {
                addSection(
                    content,
                    "🔔",
                    "Маңызды ескертулер",
                    "Балаңыздың қауіпсіздігіне қатысты маңызды " +
                            "ақпараттарды осы бөлімнен бақылай аласыз."
                )

                addSection(
                    content,
                    "🏫",
                    "Мектептегі жағдай",
                    "Балаңызбен күн сайын мектептегі жағдайы, " +
                            "сыныптастарымен қарым-қатынасы туралы сөйлесіңіз."
                )

                addSection(
                    content,
                    "💬",
                    "Ата-анаға кеңес",
                    "Балаңыздың мінез-құлқындағы өзгерістерге, " +
                            "көңіл күйіне және қарым-қатынасына назар аударыңыз."
                )

                addSection(
                    content,
                    "ℹ️",
                    "Ескерту",
                    "Бұл бөлім әзірге ақпараттық сипатта. " +
                            "Нақты push-хабарландырулар серверге қосылғанда жұмыс істейді."
                )
            }

            "құпиялық" -> {
                addSection(
                    content,
                    "🔒",
                    "Жеке мәліметтерді қорғау",
                    "Балаңыздың аты-жөні, байланыс деректері " +
                            "және басқа жеке ақпараттарын бөтен адамдарға бермеңіз."
                )

                addSection(
                    content,
                    "🤝",
                    "Сенімді қарым-қатынас",
                    "Балаңызға кез келген мәселені сізбен " +
                            "еркін бөлісе алатынын түсіндіріңіз."
                )

                addSection(
                    content,
                    "🛡️",
                    "Қауіпсіздік ережелері",
                    "Құпиясөзді ешкімге айтпауды, күмәнді " +
                            "сілтемелерге өтпеуді және интернетте жеке " +
                            "мәліметтерді жарияламауды үйретіңіз."
                )

                addSection(
                    content,
                    "ℹ️",
                    "Маңызды",
                    "Қосымшаның нақты деректерді сақтау және қорғау " +
                            "мүмкіндіктері қолданылған дерекқор мен серверге байланысты."
                )
            }

            "saq туралы" -> {
                addSection(
                    content,
                    "💜",
                    "SAQ жобасының мақсаты",
                    "SAQ — балаларды буллингтен қорғауға, " +
                            "қауіпсіз орта қалыптастыруға және ата-аналарға " +
                            "көмек көрсетуге арналған қосымша."
                )

                addSection(
                    content,
                    "👨‍👩‍👧",
                    "Ата-ананың рөлі",
                    "Балаңызды тыңдаңыз, оның сезімін бағалаңыз " +
                            "және қандай жағдай болса да қолдайтыныңызды көрсетіңіз."
                )

                addSection(
                    content,
                    "📚",
                    "Білім және қолдау",
                    "Қосымшада қауіпсіздік ережелері, пайдалы " +
                            "кеңестер және буллинг туралы ақпараттар берілген."
                )

                addSection(
                    content,
                    "🎯",
                    "Біздің мақсатымыз",
                    "Әр баланың өзін қауіпсіз сезінуіне, " +
                            "қорықпай көмек сұрауына жағдай жасау."
                )
            }

            "көмек" -> {
                addSection(
                    content,
                    "1️⃣",
                    "Баланы мұқият тыңдаңыз",
                    "Балаңызға сөзін бөлмей сөйлеуге мүмкіндік беріңіз. " +
                            "Оны кінәламаңыз және сезімін елемеңіз."
                )

                addSection(
                    content,
                    "2️⃣",
                    "Қолдау көрсетіңіз",
                    "«Сен кінәлі емессің», «Мен саған көмектесемін» " +
                            "деген сөздер арқылы балаға сенімділік беріңіз."
                )

                addSection(
                    content,
                    "3️⃣",
                    "Дәлелдерді сақтаңыз",
                    "Егер буллинг интернетте болса, хабарламалар мен " +
                            "скриншоттарды сақтап қойыңыз."
                )

                addSection(
                    content,
                    "4️⃣",
                    "Мектеппен байланысыңыз",
                    "Сынып жетекшісімен немесе мектеп әкімшілігімен " +
                            "сөйлесіп, мәселені бірге шешу жолын қарастырыңыз."
                )

                addSection(
                    content,
                    "5️⃣",
                    "Қажет болса көмек сұраңыз",
                    "Балаға қауіп төніп тұрса, Қазақстанда 112 " +
                            "нөміріне хабарласыңыз. Баланың психологиялық " +
                            "жағдайы нашарласа, маман көмегіне жүгініңіз."
                )
            }

            else -> {
                addSection(
                    content,
                    "💜",
                    "Ата-анаға арналған ақпарат",
                    "Балаңыздың қауіпсіздігіне бейжай қарамаңыз. " +
                            "Оны тыңдап, қолдап, қажет кезде көмек көрсетіңіз."
                )
            }
        }

        val bottomButton = TextView(this).apply {
            text = "←  Артқа қайту"
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            typeface = Typeface.DEFAULT_BOLD
            background = rounded(purple, 16)
            setPadding(dp(15), dp(15), dp(15), dp(15))
            setOnClickListener {
                finish()
            }
        }

        content.addView(
            bottomButton,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                topMargin = dp(5)
            }
        )

        scroll.addView(content)

        root.addView(
            scroll,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        setContentView(root)

        ViewCompat.setOnApplyWindowInsetsListener(root) { view, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )
            view.setPadding(
                0,
                bars.top,
                0,
                bars.bottom
            )
            insets
        }
    }
}