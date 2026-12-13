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

class ParentSupportActivity : AppCompatActivity() {

    private val purple = Color.rgb(108, 60, 233)
    private val backgroundColor = Color.rgb(248, 246, 255)
    private val dark = Color.rgb(55, 48, 75)
    private val gray = Color.rgb(115, 108, 130)

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    private fun rounded(color: Int, radius: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }
    }

    private fun createText(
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

    private fun showAdvice(title: String, message: String) {
        AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton("Түсінікті") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    private fun addCard(
        parent: LinearLayout,
        emoji: String,
        title: String,
        description: String,
        advice: String
    ) {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(17), dp(18), dp(17))
            background = rounded(Color.WHITE, 20)
            elevation = dp(2).toFloat()
            isClickable = true
            isFocusable = true
            setOnClickListener {
                showAdvice(title, advice)
            }
        }

        val heading = createText(
            "$emoji  $title",
            17f,
            dark,
            true
        )

        val subtitle = createText(
            description,
            14f,
            gray
        ).apply {
            setPadding(0, dp(8), 0, 0)
        }

        val more = createText(
            "Толығырақ оқу  →",
            13f,
            purple,
            true
        ).apply {
            gravity = Gravity.END
            setPadding(0, dp(12), 0, 0)
        }

        card.addView(heading)
        card.addView(subtitle)
        card.addView(more)

        parent.addView(
            card,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = dp(14)
            }
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(backgroundColor)
        }

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(12), dp(20), dp(15))
        }

        val back = createText(
            "←  Артқа",
            16f,
            purple,
            true
        ).apply {
            setPadding(0, dp(8), 0, dp(15))
            setOnClickListener {
                finish()
            }
        }

        header.addView(back)

        header.addView(
            createText(
                "Ата-ана қолдауы 💜",
                25f,
                dark,
                true
            )
        )

        header.addView(
            createText(
                "Балаңыздың қауіпсіздігі мен бақытты болашағы үшін.",
                14f,
                gray
            ).apply {
                setPadding(0, dp(7), 0, 0)
            }
        )

        root.addView(header)

        val scrollView = ScrollView(this)

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(8), dp(18), dp(25))
        }

        val banner = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(20), dp(20), dp(20))
            background = rounded(purple, 22)
        }

        banner.addView(
            createText(
                "Сіз балаңыз үшін маңызды жансыз! ❤️",
                19f,
                Color.WHITE,
                true
            )
        )

        banner.addView(
            createText(
                "Балаңызды тыңдаңыз, түсініңіз және " +
                        "әрдайым қолдайтыныңызды сездіріңіз.",
                14f,
                Color.WHITE
            ).apply {
                setPadding(0, dp(9), 0, 0)
            }
        )

        content.addView(
            banner,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = dp(20)
            }
        )

        addCard(
            content,
            "🔍",
            "Буллинг белгілерін анықтау",
            "Балаңыздың мінез-құлқындағы өзгерістерге назар аударыңыз.",
            """
Бала буллингке ұшыраған кезде мынадай өзгерістер байқалуы мүмкін:

• Мектепке барғысы келмеу.
• Көңіл күйінің жиі түсуі.
• Жалғыз қалуға тырысу.
• Ұйқысының немесе тәбетінің өзгеруі.
• Заттарының жоғалуы немесе бүлінуі.
• Өзіне деген сенімінің төмендеуі.

Бұл белгілер міндетті түрде буллингті білдірмейді. Бірақ балаңызбен сабырлы сөйлесіп, жағдайын анықтауға тырысыңыз.
            """.trimIndent()
        )

        addCard(
            content,
            "💬",
            "Баламен дұрыс сөйлесу",
            "Балаңыздың сізге сеніп, ойын еркін айтуына көмектесіңіз.",
            """
Балаңызбен сөйлескенде:

• Оның сөзін бөлмей тыңдаңыз.
• Сезімін түсінуге тырысыңыз.
• «Сен кінәлі емессің» деп айтыңыз.
• «Мен саған көмектесемін» деп қолдау көрсетіңіз.
• Бірден ұрыспаңыз және кінәламаңыз.
• Қандай көмек қажет екенін сұраңыз.

Балаға оның жалғыз емес екенін сезіндіру өте маңызды.
            """.trimIndent()
        )

        addCard(
            content,
            "🛡️",
            "Буллинг кезінде не істеу керек?",
            "Қауіпсіздік үшін нақты әрекеттер жасаңыз.",
            """
Егер балаңыз буллингке ұшыраса:

1. Алдымен баланың қауіпсіздігін қамтамасыз етіңіз.
2. Оқиғаның мән-жайын сабырмен анықтаңыз.
3. Күні, уақыты және жағдай туралы мәліметтерді жазып қойыңыз.
4. Интернеттегі буллинг болса, хабарламалар мен скриншоттарды сақтаңыз.
5. Мектеп әкімшілігіне немесе сынып жетекшісіне хабарласыңыз.
6. Қажет болса психолог маманнан көмек алыңыз.

Баланы буллинг жасаған адаммен өз бетімен кездесуге мәжбүрлемеңіз.
            """.trimIndent()
        )

        addCard(
            content,
            "🏫",
            "Мектеппен байланыс",
            "Мұғалімдермен және мектеп әкімшілігімен бірлесіп әрекет етіңіз.",
            """
Мектепке жүгінген кезде:

• Оқиғаны нақты және сабырлы түсіндіріңіз.
• Қолыңыздағы дәлелдерді көрсетіңіз.
• Баланың қауіпсіздігін қамтамасыз етуді сұраңыз.
• Мектептен мәселені шешу жоспарын сұраңыз.
• Қабылданған шаралардың нәтижесін бақылаңыз.

Мектеппен тұрақты байланыста болу мәселенің шешілуіне көмектеседі.
            """.trimIndent()
        )

        addCard(
            content,
            "❤️",
            "Баланың психологиялық қолдауы",
            "Балаңыздың өзіне деген сенімін қалпына келтіруге көмектесіңіз.",
            """
Балаға психологиялық қолдау көрсету жолдары:

• Онымен бірге уақыт өткізіңіз.
• Жақсы қасиеттерін атап, мақтап отырыңыз.
• Қызығушылықтары мен хоббиін қолдаңыз.
• Достарымен араласуына мүмкіндік беріңіз.
• Қорқынышы мен сезімдерін ашық айтуына жағдай жасаңыз.
• Қажет болғанда балалар психологына жүгініңіз.

Балаға сіздің махаббатыңыз бен қолдауыңыз әрдайым бар екенін көрсетіңіз.
            """.trimIndent()
        )

        addCard(
            content,
            "📱",
            "Кибербуллингтен қорғау",
            "Интернеттегі қауіпсіздік ережелерін бірге үйреніңіз.",
            """
Балаңызды интернетте қорғау үшін:

• Жеке мәліметтерін жарияламауды үйретіңіз.
• Күмәнді адамдармен сөйлеспеуге кеңес беріңіз.
• Қорлайтын хабарламаларға жауап бермеуді түсіндіріңіз.
• Қорлайтын аккаунттарды бұғаттап, шағым жіберіңіз.
• Дәлел ретінде хабарламаларды сақтаңыз.
• Балаңызбен интернеттегі жағдайлар туралы сөйлесіңіз.

Баланы интернеттен толық шектеудің орнына қауіпсіз қолдануды үйреткен дұрыс.
            """.trimIndent()
        )

        val emergency = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(18), dp(18), dp(18))
            background = rounded(Color.rgb(255, 239, 239), 18)
        }

        emergency.addView(
            createText(
                "🚨 Шұғыл көмек",
                18f,
                Color.rgb(190, 45, 55),
                true
            )
        )

        emergency.addView(
            createText(
                "Егер балаңызға тікелей қауіп төніп тұрса, " +
                        "Қазақстанда 112 нөміріне хабарласыңыз.",
                14f,
                dark
            ).apply {
                setPadding(0, dp(8), 0, 0)
            }
        )

        content.addView(
            emergency,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                topMargin = dp(5)
            }
        )

        val footer = createText(
            "SAQ 💜  Бала қауіпсіздігі — ортақ міндетіміз.",
            13f,
            gray,
            true
        ).apply {
            gravity = Gravity.CENTER
            setPadding(0, dp(22), 0, dp(10))
        }

        content.addView(footer)

        scrollView.addView(content)

        root.addView(
            scrollView,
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