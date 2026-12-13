package com.example.saq

import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.text.InputType
import android.view.Gravity
import android.view.View
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ReportActivity : AppCompatActivity() {

    private val purple = Color.rgb(108, 60, 233)
    private val pageColor = Color.rgb(248, 246, 255)
    private val dark = Color.rgb(55, 48, 75)
    private val gray = Color.rgb(115, 108, 130)

    private lateinit var typeSpinner: Spinner
    private lateinit var placeInput: EditText
    private lateinit var timeInput: EditText
    private lateinit var descriptionInput: EditText
    private lateinit var phoneInput: EditText

    private lateinit var databaseHelper: DatabaseHelper

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    private fun makeBackground(
        color: Int,
        radius: Int
    ): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }
    }

    private fun makeText(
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
                setTypeface(Typeface.DEFAULT, Typeface.BOLD)
            }

            setLineSpacing(dp(4).toFloat(), 1f)
        }
    }

    private fun makeInput(
        hintValue: String,
        lines: Int = 1,
        inputMode: Int = InputType.TYPE_CLASS_TEXT
    ): EditText {

        val edit = EditText(this)

        edit.hint = hintValue
        edit.textSize = 15f
        edit.setTextColor(dark)
        edit.setHintTextColor(gray)
        edit.setInputType(inputMode)
        edit.setPadding(dp(15), dp(12), dp(15), dp(12))
        edit.setBackground(makeBackground(Color.WHITE, 14))
        edit.minHeight = dp(52)
        edit.minLines = lines

        if (lines > 1) {
            edit.gravity = Gravity.TOP
        }

        return edit
    }

    private fun addField(
        parent: LinearLayout,
        title: String,
        field: View
    ) {
        val label = makeText(title, 15f, dark, true)

        val labelParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )

        labelParams.topMargin = dp(15)
        labelParams.bottomMargin = dp(8)

        parent.addView(label, labelParams)

        parent.addView(
            field,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        )
    }

    private fun showConfirmation() {

        val place = placeInput.text.toString().trim()
        val time = timeInput.text.toString().trim()
        val description = descriptionInput.text.toString().trim()
        val phone = phoneInput.text.toString().trim()
        val type = typeSpinner.selectedItem.toString()

        if (place.isEmpty()) {
            placeInput.error = "Оқиға болған жерді жазыңыз"
            placeInput.requestFocus()
            return
        }

        if (time.isEmpty()) {
            timeInput.error = "Оқиға уақытын жазыңыз"
            timeInput.requestFocus()
            return
        }

        if (description.isEmpty()) {
            descriptionInput.error = "Оқиғаны сипаттаңыз"
            descriptionInput.requestFocus()
            return
        }

        val report = """
            Оқиға түрі: $type

            Оқиға болған жер: $place

            Оқиға уақыты: $time

            Оқиға сипаттамасы:
            $description

            Байланыс телефоны: ${if (phone.isEmpty()) "Көрсетілмеген" else phone}
        """.trimIndent()

        AlertDialog.Builder(this)
            .setTitle("📋 Мәліметтерді тексеру")
            .setMessage(
                "$report\n\nМәліметтерді дерекқорға сақтаймыз ба?"
            )
            .setNegativeButton("Өзгерту", null)
            .setPositiveButton("Сақтау") { dialog, _ ->

                val saved = databaseHelper.addReport(
                    message = report,
                    type = type,
                    place = place,
                    time = time,
                    phone = phone
                )

                if (saved) {
                    Toast.makeText(
                        this,
                        "✅ Оқиға туралы мәлімет сақталды!",
                        Toast.LENGTH_LONG
                    ).show()

                    typeSpinner.setSelection(0)
                    placeInput.text.clear()
                    timeInput.text.clear()
                    descriptionInput.text.clear()
                    phoneInput.text.clear()

                } else {
                    Toast.makeText(
                        this,
                        "Мәліметті сақтау кезінде қате пайда болды.",
                        Toast.LENGTH_LONG
                    ).show()
                }

                dialog.dismiss()
            }
            .show()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        databaseHelper = DatabaseHelper(this)

        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setBackgroundColor(pageColor)

        val header = LinearLayout(this)
        header.orientation = LinearLayout.VERTICAL
        header.setPadding(dp(20), dp(12), dp(20), dp(15))

        val back = makeText("←  Артқа", 16f, purple, true)
        back.setPadding(0, dp(8), 0, dp(16))
        back.setOnClickListener {
            finish()
        }

        header.addView(back)

        header.addView(
            makeText(
                "Оқиға туралы хабарлау 📝",
                23f,
                dark,
                true
            )
        )

        val subtitle = makeText(
            "Ата-анаға арналған өтініш формасы",
            14f,
            gray
        )
        subtitle.setPadding(0, dp(7), 0, 0)
        header.addView(subtitle)

        root.addView(header)

        val scroll = ScrollView(this)

        val content = LinearLayout(this)
        content.orientation = LinearLayout.VERTICAL
        content.setPadding(dp(18), dp(8), dp(18), dp(25))

        val banner = LinearLayout(this)
        banner.orientation = LinearLayout.VERTICAL
        banner.setPadding(dp(18), dp(18), dp(18), dp(18))
        banner.setBackground(makeBackground(purple, 20))

        banner.addView(
            makeText(
                "Құрметті ата-ана! 💜",
                19f,
                Color.WHITE,
                true
            )
        )

        val bannerDescription = makeText(
            "Егер балаңыз буллингке немесе қысымға ұшыраса, " +
                    "жағдайды төмендегі формада сипаттаңыз.",
            14f,
            Color.WHITE
        )
        bannerDescription.setPadding(0, dp(9), 0, 0)
        banner.addView(bannerDescription)

        val bannerParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        bannerParams.bottomMargin = dp(12)
        content.addView(banner, bannerParams)

        val formCard = LinearLayout(this)
        formCard.orientation = LinearLayout.VERTICAL
        formCard.setPadding(dp(17), dp(18), dp(17), dp(20))
        formCard.setBackground(makeBackground(Color.WHITE, 20))
        formCard.elevation = dp(2).toFloat()

        formCard.addView(
            makeText(
                "Оқиға туралы мәлімет",
                19f,
                dark,
                true
            )
        )

        typeSpinner = Spinner(this)

        val types = arrayOf(
            "Психологиялық буллинг",
            "Физикалық буллинг",
            "Кибербуллинг",
            "Қорқыту немесе бопсалау",
            "Әлеуметтік шеттету",
            "Басқа жағдай"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            types
        )

        typeSpinner.adapter = adapter

        addField(formCard, "Оқиға түрі", typeSpinner)

        placeInput = makeInput(
            "Мысалы: мектеп, сынып, интернет"
        )
        addField(formCard, "Оқиға болған жер *", placeInput)

        timeInput = makeInput(
            "Мысалы: 2026 жылғы 10 желтоқсан"
        )
        addField(formCard, "Оқиға болған уақыт *", timeInput)

        descriptionInput = makeInput(
            "Не болғанын толық сипаттаңыз...",
            5
        )
        addField(
            formCard,
            "Оқиғаның сипаттамасы *",
            descriptionInput
        )

        phoneInput = makeInput(
            "Байланыс нөміріңіз",
            1,
            InputType.TYPE_CLASS_PHONE
        )
        addField(
            formCard,
            "Ата-ананың телефон нөмірі (міндетті емес)",
            phoneInput
        )

        val note = makeText(
            "* Міндетті түрде толтырылатын өрістер",
            12f,
            gray
        )
        note.setPadding(0, dp(12), 0, 0)
        formCard.addView(note)

        val formParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        formParams.topMargin = dp(12)
        content.addView(formCard, formParams)

        val sendButton = TextView(this)
        sendButton.text = "Мәліметтерді тексеру  →"
        sendButton.textSize = 16f
        sendButton.setTextColor(Color.WHITE)
        sendButton.gravity = Gravity.CENTER
        sendButton.setTypeface(Typeface.DEFAULT, Typeface.BOLD)
        sendButton.setBackground(makeBackground(purple, 16))
        sendButton.setPadding(dp(15), dp(17), dp(15), dp(17))

        sendButton.setOnClickListener {
            showConfirmation()
        }

        val buttonParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        buttonParams.topMargin = dp(18)
        content.addView(sendButton, buttonParams)

        val footer = makeText(
            "SAQ 💜  Бала қауіпсіздігі — ортақ міндетіміз.",
            13f,
            gray,
            true
        )
        footer.gravity = Gravity.CENTER
        footer.setPadding(0, dp(20), 0, dp(10))
        content.addView(footer)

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