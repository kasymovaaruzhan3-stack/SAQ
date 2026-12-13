package com.example.saq

import android.content.Intent
import android.content.res.Configuration
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.util.Log
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class HomeActivity : AppCompatActivity() {

    private val isDarkMode: Boolean
        get() = (resources.configuration.uiMode and
                Configuration.UI_MODE_NIGHT_MASK) ==
                Configuration.UI_MODE_NIGHT_YES

    private val purple: Int
        get() = if (isDarkMode) Color.rgb(185, 154, 255)
        else Color.rgb(108, 60, 233)

    private val backgroundColor: Int
        get() = if (isDarkMode) Color.rgb(23, 19, 31)
        else Color.rgb(248, 246, 255)

    private val dark: Int
        get() = if (isDarkMode) Color.rgb(245, 240, 255)
        else Color.rgb(55, 48, 75)

    private val gray: Int
        get() = if (isDarkMode) Color.rgb(192, 181, 210)
        else Color.rgb(120, 113, 135)

    private val white: Int
        get() = if (isDarkMode) Color.rgb(45, 38, 59)
        else Color.WHITE

    private lateinit var root: LinearLayout
    private lateinit var content: LinearLayout
    private lateinit var bottomMenu: LinearLayout

    private var role = "student"
    private var selectedTab = 0

    companion object {
        private const val TAG = "SAQ_LIFECYCLE"
        private const val KEY_SELECTED_TAB = "selected_tab"
        private const val KEY_ROLE = "user_role"
        private const val PREFS_NAME = "saq_home_settings"
        private const val PREF_SELECTED_TAB = "last_selected_tab"

        private const val THEME_PREFS = "SAQ_SETTINGS"
        private const val THEME_KEY = "theme_mode"

        private const val FRAGMENT_CONTAINER_ID = 0x534151
        private const val FRAGMENT_TAG = "SAFETY_TIP_FRAGMENT"
    }

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    private fun isLandscape(): Boolean {
        return resources.configuration.orientation ==
                Configuration.ORIENTATION_LANDSCAPE
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Log.d(TAG, "onCreate: Activity құрылды")

        role = savedInstanceState?.getString(KEY_ROLE)
            ?: intent.getStringExtra("role")
                    ?: "student"

        // Диагностика кезінде әрдайым басты бет ашылады.
        selectedTab = 0

        createMainLayout()
        showSelectedTab()
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart: Activity көріне бастады")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume: Activity белсенді")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause: Activity уақытша тоқтады")

        getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
            .edit()
            .putInt(PREF_SELECTED_TAB, selectedTab)
            .apply()
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop: Activity көрінбейді")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "onRestart: Activity қайта іске қосылуда")
    }

    override fun onDestroy() {
        Log.d(TAG, "onDestroy: Activity жойылуда")
        super.onDestroy()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt(KEY_SELECTED_TAB, selectedTab)
        outState.putString(KEY_ROLE, role)
        super.onSaveInstanceState(outState)
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)

        role = savedInstanceState.getString(KEY_ROLE) ?: role
        selectedTab = 0

        updateBottomMenu()
        showSelectedTab()
    }

    private fun showSelectedTab() {
        selectedTab = 0
        updateBottomMenu()
        showHome()
    }

    private fun createMainLayout() {

        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(backgroundColor)
        }

        val page = ConstraintLayout(this).apply {
            id = View.generateViewId()
            setBackgroundColor(backgroundColor)
        }

        bottomMenu = createBottomMenu()

        val scrollView = ScrollView(this).apply {
            id = View.generateViewId()
            isFillViewport = true
            clipToPadding = false
        }

        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            val padding = if (isLandscape()) 36 else 20
            setPadding(dp(padding), dp(20), dp(padding), dp(25))
        }

        scrollView.addView(
            content,
            ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        val scrollParams = ConstraintLayout.LayoutParams(0, 0).apply {
            topToTop = ConstraintLayout.LayoutParams.PARENT_ID
            startToStart = ConstraintLayout.LayoutParams.PARENT_ID
            endToEnd = ConstraintLayout.LayoutParams.PARENT_ID
            bottomToTop = bottomMenu.id
        }

        page.addView(scrollView, scrollParams)

        val menuParams = ConstraintLayout.LayoutParams(0, dp(65)).apply {
            startToStart = ConstraintLayout.LayoutParams.PARENT_ID
            endToEnd = ConstraintLayout.LayoutParams.PARENT_ID
            bottomToBottom = ConstraintLayout.LayoutParams.PARENT_ID
        }

        page.addView(bottomMenu, menuParams)

        root.addView(
            page,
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

            view.setPadding(0, bars.top, 0, bars.bottom)
            insets
        }

        ViewCompat.requestApplyInsets(root)
    }

    private fun createBottomMenu(): LinearLayout {

        val menu = LinearLayout(this).apply {
            id = View.generateViewId()
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setBackgroundColor(white)
            elevation = dp(8).toFloat()
            setPadding(dp(4), dp(8), dp(4), dp(8))
        }

        val items = listOf(
            "⌂" to "Басты бет",
            "🛡" to "Қауіпсіздік",
            "💜" to "Қолдау",
            "👤" to "Профиль"
        )

        for (index in items.indices) {
            val tab = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setPadding(dp(4), dp(4), dp(4), dp(4))
                isClickable = true
                isFocusable = true
            }

            val icon = TextView(this).apply {
                text = items[index].first
                textSize = 21f
                gravity = Gravity.CENTER
            }

            val label = TextView(this).apply {
                text = items[index].second
                textSize = 10f
                gravity = Gravity.CENTER
                typeface = Typeface.DEFAULT_BOLD
            }

            tab.addView(icon)
            tab.addView(label)

            tab.setOnClickListener {
                selectedTab = index
                updateBottomMenu()

                when (index) {
                    0 -> showHome()
                    1 -> showSafety()
                    2 -> showSupport()
                    3 -> showProfile()
                }
            }

            menu.addView(
                tab,
                LinearLayout.LayoutParams(0, dp(55), 1f)
            )
        }

        return menu
    }

    private fun updateBottomMenu() {
        if (!::bottomMenu.isInitialized) return

        for (i in 0 until bottomMenu.childCount) {
            val tab = bottomMenu.getChildAt(i) as LinearLayout
            val icon = tab.getChildAt(0) as TextView
            val label = tab.getChildAt(1) as TextView

            if (i == selectedTab) {
                icon.setTextColor(purple)
                label.setTextColor(purple)
            } else {
                icon.setTextColor(gray)
                label.setTextColor(gray)
            }
        }
    }

    private fun clearContent() {
        val fragment = supportFragmentManager
            .findFragmentByTag(FRAGMENT_TAG)

        if (fragment != null) {
            supportFragmentManager.beginTransaction()
                .remove(fragment)
                .commitNow()
        }

        content.removeAllViews()
    }

    private fun shape(color: Int, radius: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }
    }

    private fun addHeader(title: String, subtitle: String) {
        val heading = TextView(this).apply {
            text = title
            textSize = if (isLandscape()) 25f else 27f
            setTextColor(dark)
            setTypeface(null, Typeface.BOLD)
        }

        val sub = TextView(this).apply {
            text = subtitle
            textSize = 14f
            setTextColor(gray)
            setPadding(0, dp(6), 0, dp(18))
        }

        content.addView(heading)
        content.addView(sub)
    }

    private fun addBanner(
        emoji: String,
        title: String,
        description: String
    ) {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(20), dp(18), dp(20))
            background = shape(purple, 22)
        }

        val icon = TextView(this).apply {
            text = emoji
            textSize = 30f
        }

        val heading = TextView(this).apply {
            text = title
            textSize = 20f
            setTextColor(if (isDarkMode) Color.rgb(33, 27, 41) else white)
            setTypeface(null, Typeface.BOLD)
            setPadding(0, dp(8), 0, dp(6))
        }

        val descriptionView = TextView(this).apply {
            text = description
            textSize = 14f
            setTextColor(if (isDarkMode) Color.rgb(33, 27, 41) else white)
        }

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
        val text = TextView(this).apply {
            this.text = title
            textSize = 18f
            setTextColor(dark)
            setTypeface(null, Typeface.BOLD)
            setPadding(0, dp(8), 0, dp(12))
        }
        content.addView(text)
    }

    private fun addService(
        emoji: String,
        title: String,
        description: String,
        activity: Class<out AppCompatActivity>
    ) {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(16), dp(16), dp(16), dp(16))
            background = shape(white, 18)
            elevation = dp(2).toFloat()
            isClickable = true
            isFocusable = true
        }

        val icon = TextView(this).apply {
            text = emoji
            textSize = 29f
            gravity = Gravity.CENTER
        }

        val textLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(14), 0, 0, 0)
        }

        val heading = TextView(this).apply {
            text = title
            textSize = 16f
            setTextColor(dark)
            setTypeface(null, Typeface.BOLD)
        }

        val sub = TextView(this).apply {
            text = description
            textSize = 12f
            setTextColor(gray)
            setPadding(0, dp(5), 0, 0)
        }

        textLayout.addView(heading)
        textLayout.addView(sub)

        card.addView(icon, LinearLayout.LayoutParams(dp(45), dp(50)))
        card.addView(
            textLayout,
            LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1f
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

    private fun addInfoService(
        emoji: String,
        title: String,
        description: String,
        message: String
    ) {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(16), dp(16), dp(16), dp(16))
            background = shape(white, 18)
            elevation = dp(2).toFloat()
            isClickable = true
            isFocusable = true
        }

        val icon = TextView(this).apply {
            text = emoji
            textSize = 29f
            gravity = Gravity.CENTER
        }

        val textLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(14), 0, 0, 0)
        }

        val heading = TextView(this).apply {
            text = title
            textSize = 16f
            setTextColor(dark)
            setTypeface(null, Typeface.BOLD)
        }

        val sub = TextView(this).apply {
            text = description
            textSize = 12f
            setTextColor(gray)
            setPadding(0, dp(5), 0, 0)
        }

        textLayout.addView(heading)
        textLayout.addView(sub)

        card.addView(icon, LinearLayout.LayoutParams(dp(45), dp(50)))
        card.addView(
            textLayout,
            LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1f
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

    private fun addThemeSettings() {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(16), dp(17), dp(16), dp(17))
            background = shape(white, 18)
            elevation = dp(2).toFloat()
            isClickable = true
            isFocusable = true
        }

        val icon = TextView(this).apply {
            text = "🌙"
            textSize = 29f
            gravity = Gravity.CENTER
        }

        val textLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(14), 0, 0, 0)
        }

        val heading = TextView(this).apply {
            text = "Тақырып режимі"
            textSize = 16f
            setTextColor(dark)
            setTypeface(null, Typeface.BOLD)
        }

        val subtitle = TextView(this).apply {
            text = "Жарық, қараңғы немесе жүйелік режимді таңдау"
            textSize = 12f
            setTextColor(gray)
            setPadding(0, dp(5), 0, 0)
        }

        textLayout.addView(heading)
        textLayout.addView(subtitle)

        card.addView(icon, LinearLayout.LayoutParams(dp(45), dp(50)))
        card.addView(
            textLayout,
            LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1f
            )
        )

        card.setOnClickListener {
            showThemeDialog()
        }

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        params.bottomMargin = dp(12)
        content.addView(card, params)
    }

    private fun showThemeDialog() {
        val preferences = getSharedPreferences(THEME_PREFS, MODE_PRIVATE)
        val currentMode = preferences.getString(THEME_KEY, "system")

        val options = arrayOf(
            "☀️ Жарық режим",
            "🌙 Қараңғы режим",
            "⚙️ Жүйелік режим"
        )

        val selectedIndex = when (currentMode) {
            "light" -> 0
            "dark" -> 1
            else -> 2
        }

        AlertDialog.Builder(this)
            .setTitle("Тақырып режимін таңдаңыз")
            .setSingleChoiceItems(options, selectedIndex) { dialog, which ->
                val selectedMode = when (which) {
                    0 -> "light"
                    1 -> "dark"
                    else -> "system"
                }

                preferences.edit()
                    .putString(THEME_KEY, selectedMode)
                    .apply()

                val nightMode = when (selectedMode) {
                    "light" -> AppCompatDelegate.MODE_NIGHT_NO
                    "dark" -> AppCompatDelegate.MODE_NIGHT_YES
                    else -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
                }

                AppCompatDelegate.setDefaultNightMode(nightMode)
                dialog.dismiss()
            }
            .setNegativeButton("Жабу", null)
            .show()
    }

    private fun addFooter() {
        val footer = TextView(this).apply {
            text = "SAQ 💜 | Сенің қауіпсіздігің — біздің басты мақсатымыз"
            textSize = 12f
            setTextColor(gray)
            gravity = Gravity.CENTER
            setPadding(0, dp(20), 0, dp(15))
        }
        content.addView(footer)
    }

    private fun showHome() {
        clearContent()

        if (role == "parent") {
            addHeader(
                "Сәлеметсіз бе! 👋",
                "SAQ ата-аналарға арналған көмекші кеңістік"
            )
        } else {
            addHeader(
                "Сәлем! 👋",
                "SAQ — сенің қауіпсіз кеңістігің"
            )
        }

        val fragmentContainer = FrameLayout(this).apply {
            id = FRAGMENT_CONTAINER_ID
        }

        val fragmentParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        fragmentParams.bottomMargin = dp(20)
        content.addView(fragmentContainer, fragmentParams)

        val fragment = SafetyTipFragment.newInstance(
            "Сен жалғыз емессің! 💜",
            if (role == "parent") {
                "Балаңызды тыңдаңыз, қолдаңыз және бірге шешім табыңыз. Балаңыздың қауіпсіздігі мен көңіл күйіне назар аударыңыз."
            } else {
                "Біз сені тыңдауға және қолдауға дайынбыз. Егер біреу сені ренжітсе, сенімді ересек адамға айт. Өзіңді бағала!"
            }
        )

        supportFragmentManager.beginTransaction()
            .replace(FRAGMENT_CONTAINER_ID, fragment, FRAGMENT_TAG)
            .commitNow()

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

        addService(
            "📋",
            "Сақталған оқиғалар",
            "SQLite-та сақталған хабарламаларды көру",
            ReportsActivity::class.java
        )

        addService(
            "📚",
            "Master-Detail",
            "Бөлімдер тізімі мен толық ақпаратты көру",
            MasterDetailActivity::class.java
        )

        addService(
            "🔄",
            "Dynamic Fragments",
            "Fragment қосу, ауыстыру, жою және Back Stack",
            DynamicFragmentActivity::class.java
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

        addService(
            "📋",
            "Сақталған оқиғалар",
            "Жіберілген хабарламаларды көру",
            ReportsActivity::class.java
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

        val profileCard = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(20), dp(24), dp(20), dp(24))
            background = shape(white, 22)
            elevation = dp(2).toFloat()
        }

        val avatar = TextView(this).apply {
            text = if (isParent) "👨‍👩‍👧" else "👤"
            textSize = 48f
            gravity = Gravity.CENTER
        }

        val name = TextView(this).apply {
            text = if (isParent) "Ата-ана аккаунты" else "Оқушы аккаунты"
            textSize = 20f
            setTextColor(dark)
            setTypeface(null, Typeface.BOLD)
            gravity = Gravity.CENTER
            setPadding(0, dp(10), 0, dp(6))
        }

        val roleText = TextView(this).apply {
            text = if (isParent) {
                "SAQ ата-аналар кеңістігі"
            } else {
                "SAQ оқушылар кеңістігі"
            }
            textSize = 14f
            setTextColor(gray)
            gravity = Gravity.CENTER
        }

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
        addThemeSettings()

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

        val logout = TextView(this).apply {
            text = "Шығу"
            textSize = 16f
            setTextColor(Color.RED)
            gravity = Gravity.CENTER
            setTypeface(null, Typeface.BOLD)
            setPadding(dp(16), dp(16), dp(16), dp(16))
            background = shape(white, 16)
            isClickable = true
            isFocusable = true
        }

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