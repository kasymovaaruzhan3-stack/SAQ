package com.example.saq

import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ReportAdapter(
    private val reports: ArrayList<ReportItem>,
    private val onItemClick: (ReportItem) -> Unit,
    private val onEditClick: (ReportItem) -> Unit,
    private val onDeleteClick: (ReportItem) -> Unit
) : RecyclerView.Adapter<ReportAdapter.ReportViewHolder>() {

    private val purple = Color.rgb(108, 60, 233)
    private val dark = Color.rgb(55, 48, 75)
    private val gray = Color.rgb(115, 108, 130)

    class ReportViewHolder(
        val card: LinearLayout
    ) : RecyclerView.ViewHolder(card)

    private fun dp(value: Int): Int {
        return (value * cardDensity).toInt()
    }

    companion object {
        private var cardDensity = 1f
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ReportViewHolder {

        cardDensity = parent.resources.displayMetrics.density

        val card = LinearLayout(parent.context)
        card.orientation = LinearLayout.VERTICAL
        card.setPadding(dp(17), dp(16), dp(17), dp(16))

        val background = GradientDrawable()
        background.setColor(Color.WHITE)
        background.cornerRadius = dp(18).toFloat()

        card.background = background
        card.elevation = dp(3).toFloat()

        val params = RecyclerView.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )

        params.bottomMargin = dp(12)
        card.layoutParams = params

        return ReportViewHolder(card)
    }

    override fun onBindViewHolder(
        holder: ReportViewHolder,
        position: Int
    ) {
        val report = reports[position]
        val context = holder.card.context
        val card = holder.card

        card.removeAllViews()

        val title = TextView(context)
        title.text = "📋 ${report.type.ifBlank { "Оқиға туралы хабарлама" }}"
        title.textSize = 17f
        title.setTextColor(dark)
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD)
        card.addView(title)

        val place = TextView(context)
        place.text = "📍 ${report.place.ifBlank { "Көрсетілмеген" }}"
        place.textSize = 14f
        place.setTextColor(gray)
        place.setPadding(0, dp(10), 0, 0)
        card.addView(place)

        val time = TextView(context)
        time.text = "🕒 ${report.time.ifBlank { "Көрсетілмеген" }}"
        time.textSize = 14f
        time.setTextColor(gray)
        time.setPadding(0, dp(6), 0, 0)
        card.addView(time)

        val description = TextView(context)
        description.text = report.message
        description.textSize = 13f
        description.setTextColor(dark)
        description.maxLines = 3
        description.setPadding(0, dp(10), 0, 0)
        card.addView(description)

        val buttons = LinearLayout(context)
        buttons.orientation = LinearLayout.HORIZONTAL
        buttons.gravity = Gravity.END
        buttons.setPadding(0, dp(12), 0, 0)

        val detailButton = createButton(
            context,
            "Толық оқу",
            Color.WHITE,
            purple
        )

        detailButton.setOnClickListener {
            onItemClick(report)
        }

        val editButton = createButton(
            context,
            "Өзгерту",
            purple,
            Color.rgb(239, 233, 255)
        )

        editButton.setOnClickListener {
            onEditClick(report)
        }

        val deleteButton = createButton(
            context,
            "Жою",
            Color.rgb(210, 55, 75),
            Color.rgb(255, 238, 241)
        )

        deleteButton.setOnClickListener {
            onDeleteClick(report)
        }

        val buttonParams = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.WRAP_CONTENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )

        buttonParams.marginEnd = dp(6)

        buttons.addView(detailButton, buttonParams)
        buttons.addView(editButton, buttonParams)
        buttons.addView(deleteButton)

        card.addView(buttons)

        card.setOnClickListener {
            onItemClick(report)
        }
    }

    private fun createButton(
        context: android.content.Context,
        text: String,
        textColor: Int,
        backgroundColor: Int
    ): TextView {

        return TextView(context).apply {
            this.text = text
            textSize = 12f
            setTextColor(textColor)
            gravity = Gravity.CENTER
            setPadding(dp(11), dp(9), dp(11), dp(9))

            background = GradientDrawable().apply {
                setColor(backgroundColor)
                cornerRadius = dp(10).toFloat()
            }
        }
    }

    override fun getItemCount(): Int {
        return reports.size
    }
}