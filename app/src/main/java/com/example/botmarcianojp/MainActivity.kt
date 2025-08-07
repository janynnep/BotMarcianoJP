package com.example.botmarcianojp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editText: EditText
    private lateinit var sendButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editText = findViewById(R.id.inputMessage)
        sendButton = findViewById(R.id.sendButton)

        sendButton.setOnClickListener {
            val mensagem = editText.text.toString().trim()

            if (mensagem.equals("matematica", ignoreCase = true) ||
                mensagem.equals("matemática", ignoreCase = true)) {
                // Ir para a tela de matemática
                val intent = Intent(this, MathActivity::class.java)
                startActivity(intent)
            } else {
                // Usar o Marciano comum para responder
                val resposta = Marciano().responda(mensagem)

                val intent = Intent(this, ResponseActivity::class.java)
                intent.putExtra("resposta", resposta)
                startActivity(intent)
            }

        }
    }

    override fun onResume() {
        super.onResume()
        editText.text.clear()
    }
}
