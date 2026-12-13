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

class AcademyActivity : AppCompatActivity() {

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

        // Артқа қайту
        val back = TextView(this)
        back.text = "←  Артқа"
        back.textSize = 16f
        back.typeface = Typeface.DEFAULT_BOLD
        back.setTextColor(purple)
        back.setPadding(0, dp(10), 0, dp(20))
        back.setOnClickListener { finish() }

        content.addView(back)

        // Тақырып
        val title = TextView(this)
        title.text = "📚 SAQ Academy"
        title.textSize = 27f
        title.typeface = Typeface.DEFAULT_BOLD
        title.setTextColor(purple)

        content.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "Буллинг туралы білім алып, өзіңді қорғауды үйрен!"
        subtitle.textSize = 15f
        subtitle.setTextColor(Color.GRAY)
        subtitle.setPadding(0, dp(8), 0, dp(20))

        content.addView(subtitle)

        // Баннер
        val banner = LinearLayout(this)
        banner.orientation = LinearLayout.VERTICAL
        banner.setPadding(dp(20), dp(20), dp(20), dp(20))
        banner.background = shape(purple, 22)

        val bannerTitle = TextView(this)
        bannerTitle.text = "Білім — қорғаның! 💜"
        bannerTitle.textSize = 22f
        bannerTitle.typeface = Typeface.DEFAULT_BOLD
        bannerTitle.setTextColor(Color.WHITE)

        val bannerText = TextView(this)
        bannerText.text =
            "Өзіңді және достарыңды буллингтен қорғаудың жолдарын үйрен."
        bannerText.textSize = 15f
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

        // Сабақтар тақырыбы
        val sectionTitle = TextView(this)
        sectionTitle.text = "Оқу сабақтары"
        sectionTitle.textSize = 21f
        sectionTitle.typeface = Typeface.DEFAULT_BOLD
        sectionTitle.setTextColor(dark)
        sectionTitle.setPadding(0, 0, 0, dp(15))

        content.addView(sectionTitle)

        // Сабақтар
        val lessons = listOf(
            Triple(
                "📘",
                "1. Буллинг дегеніміз не?",
                """
                Буллинг — бір адамды немесе топты жүйелі түрде қорлау, кемсіту немесе қысым көрсету.

                Буллингтің белгілері:
                • Мазақ ету
                • Қорқыту
                • Кемсіту
                • Әдейі шеттету

                Есіңде болсын: буллингке ешкім кінәлі емес. Көмек сұраудан қорықпа!
                """.trimIndent()
            ),

            Triple(
                "🛡️",
                "2. Буллинг түрлері",
                """
                Буллингтің негізгі түрлері:

                1. Физикалық — ұру, итеру, заттарын тартып алу.

                2. Вербалды — балағаттау, мазақ ету, қорлау.

                3. Әлеуметтік — достарынан бөлу, әдейі шеттету.

                4. Кибербуллинг — интернет арқылы қорлау.
                """.trimIndent()
            ),

            Triple(
                "📱",
                "3. Кибербуллинг дегеніміз не?",
                """
                Кибербуллинг — интернетте, әлеуметтік желілерде немесе мессенджерлерде адамды қорлау.

                Одан қорғану жолдары:

                • Қорлайтын хабарламаларды сақта.
                • Қорлаушыны бұғатта.
                • Жеке мәліметтеріңді жариялама.
                • Сенімді ересек адамға айт.
                • Қажет болса, шағым жібер.
                """.trimIndent()
            ),

            Triple(
                "🤝",
                "4. Буллинг кезінде не істеу керек?",
                """
                Егер сені қорлап жатса:

                1. Сабыр сақтауға тырыс.
                2. Қауіпсіз жерге бар.
                3. Сенімді мұғалімге немесе ата-анаңа айт.
                4. Болған жағдайды жасырма.
                5. Қажет болса, мектеп психологына жүгін.

                Көмек сұрау — әлсіздік емес!
                """.trimIndent()
            ),

            Triple(
                "💜",
                "5. Досыңа қалай көмектесуге болады?",
                """
                Егер досың буллингке тап болса:

                • Оны мұқият тыңда.
                • Оған қолдау көрсет.
                • Оны кінәлама.
                • Жалғыз қалдырма.
                • Сенімді ересек адамға бірге хабарлас.

                Бір-бірімізге көмектесейік! 💜
                """.trimIndent()
            ),

            Triple(
                "🌐",
                "6. Қауіпсіз интернет ережелері",
                """
                Интернетте қауіпсіз болу үшін:

                • Құпиясөзіңді ешкімге берме.
                • Бейтаныс адамдарға жеке мәлімет жіберме.
                • Күмәнді сілтемелерді ашпа.
                • Қорлайтын хабарламаларға жауап беруге міндетті емессің.
                • Әлеуметтік желілердегі құпиялық баптауларын қолдан.
                """.trimIndent()
            )
        )

        lessons.forEach { lesson ->

            val card = LinearLayout(this)
            card.orientation = LinearLayout.HORIZONTAL
            card.gravity = Gravity.CENTER_VERTICAL
            card.setPadding(dp(17), dp(17), dp(17), dp(17))
            card.background = shape(Color.WHITE, 20)
            card.elevation = dp(3).toFloat()

            val icon = TextView(this)
            icon.text = lesson.first
            icon.textSize = 29f
            icon.gravity = Gravity.CENTER

            card.addView(
                icon,
                LinearLayout.LayoutParams(
                    dp(48),
                    dp(48)
                )
            )

            val textLayout = LinearLayout(this)
            textLayout.orientation = LinearLayout.VERTICAL
            textLayout.setPadding(dp(12), 0, 0, 0)

            val lessonTitle = TextView(this)
            lessonTitle.text = lesson.second
            lessonTitle.textSize = 15f
            lessonTitle.typeface = Typeface.DEFAULT_BOLD
            lessonTitle.setTextColor(dark)

            val lessonSubtitle = TextView(this)
            lessonSubtitle.text = "Сабақты оқу  →"
            lessonSubtitle.textSize = 13f
            lessonSubtitle.setTextColor(purple)
            lessonSubtitle.setPadding(0, dp(6), 0, 0)

            textLayout.addView(lessonTitle)
            textLayout.addView(lessonSubtitle)

            card.addView(
                textLayout,
                LinearLayout.LayoutParams(
                    0,
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    1f
                )
            )

            card.setOnClickListener {
                AlertDialog.Builder(this)
                    .setTitle(lesson.second)
                    .setMessage(lesson.third)
                    .setPositiveButton("Түсінікті", null)
                    .show()
            }

            content.addView(
                card,
                LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = dp(13)
                }
            )
        }

        // Төменгі жазу
        val footer = TextView(this)
        footer.text = "SAQ 💜 Білім ал, өзіңді қорға!"
        footer.textSize = 14f
        footer.typeface = Typeface.DEFAULT_BOLD
        footer.gravity = Gravity.CENTER
        footer.setTextColor(purple)
        footer.setPadding(0, dp(20), 0, dp(10))

        content.addView(footer)

        scroll.addView(content)
        root.addView(scroll)

        setContentView(root)

        // Жоғарғы және төменгі жүйелік жолақтар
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

        ViewCompat.requestApplyInsets(root)
    }

    private fun shape(
        color: Int,
        radius: Int
    ): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }
    }
}