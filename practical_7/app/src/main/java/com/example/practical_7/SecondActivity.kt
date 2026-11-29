package com.example.practical_7

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val message = intent.getStringExtra("message")
        val textView: TextView = findViewById(R.id.message_text)
        textView.text = message

        val returnButton: Button = findViewById(R.id.return_button)
        returnButton.setOnClickListener {
            // Повернення назад до MainActivity
            finish()
        }
    }
}
