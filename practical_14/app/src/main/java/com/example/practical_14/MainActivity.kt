package com.example.practical_14

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.*

class MainActivity : AppCompatActivity() {

    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        progressBar = findViewById(R.id.progressBar)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            // Викликаємо корутину
            startLongRunningTask()
        }
    }

    private fun startLongRunningTask() {
        // Використовуємо корутину для виконання фонової роботи
        CoroutineScope(Dispatchers.Main).launch {
            progressBar.visibility = View.VISIBLE

            // Симуляція довготривалої операції
            val result = withContext(Dispatchers.IO) {
                delay(5000)  // Затримка 5 секунд
                "Task Completed"
            }

            // Оновлюємо UI після завершення корутини
            progressBar.visibility = View.GONE
            Toast.makeText(this@MainActivity, result, Toast.LENGTH_SHORT).show()
        }
    }
}
