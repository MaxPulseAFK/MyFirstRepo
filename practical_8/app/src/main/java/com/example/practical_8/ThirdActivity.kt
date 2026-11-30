package com.example.practical_8

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ThirdActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_third)

        val textView: TextView = findViewById(R.id.textView)
        textView.text = "Welcome to Third Activity via Intent Filter!"
    }
}
