package com.example.saq

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class HomeActivity : AppCompatActivity() {

    private val purple = Color.rgb(108, 60, 233)
    private val backgroundColor = Color.rgb(248, 246, 255)
    private val dark = Color.rgb(55, 48, 75)
    private val gray = Color.rgb(120, 113, 135)
    private val white = Color.WHITE

    private lateinit var root: LinearLayout
    private lateinit var content: LinearLayout

    private var role = "student"

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        role = intent.getStringExtra("role") ?: "student"

        root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setBackgroundColor(backgroundColor)

        content = LinearLayout(this)
        content.orientation = LinearLayout.VERTICAL
        content.setPadding(dp(20), dp(20), dp(20), dp(20))

        val scrollView = ScrollView(this)
        scrollView.isFillViewport = true

        scrollView.addView(
            content,
            ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        root.addView(
            scrollView,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1.0f
            )
        )

        createBottomMenu()

        setContentView(root)

        ViewCompat.setOnApplyWindowInsetsListener(root) { view, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )
            view.setPadding(0, bars.top, 0, bars.bottom)
            insets
        }

        showHome()
    }

    private fun createBottomMenu() {
        val menu = LinearLayout(this)
        menu.orientation = LinearLayout.HORIZONTAL
        menu.gravity = Gravity.CENTER
        menu.setBackgroundColor(white)
        menu.elevation = dp(8).toFloat()
        menu.setPadding(dp(4), dp(8), dp(4), dp(8))

        val items = listOf(
            "⌂" to "Басты бет",
            "🛡" to "Қауіпсіздік",
            "💜" to "Қолдау",
            "👤" to "Профиль"
        )

        for (index in items.indices) {
            val tab = LinearLayout(this)
            tab.orientation = LinearLayout.VERTICAL
            tab.gravity = Gravity.CENTER
            tab.setPadding(dp(4), dp(4), dp(4), dp(4))
            tab.isClickable = true
            tab.isFocusable = true

            val icon = TextView(this)
            icon.text = items[index].first
            icon.textSize = 21f
            icon.gravity = Gravity.CENTER

            val label = TextView(this)
            label.text = items[index].second
            label.textSize = 10f
            label.gravity = Gravity.CENTER
            label.setTextColor(gray)
            label.setTypeface(null, Typeface.BOLD)

            tab.addView(icon)
            tab.addView(label)

            tab.setOnClickListener {
                when (index) {
                    0 -> showHome()
                    1 -> showSafety()
                    2 -> showSupport()
                    3 -> showProfile()
                }
            }

            menu.addView(
                tab,
                LinearLayout.LayoutParams(
                    0,
                    dp(55),
                    1.0f
                )
            )
        }

        root.addView(
            menu,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(65)
            )
        )
    }

    private fun clearContent() {
        content.removeAllViews()
    }

    private fun shape(color: Int, radius: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }
    }

    private fun addHeader(title: String, subtitle: String) {
        val heading = TextView(this)
        heading.text = title
        heading.textSize = 27f
        heading.setTextColor(dark)
        heading.setTypeface(null, Typeface.BOLD)

        val sub = TextView(this)
        sub.text = subtitle
        sub.textSize = 14f
        sub.setTextColor(gray)
        sub.setPadding(0, dp(6), 0, dp(18))

        content.addView(heading)
        content.addView(sub)
    }

    private fun addBanner(
        emoji: String,
        title: String,
        description: String
    ) {
        val card = LinearLayout(this)
        card.orientation = LinearLayout.VERTICAL
        card.setPadding(dp(18), dp(20), dp(18), dp(20))
        card.background = shape(purple, 22)

        val icon = TextView(this)
        icon.text = emoji
        icon.textSize = 30f

        val heading = TextView(this)
        heading.text = title
        heading.textSize = 20f
        heading.setTextColor(white)
        heading.setTypeface(null, Typeface.BOLD)
        heading.setPadding(0, dp(8), 0, dp(6))

        val descriptionView = TextView(this)
        descriptionView.text = description
        descriptionView.textSize = 14f
        descriptionView.setTextColor(white)

        card.addView(icon)
        card.addView(heading)
        card.addView(descriptionView)

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        params.bottomMargin = dp(20)

        content.addView(card, params)
    }

    private fun addSectionTitle(title: String) {
        val text = TextView(this)
        text.text = title
        text.textSize = 18f
        text.setTextColor(dark)
        text.setTypeface(null, Typeface.BOLD)
        text.setPadding(0, dp(8), 0, dp(12))

        content.addView(text)
    }

    private fun addService(
        emoji: String,
        title: String,
        description: String,
        activity: Class<out AppCompatActivity>
    ) {
        val card = LinearLayout(this)
        card.orientation = LinearLayout.HORIZONTAL
        card.gravity = Gravity.CENTER_VERTICAL
        card.setPadding(dp(16), dp(16), dp(16), dp(16))
        card.background = shape(white, 18)
        card.elevation = dp(2).toFloat()
        card.isClickable = true
        card.isFocusable = true

        val icon = TextView(this)
        icon.text = emoji
        icon.textSize = 29f
        icon.gravity = Gravity.CENTER

        val textLayout = LinearLayout(this)
        textLayout.orientation = LinearLayout.VERTICAL
        textLayout.setPadding(dp(14), 0, 0, 0)

        val heading = TextView(this)
        heading.text = title
        heading.textSize = 16f
        heading.setTextColor(dark)
        heading.setTypeface(null, Typeface.BOLD)

        val sub = TextView(this)
        sub.text = description
        sub.textSize = 12f
        sub.setTextColor(gray)
        sub.setPadding(0, dp(5), 0, 0)

        textLayout.addView(heading)
        textLayout.addView(sub)

        card.addView(
            icon,
            LinearLayout.LayoutParams(dp(45), dp(50))
        )

        card.addView(
            textLayout,
            LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1.0f
            )
        )

        card.setOnClickListener {
            startActivity(Intent(this, activity))
        }

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        params.bottomMargin = dp(12)

        content.addView(card, params)
    }

    // Профильдегі жеке ақпараттық беттер
    private fun addInfoService(
        emoji: String,
        title: String,
        description: String,
        message: String
    ) {
        val card = LinearLayout(this)
        card.orientation = LinearLayout.HORIZONTAL
        card.gravity = Gravity.CENTER_VERTICAL
        card.setPadding(dp(16), dp(16), dp(16), dp(16))
        card.background = shape(white, 18)
        card.elevation = dp(2).toFloat()
        card.isClickable = true
        card.isFocusable = true

        val icon = TextView(this)
        icon.text = emoji
        icon.textSize = 29f
        icon.gravity = Gravity.CENTER

        val textLayout = LinearLayout(this)
        textLayout.orientation = LinearLayout.VERTICAL
        textLayout.setPadding(dp(14), 0, 0, 0)

        val heading = TextView(this)
        heading.text = title
        heading.textSize = 16f
        heading.setTextColor(dark)
        heading.setTypeface(null, Typeface.BOLD)

        val sub = TextView(this)
        sub.text = description
        sub.textSize = 12f
        sub.setTextColor(gray)
        sub.setPadding(0, dp(5), 0, 0)

        textLayout.addView(heading)
        textLayout.addView(sub)

        card.addView(
            icon,
            LinearLayout.LayoutParams(dp(45), dp(50))
        )

        card.addView(
            textLayout,
            LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1.0f
            )
        )

        card.setOnClickListener {
            val intent = Intent(this, InfoActivity::class.java)
            intent.putExtra("emoji", emoji)
            intent.putExtra("title", title)
            intent.putExtra("message", message)
            startActivity(intent)
        }

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        params.bottomMargin = dp(12)

        content.addView(card, params)
    }

    private fun addFooter() {
        val footer = TextView(this)
        footer.text = "SAQ 💜 | Сенің қауіпсіздігің — біздің басты мақсатымыз"
        footer.textSize = 12f
        footer.setTextColor(gray)
        footer.gravity = Gravity.CENTER
        footer.setPadding(0, dp(20), 0, dp(15))

        content.addView(footer)
    }

    private fun showHome() {
        clearContent()

        if (role == "parent") {
            addHeader(
                "Сәлеметсіз бе! 👋",
                "SAQ ата-аналарға арналған көмекші кеңістік"
            )

            addBanner(
                "💜",
                "Балаңыздың қауіпсіздігі маңызды",
                "Балаңызды тыңдаңыз, қолдаңыз және бірге шешім табыңыз."
            )
        } else {
            addHeader(
                "Сәлем! 👋",
                "SAQ — сенің қауіпсіз кеңістігің"
            )

            addBanner(
                "💜",
                "Сен жалғыз емессің!",
                "Біз сені тыңдауға және қолдауға дайынбыз. Өзіңді бағала!"
            )
        }

        addSectionTitle("Негізгі бөлімдер")

        addService(
            "👨‍👩‍👧",
            "Ата-ана қолдауы",
            "Балаға көмектесу туралы кеңестер",
            ParentSupportActivity::class.java
        )

        addService(
            "📚",
            "Білім академиясы",
            "Буллинг туралы пайдалы сабақтар",
            AcademyActivity::class.java
        )

        addService(
            "🛡",
            "Қауіпсіздік",
            "Қауіпсіздік ережелері мен ақпарат",
            SafetyActivity::class.java
        )

        addFooter()
    }

    private fun showSafety() {
        clearContent()

        addHeader(
            "Қауіпсіздік 🛡",
            "Өзіңді қорғау туралы маңызды ақпарат"
        )

        addBanner(
            "🛡",
            "Сенің қауіпсіздігің маңызды",
            "Егер біреу сені ренжітсе, сенімді ересек адамға айт."
        )

        addSectionTitle("Қауіпсіздік бөлімдері")

        addService(
            "📋",
            "Ережелер",
            "Өзіңді қорғау жолдарын үйрен",
            SafetyActivity::class.java
        )

        addService(
            "📝",
            "Оқиға туралы хабарлау",
            "Мазалаған жағдайды сипатта",
            ReportActivity::class.java
        )

        addService(
            "📚",
            "Білім академиясы",
            "Буллингтің алдын алу туралы сабақтар",
            AcademyActivity::class.java
        )

        addFooter()
    }

    private fun showSupport() {
        clearContent()

        addHeader(
            "Қолдау 💜",
            "Көмек пен пайдалы кеңестер"
        )

        addBanner(
            "💜",
            "Біз сізді тыңдаймыз",
            "Балаға қолдау көрсету — оның қауіпсіздігіне жасалған маңызды қадам."
        )

        addSectionTitle("Қолдау бөлімі")

        addService(
            "👨‍👩‍👧",
            "Ата-ана қолдауы",
            "Балаңызға қалай көмектесуге болады?",
            ParentSupportActivity::class.java
        )

        addFooter()
    }

    private fun showProfile() {
        clearContent()

        addHeader(
            "Менің профилім 👤",
            "SAQ қосымшасындағы жеке парақшаң"
        )

        val isParent = role == "parent"

        val profileCard = LinearLayout(this)
        profileCard.orientation = LinearLayout.VERTICAL
        profileCard.gravity = Gravity.CENTER
        profileCard.setPadding(dp(20), dp(24), dp(20), dp(24))
        profileCard.background = shape(white, 22)
        profileCard.elevation = dp(2).toFloat()

        val avatar = TextView(this)
        avatar.text = if (isParent) "👨‍👩‍👧" else "👤"
        avatar.textSize = 48f
        avatar.gravity = Gravity.CENTER

        val name = TextView(this)
        name.text = if (isParent) {
            "Ата-ана аккаунты"
        } else {
            "Оқушы аккаунты"
        }
        name.textSize = 20f
        name.setTextColor(dark)
        name.setTypeface(null, Typeface.BOLD)
        name.gravity = Gravity.CENTER
        name.setPadding(0, dp(10), 0, dp(6))

        val roleText = TextView(this)
        roleText.text = if (isParent) {
            "SAQ ата-аналар кеңістігі"
        } else {
            "SAQ оқушылар кеңістігі"
        }
        roleText.textSize = 14f
        roleText.setTextColor(gray)
        roleText.gravity = Gravity.CENTER

        profileCard.addView(avatar)
        profileCard.addView(name)
        profileCard.addView(roleText)

        val profileParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        profileParams.bottomMargin = dp(22)

        content.addView(profileCard, profileParams)

        addSectionTitle("Қосымша ақпарат")

        addInfoService(
            "🔔",
            "Хабарландыру",
            "Хабарландыру туралы ақпарат",
            "SAQ хабарландыру бөлімі. Қосымшада хабарландыруларды жіберу қызметі әзірге қосылмаған."
        )

        addInfoService(
            "🔒",
            "Құпиялық",
            "Жеке ақпаратты қорғау",
            "Жеке ақпаратыңызды қорғаңыз. Құпиясөзіңізді басқа адамдарға бермеңіз. Жеке мәліметтеріңізді сақтықпен пайдаланыңыз."
        )

        addInfoService(
            "💜",
            "SAQ туралы",
            "Қосымшаның мақсаты мен мүмкіндіктері",
            "SAQ — буллингтің алдын алуға, қауіпсіздік ережелерін үйренуге және қиын жағдайларда қолдау алуға арналған қосымша."
        )

        addInfoService(
            "❓",
            "Көмек",
            "Қосымшаны пайдалану туралы",
            "Қауіпсіздік ережелерін оқу үшін Қауіпсіздік бөліміне өтіңіз. Оқиға туралы хабарлау үшін Оқиға туралы хабарлау батырмасын пайдаланыңыз. Ата-аналарға арналған кеңестер Ата-ана қолдауы бөлімінде орналасқан."
        )

        val logout = TextView(this)
        logout.text = "Шығу"
        logout.textSize = 16f
        logout.setTextColor(Color.RED)
        logout.gravity = Gravity.CENTER
        logout.setTypeface(null, Typeface.BOLD)
        logout.setPadding(dp(16), dp(16), dp(16), dp(16))
        logout.background = shape(white, 16)
        logout.isClickable = true
        logout.isFocusable = true

        logout.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Аккаунттан шығу")
                .setMessage("Шынымен аккаунттан шыққыңыз келе ме?")
                .setNegativeButton("Жоқ", null)
                .setPositiveButton("Иә") { _, _ ->
                    val intent = Intent(this, MainActivity::class.java)
                    intent.flags =
                        Intent.FLAG_ACTIVITY_NEW_TASK or
                                Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                }
                .show()
        }

        val logoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        logoutParams.topMargin = dp(12)
        logoutParams.bottomMargin = dp(20)

        content.addView(logout, logoutParams)

        addFooter()
    }
}