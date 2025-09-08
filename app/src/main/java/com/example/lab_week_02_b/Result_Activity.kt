package com.example.lab_week_02_b

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    companion object {
        private const val COLOR_KEY = "COLOR_KEY"
        private const val ERROR_KEY = "ERROR_KEY"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val colorDisplayTextView: TextView = findViewById(R.id.color_display_textview)
        val receivedColor = intent.getStringExtra(COLOR_KEY)

        if (receivedColor != null) {
            colorDisplayTextView.text = "Received Color: #$receivedColor"
            if (receivedColor.uppercase() != "FFFFFF") {
                val resultIntent = Intent()
                resultIntent.putExtra(ERROR_KEY, true)
                setResult(Activity.RESULT_OK, resultIntent)
            } else {
                setResult(Activity.RESULT_OK)
            }
        } else {
            colorDisplayTextView.text = "No color code received."
            val resultIntent = Intent()
            resultIntent.putExtra(ERROR_KEY, true)
            setResult(Activity.RESULT_OK, resultIntent)
        }
    }
}


