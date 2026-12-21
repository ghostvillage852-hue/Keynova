package com.keynova.keyboard

import android.inputmethodservice.InputMethodService
import android.graphics.Color
import android.view.View
import android.view.Gravity
import android.view.inputmethod.InputConnection
import android.widget.*

class KeynovaIME : InputMethodService() {

    override fun onCreateInputView(): View {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(5, 8, 5, 8)
            setBackgroundColor(Color.rgb(8, 19, 22))
        }

        val title = TextView(this).apply {
            text = "KEYNOVA  ✨"
            textSize = 20f
            gravity = Gravity.CENTER
            setTextColor(Color.rgb(32, 201, 181))
            setPadding(5, 12, 5, 12)
        }

        layout.addView(title)

        val rows = listOf(
            "QWERTYUIOP",
            "ASDFGHJKL",
            "ZXCVBNM"
        )

        rows.forEach { row ->
            val line = LinearLayout(this).apply {
                gravity = Gravity.CENTER
            }

            row.forEach { letter ->
                val key = Button(this).apply {
                    text = letter.toString()
                    textSize = 15f
                    setTextColor(Color.WHITE)
                    setBackgroundColor(Color.rgb(18, 45, 52))
                    setPadding(0, 4, 0, 4)

                    setOnClickListener {
                        currentInputConnection
                            ?.commitText(letter.toString().lowercase(), 1)
                    }
                }

                line.addView(
                    key,
                    LinearLayout.LayoutParams(0, 48, 1f).apply {
                        setMargins(2, 3, 2, 3)
                    }
                )
            }

            layout.addView(line)
        }

        val bottom = LinearLayout(this).apply {
            gravity = Gravity.CENTER
        }

        val space = Button(this).apply {
            text = "SPACE"
            setOnClickListener {
                currentInputConnection?.commitText(" ", 1)
            }
        }

        val delete = Button(this).apply {
            text = "⌫"
            setOnClickListener {
                currentInputConnection?.deleteSurroundingText(1, 0)
            }
        }

        bottom.addView(space, LinearLayout.LayoutParams(0, 48, 3f))
        bottom.addView(delete, LinearLayout.LayoutParams(0, 48, 1f))

        layout.addView(bottom)

        return layout
    }
}
