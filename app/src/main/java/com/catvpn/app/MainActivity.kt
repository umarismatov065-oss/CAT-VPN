package com.catvpn.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private val backgroundColor = Color.rgb(10, 14, 22)
    private val blueColor = Color.rgb(0, 190, 255)
    private val textColor = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = backgroundColor
        window.navigationBarColor = backgroundColor

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(28, 40, 28, 28)
            setBackgroundColor(backgroundColor)
        }

        fun addText(
            text: String,
            size: Float,
            color: Int,
            bold: Boolean = false
        ) {
            val view = TextView(this).apply {
                this.text = text
                textSize = size
                setTextColor(color)
                gravity = Gravity.CENTER
                if (bold) setTypeface(null, Typeface.BOLD)
                setPadding(8, 12, 8, 12)
            }
            root.addView(
                view,
                LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
            )
        }

        addText("🐱 CAT VPN", 32f, blueColor, true)
        addText("ТВОЁ БЕЗОПАСНОЕ ПОДКЛЮЧЕНИЕ", 13f, textColor)
        addText("● НЕ ПОДКЛЮЧЕНО", 18f, Color.LTGRAY, true)

        val spacer = View(this)
        root.addView(
            spacer,
            LinearLayout.LayoutParams(1, 45)
        )

        addText("Выбери страну", 20f, textColor, true)

        val countries = arrayOf(
            "Автоматически",
            "Чехия",
            "Германия",
            "Нидерланды",
            "США"
        )

        val spinner = android.widget.Spinner(this)
        val adapter = android.widget.ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            countries
        )
        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )
        spinner.adapter = adapter
        root.addView(
            spinner,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                55
            )
        )

        val connectButton = Button(this).apply {
            text = "СЕРВЕР НЕ НАСТРОЕН"
            isEnabled = false
        }
        root.addView(
            connectButton,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                60
            ).apply {
                topMargin = 30
            }
        )

        addText("Тариф CAT VPN", 20f, blueColor, true)
        addText("3 дня бесплатно", 18f, textColor)
        addText("Затем 300 ₽ / месяц", 17f, textColor)
        addText("Оплата вручную · Без автосписаний", 13f, Color.LTGRAY)

        addText(
            "VPN-сервер пока не подключён. " +
                "Это демонстрационный экран.",
            13f,
            Color.LTGRAY
        )

        setContentView(root)
    }
}
