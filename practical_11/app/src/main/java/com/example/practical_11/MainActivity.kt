package com.example.practical_11

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var userAdapter: UserAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        userAdapter = UserAdapter()
        recyclerView.adapter = userAdapter

        fetchUsers()
    }

    private fun fetchUsers() {
        // Виконання асинхронного запиту
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val users = RetrofitClient.apiService.getUsers()
                withContext(Dispatchers.Main) {
                    userAdapter.submitList(users)
                }
            } catch (e: Exception) {
                // Обробка помилок
                e.printStackTrace()
            }
        }
    }
}
