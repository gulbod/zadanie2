package com.example.zadanie2004

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Находим View по id
        val etName = findViewById<EditText>(R.id.etName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val btnSave = findViewById<Button>(R.id.btnSave)

        // Обрабатываем нажатие кнопки
        btnSave.setOnClickListener {
            // Получаем текст из полей ввода
            val name = etName.text.toString()
            val email = etEmail.text.toString()

            // Проверяем, что поля не пустые (базовая валидация)
            if (name.isNotEmpty() && email.isNotEmpty()) {
                // Создаем Intent для перехода на ProfileActivity
                val intent = Intent(this, ProfileActivity::class.java)

                // Передаем данные с помощью Intent
                intent.putExtra("EXTRA_NAME", name)
                intent.putExtra("EXTRA_EMAIL", email)

                // Запускаем ProfileActivity
                startActivity(intent)
            } else {
                // Можно показать сообщение об ошибке (например, через Toast)
                android.widget.Toast.makeText(this, "Заполните все поля", android.widget.Toast.LENGTH_SHORT).show()
            }
        }
    }
}