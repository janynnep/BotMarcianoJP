package com.example.botmarcianojp

import android.os.Bundle
import android.content.Intent
import android.widget.Button
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MathActivity : AppCompatActivity() {

    private lateinit var operationSpinner: Spinner
    private lateinit var operand1EditText: EditText
    private lateinit var operand2EditText: EditText
    private lateinit var calculateButton: Button

    private val marcianoAvancado = MarcianoAvancado()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_math)

        operationSpinner = findViewById(R.id.operationSpinner)
        operand1EditText = findViewById(R.id.operand1EditText)
        operand2EditText = findViewById(R.id.operand2EditText)
        calculateButton = findViewById(R.id.calculateButton)

        val operations = listOf("some", "subtraia", "multiplique", "divida")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, operations)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        operationSpinner.adapter = adapter

        calculateButton.setOnClickListener {
            val operation = operationSpinner.selectedItem.toString()
            val op1 = operand1EditText.text.toString().toDoubleOrNull()
            val op2 = operand2EditText.text.toString().toDoubleOrNull()

            if (op1 == null || op2 == null) {
                Toast.makeText(this, "Digite dois números válidos!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val resposta = marcianoAvancado.responda(operation, op1, op2)

            val intent = Intent(this, ResponseActivity::class.java)
            intent.putExtra("resposta", resposta)
            startActivity(intent)
        }
    }
}

