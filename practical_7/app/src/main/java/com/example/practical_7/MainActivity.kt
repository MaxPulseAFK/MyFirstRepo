package com.example.practical_7

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nextButton: Button = findViewById(R.id.next_button)
        nextButton.setOnClickListener {
            // Створюємо Intent для переходу на SecondActivity та передаємо дані
            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("message", "Hello from MainActivity!")
            startActivity(intent)
        }
    }
}
