package com.example.temperatureconverter

import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Edge-to-edge fix
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // UI elements
        val editText = findViewById<EditText>(R.id.editTextTemp)
        val btnToF = findViewById<Button>(R.id.btnToFahrenheit)
        val btnToC = findViewById<Button>(R.id.btnToCelsius)
        val resultText = findViewById<TextView>(R.id.textResult)

        // Celsius → Fahrenheit
        btnToF.setOnClickListener {
            val input = editText.text.toString()

            if (input.isNotEmpty()) {
                val celsius = input.toDouble()
                val fahrenheit = (celsius * 9 / 5) + 32
                resultText.text = "Result: %.2f °F".format(fahrenheit)
            } else {
                resultText.text = "Please enter a value"
            }
        }

        // Fahrenheit → Celsius
        btnToC.setOnClickListener {
            val input = editText.text.toString()

            if (input.isNotEmpty()) {
                val fahrenheit = input.toDouble()
                val celsius = (fahrenheit - 32) * 5 / 9
                resultText.text = "Result: %.2f °C".format(celsius)
            } else {
                resultText.text = "Please enter a value"
            }
        }
    }
}