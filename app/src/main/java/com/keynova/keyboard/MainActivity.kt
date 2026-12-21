package com.keynova.keyboard

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(8, 19, 22)
        window.navigationBarColor = Color.rgb(8, 19, 22)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 30, 24, 30)
            setBackgroundColor(Color.rgb(8, 19, 22))
        }

        val title = TextView(this).apply {
            text = "KEYNOVA"
            textSize = 34f
            setTextColor(Color.rgb(32, 201, 181))
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "TYPE BEYOND LIMITS."
            textSize = 13f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val mode = Spinner(this)
        mode.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            listOf("বাংলা", "English", "Banglish")
        )

        val demo = EditText(this).apply {
            hint = "Start typing..."
            textSize = 18f
            setTextColor(Color.WHITE)
            setHintTextColor(Color.GRAY)
            setBackgroundColor(Color.rgb(18, 35, 41))
        }

        val button = Button(this).apply {
            text = "ENABLE KEYBOARD"
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "Keyboard engine coming soon!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(mode)
        layout.addView(demo)
        layout.addView(button)

        setContentView(layout)
    }
}
