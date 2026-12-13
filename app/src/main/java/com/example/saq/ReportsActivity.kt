package com.example.saq

import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ReportsActivity : AppCompatActivity() {

    private val purple = Color.rgb(108, 60, 233)
    private val pageColor = Color.rgb(248, 246, 255)
    private val dark = Color.rgb(55, 48, 75)
    private val gray = Color.rgb(115, 108, 130)

    private lateinit var databaseHelper: DatabaseHelper

    private lateinit var recyclerView: RecyclerView
    private lateinit var listView: ListView

    private lateinit var adapter: ReportAdapter
    private lateinit var listAdapter: ReportListAdapter

    private lateinit var searchInput: EditText
    private lateinit var emptyText: TextView

    private lateinit var recyclerButton: TextView
    private lateinit var listButton: TextView

    private val reports = ArrayList<ReportItem>()

    private var showingListView = false

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    private fun background(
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
        }
    }

    private fun makeInput(
        hintText: String,
        value: String = ""
    ): EditText {
        return EditText(this).apply {
            hint = hintText
            setText(value)
            textSize = 15f
            setTextColor(dark)
            setHintTextColor(gray)
            setPadding(dp(14), dp(12), dp(14), dp(12))
            background = background(Color.WHITE, 12)
        }
    }

    private fun updateListVisibility() {

        val hasReports = reports.isNotEmpty()

        emptyText.visibility =
            if (hasReports) TextView.GONE else TextView.VISIBLE

        recyclerView.visibility =
            if (hasReports && !showingListView) {
                RecyclerView.VISIBLE
            } else {
                RecyclerView.GONE
            }

        listView.visibility =
            if (hasReports && showingListView) {
                ListView.VISIBLE
            } else {
                ListView.GONE
            }

        emptyText.text =
            if (searchInput.text.toString().isBlank()) {
                "Әзірге сақталған оқиғалар жоқ 💜"
            } else {
                "Іздеу бойынша мәлімет табылмады."
            }

        updateToggleButtons()
    }

    private fun updateToggleButtons() {

        if (!::recyclerButton.isInitialized ||
            !::listButton.isInitialized
        ) {
            return
        }

        if (showingListView) {

            listButton.background = background(purple, 12)
            listButton.setTextColor(Color.WHITE)

            recyclerButton.background = background(Color.WHITE, 12)
            recyclerButton.setTextColor(purple)

        } else {

            recyclerButton.background = background(purple, 12)
            recyclerButton.setTextColor(Color.WHITE)

            listButton.background = background(Color.WHITE, 12)
            listButton.setTextColor(purple)
        }
    }

    private fun showRecyclerView() {
        showingListView = false
        updateListVisibility()
    }

    private fun showListView() {
        showingListView = true
        updateListVisibility()
    }

    private fun loadReports() {

        reports.clear()
        reports.addAll(databaseHelper.getAllReportItems())

        adapter.notifyDataSetChanged()
        listAdapter.notifyDataSetChanged()

        updateListVisibility()
    }

    private fun searchReports(query: String) {

        reports.clear()

        if (query.isBlank()) {
            reports.addAll(databaseHelper.getAllReportItems())
        } else {
            reports.addAll(databaseHelper.searchReports(query))
        }

        adapter.notifyDataSetChanged()
        listAdapter.notifyDataSetChanged()

        updateListVisibility()
    }

    private fun showDetails(report: ReportItem) {

        AlertDialog.Builder(this)
            .setTitle("📋 Оқиға туралы толық ақпарат")
            .setMessage(
                """
                Оқиға түрі: ${report.type.ifBlank { "Көрсетілмеген" }}

                Оқиға болған жер: ${report.place.ifBlank { "Көрсетілмеген" }}

                Оқиға уақыты: ${report.time.ifBlank { "Көрсетілмеген" }}

                Сипаттамасы:
                ${report.message}

                Байланыс телефоны: ${report.phone.ifBlank { "Көрсетілмеген" }}
                """.trimIndent()
            )
            .setPositiveButton("Жабу", null)
            .show()
    }

    private fun editReport(report: ReportItem) {

        val container = LinearLayout(this)
        container.orientation = LinearLayout.VERTICAL
        container.setPadding(dp(20), dp(8), dp(20), dp(8))

        val typeInput = makeInput(
            "Оқиға түрі",
            report.type
        )

        val placeInput = makeInput(
            "Оқиға болған жер",
            report.place
        )

        val timeInput = makeInput(
            "Оқиға уақыты",
            report.time
        )

        val messageInput = makeInput(
            "Оқиғаның сипаттамасы",
            report.message
        )

        messageInput.minLines = 3
        messageInput.maxLines = 5
        messageInput.gravity = Gravity.TOP

        val phoneInput = makeInput(
            "Байланыс телефоны",
            report.phone
        )

        phoneInput.inputType =
            android.text.InputType.TYPE_CLASS_PHONE

        val fields = listOf(
            typeInput,
            placeInput,
            timeInput,
            messageInput,
            phoneInput
        )

        val hints = listOf(
            "📋 Оқиға түрі",
            "📍 Оқиға болған жер",
            "🕒 Оқиға уақыты",
            "📝 Сипаттамасы",
            "📞 Телефон"
        )

        for (i in fields.indices) {

            val label = makeText(
                hints[i],
                13f,
                dark,
                true
            )

            label.setPadding(0, dp(9), 0, dp(5))
            container.addView(label)

            val params = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )

            params.bottomMargin = dp(4)
            container.addView(fields[i], params)
        }

        val scrollView = ScrollView(this)

        scrollView.addView(
            container,
            ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        val dialog = AlertDialog.Builder(this)
            .setTitle("✏️ Оқиғаны өзгерту")
            .setView(scrollView)
            .setNegativeButton("Болдырмау", null)
            .setPositiveButton("Сақтау", null)
            .create()

        dialog.setOnShowListener {

            dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                .setTextColor(purple)

            dialog.getButton(AlertDialog.BUTTON_NEGATIVE)
                .setTextColor(gray)

            dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                .setOnClickListener {

                    val type = typeInput.text.toString().trim()
                    val place = placeInput.text.toString().trim()
                    val time = timeInput.text.toString().trim()
                    val message = messageInput.text.toString().trim()
                    val phone = phoneInput.text.toString().trim()

                    if (message.isBlank()) {
                        messageInput.error =
                            "Сипаттаманы міндетті түрде толтырыңыз"
                        return@setOnClickListener
                    }

                    val updated = databaseHelper.updateReport(
                        id = report.id,
                        message = message,
                        type = type,
                        place = place,
                        time = time,
                        phone = phone
                    )

                    if (updated) {

                        Toast.makeText(
                            this,
                            "Оқиға сәтті өзгертілді 💜",
                            Toast.LENGTH_SHORT
                        ).show()

                        searchReports(searchInput.text.toString())
                        dialog.dismiss()

                    } else {

                        Toast.makeText(
                            this,
                            "Өзгерту кезінде қате пайда болды",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
        }

        dialog.show()
    }

    private fun deleteReport(report: ReportItem) {

        AlertDialog.Builder(this)
            .setTitle("Оқиғаны жою")
            .setMessage("Бұл хабарламаны дерекқордан жоясыз ба?")
            .setNegativeButton("Жоқ", null)
            .setPositiveButton("Иә, жою") { dialog, _ ->

                val deleted = databaseHelper.deleteReport(report.id)

                if (deleted) {

                    Toast.makeText(
                        this,
                        "Оқиға жойылды",
                        Toast.LENGTH_SHORT
                    ).show()

                    searchReports(searchInput.text.toString())

                } else {

                    Toast.makeText(
                        this,
                        "Жою кезінде қате пайда болды",
                        Toast.LENGTH_SHORT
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

        // HEADER

        val header = LinearLayout(this)
        header.orientation = LinearLayout.VERTICAL
        header.setPadding(dp(20), dp(12), dp(20), dp(12))

        val back = makeText("←  Артқа", 16f, purple, true)
        back.setPadding(0, dp(8), 0, dp(15))

        back.setOnClickListener {
            finish()
        }

        header.addView(back)

        header.addView(
            makeText(
                "Сақталған оқиғалар 📋",
                23f,
                dark,
                true
            )
        )

        val subtitle = makeText(
            "Оқиғалар туралы мәліметтер базасы",
            14f,
            gray
        )

        subtitle.setPadding(0, dp(7), 0, dp(12))
        header.addView(subtitle)

        root.addView(header)

        // SEARCH

        searchInput = EditText(this)

        searchInput.hint = "🔍 Оқиғаны іздеу..."
        searchInput.textSize = 15f
        searchInput.setTextColor(dark)
        searchInput.setHintTextColor(gray)
        searchInput.setSingleLine(true)
        searchInput.setPadding(dp(15), dp(12), dp(15), dp(12))
        searchInput.background = background(Color.WHITE, 14)

        val searchParams = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )

        searchParams.setMargins(
            dp(18),
            dp(4),
            dp(18),
            dp(12)
        )

        root.addView(searchInput, searchParams)

        // LIST TYPE BUTTONS

        val toggleContainer = LinearLayout(this)
        toggleContainer.orientation = LinearLayout.HORIZONTAL
        toggleContainer.setPadding(dp(18), 0, dp(18), dp(10))

        recyclerButton = makeText(
            "RecyclerView",
            14f,
            purple,
            true
        )

        recyclerButton.gravity = Gravity.CENTER
        recyclerButton.setPadding(dp(8), dp(12), dp(8), dp(12))
        recyclerButton.background = background(purple, 12)

        listButton = makeText(
            "ListView",
            14f,
            purple,
            true
        )

        listButton.gravity = Gravity.CENTER
        listButton.setPadding(dp(8), dp(12), dp(8), dp(12))
        listButton.background = background(Color.WHITE, 12)

        toggleContainer.addView(
            recyclerButton,
            LinearLayout.LayoutParams(
                0,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                1f
            ).apply {
                marginEnd = dp(5)
            }
        )

        toggleContainer.addView(
            listButton,
            LinearLayout.LayoutParams(
                0,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                1f
            ).apply {
                marginStart = dp(5)
            }
        )

        root.addView(toggleContainer)

        recyclerButton.setOnClickListener {
            showRecyclerView()
        }

        listButton.setOnClickListener {
            showListView()
        }

        // EMPTY MESSAGE

        emptyText = makeText(
            "Әзірге сақталған оқиғалар жоқ 💜",
            16f,
            gray
        )

        emptyText.gravity = Gravity.CENTER
        emptyText.setPadding(dp(20), dp(30), dp(20), dp(30))

        // RECYCLERVIEW

        recyclerView = RecyclerView(this)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = ReportAdapter(
            reports,
            onItemClick = { report ->
                showDetails(report)
            },
            onEditClick = { report ->
                editReport(report)
            },
            onDeleteClick = { report ->
                deleteReport(report)
            }
        )

        recyclerView.adapter = adapter
        recyclerView.setPadding(dp(18), dp(8), dp(18), dp(15))
        recyclerView.clipToPadding = false

        // LISTVIEW

        listView = ListView(this)

        listView.divider = null
        listView.dividerHeight = 0
        listView.setPadding(dp(18), dp(8), dp(18), dp(15))
        listView.clipToPadding = false
        listView.isVerticalScrollBarEnabled = false

        listAdapter = ReportListAdapter(
            this,
            reports
        ) { report ->
            showDetails(report)
        }

        listView.adapter = listAdapter

        // CONTENT

        val contentContainer = LinearLayout(this)
        contentContainer.orientation = LinearLayout.VERTICAL

        contentContainer.addView(
            emptyText,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        contentContainer.addView(
            recyclerView,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        contentContainer.addView(
            listView,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        root.addView(
            contentContainer,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        // SEARCH LISTENER

        searchInput.addTextChangedListener(
            object : android.text.TextWatcher {

                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                }

                override fun onTextChanged(
                    s: CharSequence?,
                    start: Int,
                    before: Int,
                    count: Int
                ) {
                    searchReports(s?.toString() ?: "")
                }

                override fun afterTextChanged(
                    s: android.text.Editable?
                ) {
                }
            }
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

        loadReports()
    }

    override fun onResume() {
        super.onResume()

        if (
            ::databaseHelper.isInitialized &&
            ::adapter.isInitialized &&
            ::listAdapter.isInitialized &&
            ::searchInput.isInitialized
        ) {
            searchReports(searchInput.text.toString())
        }
    }
}