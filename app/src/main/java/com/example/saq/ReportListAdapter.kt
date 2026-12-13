package com.example.saq

import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.LinearLayout
import android.widget.TextView

class ReportListAdapter(
    private val context: Context,
    private val reports: ArrayList<ReportItem>,
    private val onItemClick: (ReportItem) -> Unit
) : BaseAdapter() {

    private val purple = Color.rgb(108, 60, 233)
    private val dark = Color.rgb(55, 48, 75)
    private val gray = Color.rgb(115, 108, 130)

    private fun dp(value: Int): Int {
        return (value * context.resources.displayMetrics.density).toInt()
    }

    override fun getCount(): Int = reports.size

    override fun getItem(position: Int): ReportItem {
        return reports[position]
    }

    override fun getItemId(position: Int): Long {
        return reports[position].id.toLong()
    }

    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup
    ): View {

        val report = getItem(position)

        val card = convertView as? LinearLayout
            ?: LinearLayout(context).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp(16), dp(15), dp(16), dp(15))
                background = GradientDrawable().apply {
                    setColor(Color.WHITE)
                    cornerRadius = dp(18).toFloat()
                }
                elevation = dp(2).toFloat()
                isClickable = true
                isFocusable = true
            }

        card.removeAllViews()

        val title = TextView(context).apply {
            text = "📋 ${report.type.ifBlank { "Оқиға туралы хабарлама" }}"
            textSize = 16f
            setTextColor(dark)
            setTypeface(null, Typeface.BOLD)
        }

        val place = TextView(context).apply {
            text = "📍 ${report.place.ifBlank { "Орны көрсетілмеген" }}"
            textSize = 13f
            setTextColor(gray)
            setPadding(0, dp(7), 0, dp(5))
        }

        val date = TextView(context).apply {
            text = "🕒 ${report.date}"
            textSize = 12f
            setTextColor(gray)
        }

        val description = TextView(context).apply {
            text = report.message
            textSize = 14f
            setTextColor(dark)
            maxLines = 2
            setPadding(0, dp(8), 0, dp(5))
        }

        val details = TextView(context).apply {
            text = "Толық ақпаратты оқу →"
            textSize = 13f
            setTextColor(purple)
            setTypeface(null, Typeface.BOLD)
            gravity = Gravity.END
            setPadding(0, dp(8), 0, 0)
        }

        card.addView(title)
        card.addView(place)
        card.addView(date)
        card.addView(description)
        card.addView(details)

        card.setOnClickListener {
            onItemClick(report)
        }

        return card
    }
}