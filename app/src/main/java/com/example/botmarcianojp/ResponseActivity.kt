package com.example.botmarcianojp

import android.os.Bundle
import android.content.Intent
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResponseActivity : AppCompatActivity() {
    private lateinit var responseText: TextView
    private lateinit var backButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_response)

        responseText = findViewById(R.id.responseText)
        backButton = findViewById(R.id.backButton)

        val resposta = intent.getStringExtra("resposta")
        responseText.text = resposta

        backButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
            finish() // Volta para a tela principal
        }
    }
}