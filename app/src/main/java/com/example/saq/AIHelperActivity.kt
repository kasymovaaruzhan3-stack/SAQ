package com.example.saq

import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AIHelperActivity : AppCompatActivity() {

    private lateinit var chatLayout: LinearLayout
    private lateinit var scrollView: ScrollView
    private lateinit var messageInput: EditText

    private val purple = Color.rgb(108, 60, 233)
    private val lightPurple = Color.rgb(239, 233, 255)
    private val pageBackground = Color.rgb(248, 246, 255)
    private val dark = Color.rgb(55, 48, 75)
    private val grey = Color.rgb(130, 125, 145)

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.setSoftInputMode(
            WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE
        )

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(pageBackground)
        }

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(12), dp(20), dp(18))
            background = rounded(Color.WHITE, 24)
            elevation = dp(3).toFloat()
        }

        val back = TextView(this).apply {
            text = "←  Артқа"
            textSize = 15f
            setTextColor(purple)
            typeface = Typeface.DEFAULT_BOLD
            setPadding(0, dp(5), 0, dp(15))
            setOnClickListener { finish() }
        }

        val title = TextView(this).apply {
            text = "💜 SAQ AI көмекші"
            textSize = 24f
            setTextColor(purple)
            typeface = Typeface.DEFAULT_BOLD
        }

        val subtitle = TextView(this).apply {
            text = "Сені тыңдауға және көмектесуге дайынмын"
            textSize = 13f
            setTextColor(grey)
            setPadding(0, dp(7), 0, 0)
        }

        header.addView(back)
        header.addView(title)
        header.addView(subtitle)

        scrollView = ScrollView(this).apply {
            isFillViewport = true
            clipToPadding = false
        }

        chatLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), dp(15), dp(12), dp(15))
        }

        scrollView.addView(
            chatLayout,
            ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        val inputContainer = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(10), dp(10), dp(10), dp(10))
            background = rounded(Color.WHITE, 22)
            elevation = dp(4).toFloat()
        }

        messageInput = EditText(this).apply {
            hint = "Сұрағыңды жаз..."
            textSize = 15f
            maxLines = 3
            setTextColor(dark)
            setHintTextColor(grey)
            setPadding(dp(14), dp(10), dp(14), dp(10))
            background = rounded(pageBackground, 17)
        }

        val sendButton = Button(this).apply {
            text = "Жіберу"
            textSize = 13f
            isAllCaps = false
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            background = rounded(purple, 17)
            elevation = 0f
        }

        inputContainer.addView(
            messageInput,
            LinearLayout.LayoutParams(0, dp(52), 1f)
        )

        val sendParams = LinearLayout.LayoutParams(dp(88), dp(52))
        sendParams.marginStart = dp(8)
        inputContainer.addView(sendButton, sendParams)

        root.addView(
            header,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(dp(14), dp(5), dp(14), dp(8))
            }
        )

        root.addView(
            scrollView,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        root.addView(
            inputContainer,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(dp(14), dp(8), dp(14), dp(10))
            }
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

        addMessage(
            "Сәлем! 💜 Мен SAQ көмекшісімін.\n\n" +
                    "Егер сені біреу ренжітсе, қорқытса немесе " +
                    "буллингке тап болсаң, маған жаза аласың.\n\n" +
                    "Мен саған қолдау көрсетуге дайынмын!",
            false
        )

        val quickTitle = TextView(this).apply {
            text = "💡 Дайын сұрақтар"
            textSize = 15f
            setTextColor(dark)
            typeface = Typeface.DEFAULT_BOLD
            setPadding(dp(5), dp(8), 0, dp(8))
        }

        chatLayout.addView(quickTitle)

        addQuickQuestion("Буллинг деген не?")
        addQuickQuestion("Кибербуллингтен қалай қорғанамын?")
        addQuickQuestion("Егер мені қорқытса не істеймін?")
        addQuickQuestion("Досыма қалай көмектесемін?")

        sendButton.setOnClickListener {
            sendMessage()
        }
    }

    private fun rounded(color: Int, radius: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }
    }

    private fun addQuickQuestion(question: String) {
        val button = TextView(this).apply {
            text = "✦  $question"
            textSize = 13f
            setTextColor(purple)
            setPadding(dp(14), dp(12), dp(14), dp(12))
            background = rounded(lightPurple, 16)

            setOnClickListener {
                messageInput.setText(question)
                sendMessage()
            }
        }

        val params = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.WRAP_CONTENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )

        params.setMargins(dp(3), dp(3), dp(3), dp(6))
        chatLayout.addView(button, params)
    }

    private fun sendMessage() {
        val question = messageInput.text.toString().trim()

        if (question.isEmpty()) {
            messageInput.error = "Сұрағыңды жаз!"
            return
        }

        addMessage(question, true)
        messageInput.text.clear()
        answerQuestion(question)
    }

    private fun addMessage(message: String, isUser: Boolean) {
        val text = TextView(this).apply {
            this.text = message
            textSize = 15f
            setTextColor(if (isUser) Color.WHITE else dark)
            setPadding(dp(16), dp(13), dp(16), dp(13))
            background = rounded(
                if (isUser) purple else Color.WHITE,
                20
            )
            maxWidth = (resources.displayMetrics.widthPixels * 0.78).toInt()
            elevation = if (isUser) 0f else dp(2).toFloat()
        }

        val params = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.WRAP_CONTENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )

        params.gravity = if (isUser) Gravity.END else Gravity.START
        params.setMargins(dp(3), dp(4), dp(3), dp(10))

        chatLayout.addView(text, params)

        scrollView.post {
            scrollView.fullScroll(View.FOCUS_DOWN)
        }
    }

    private fun answerQuestion(question: String) {
        val q = question.lowercase()

        val answer = when {
            q.contains("буллинг") ||
                    q.contains("қорлау") ||
                    q.contains("мазақ") ->
                "Буллинг — адамды әдейі және жүйелі түрде қорлау, " +
                        "кемсіту немесе шеттету.\n\n" +
                        "💜 Не істеу керек?\n" +
                        "• Сенімді ересек адамға айт.\n" +
                        "• Мектеп психологына жүгін.\n" +
                        "• Өзіңді кінәлама. Сен құрметке лайықсың."

            q.contains("кибер") ||
                    q.contains("интернет") ||
                    q.contains("әлеуметтік желі") ->
                "Кибербуллинг — интернет арқылы қорлау.\n\n" +
                        "🛡️ Қорғану жолдары:\n" +
                        "• Қорлайтын хабарламаларды сақта.\n" +
                        "• Қолданушыны бұғатта.\n" +
                        "• Жеке мәліметтеріңді таратпа.\n" +
                        "• Ата-анаңа немесе мұғалімге айт."

            q.contains("қорқ") ||
                    q.contains("қауіп") ||
                    q.contains("ұрады") ||
                    q.contains("ұрып") ->
                "Сенің қауіпсіздігің ең маңызды! 💜\n\n" +
                        "• Қауіпсіз жерге бар.\n" +
                        "• Сенімді ересек адамға хабарлас.\n" +
                        "• Егер дәл қазір қауіп төніп тұрса, " +
                        "112 немесе 102 нөміріне қоңырау шал."

            q.contains("дос") ||
                    q.contains("көмектес") ->
                "Досыңа көмектесу үшін:\n\n" +
                        "💜 Оны мұқият тыңда.\n" +
                        "💜 Оған кінә артпа.\n" +
                        "💜 Жалғыз емес екенін айт.\n" +
                        "💜 Қажет болса, бірге сенімді ересек адамға барыңдар."

            q.contains("ата-ана") ||
                    q.contains("мұғалім") ||
                    q.contains("психолог") ->
                "Сенімді ересек адаммен ашық сөйлесуге тырыс.\n\n" +
                        "Не болғанын сабырмен түсіндір. " +
                        "Көмек сұрау — әлсіздік емес. " +
                        "Сен қолдауға лайықсың! 💜"

            q.contains("рахмет") ->
                "Әрқашан көмектесуге дайынмын! 💜 " +
                        "Өзіңді бағала және қауіпсіздігіңді бірінші орынға қой."

            else ->
                "Сені түсінуге тырысамын. 💜\n\n" +
                        "Сұрағыңды сәл нақтырақ жазшы. " +
                        "Мен буллинг, кибербуллинг, қауіпсіздік " +
                        "және қолдау туралы кеңес бере аламын."
        }

        chatLayout.postDelayed({
            addMessage(answer, false)
        }, 300)
    }
}