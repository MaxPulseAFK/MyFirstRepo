package com.example.practical_8

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val openThirdButton: Button = findViewById(R.id.open_third_button)
        openThirdButton.setOnClickListener {
            // Створюємо Intent з відповідною дією
            val intent = Intent("com.example.ACTION_VIEW_THIRD")
            startActivity(intent)
        }
    }
}
