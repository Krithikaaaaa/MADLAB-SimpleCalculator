package com.example.simplecalculator

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val num1 = findViewById<EditText>(R.id.etNumber1)
        val num2 = findViewById<EditText>(R.id.etNumber2)

        val addBtn = findViewById<Button>(R.id.btnAdd)
        val subBtn = findViewById<Button>(R.id.btnSubtract)
        val mulBtn = findViewById<Button>(R.id.btnMultiply)
        val divBtn = findViewById<Button>(R.id.btnDivide)

        val resultText = findViewById<TextView>(R.id.tvResult)

        fun getNumbers(): Pair<Double, Double>? {
            val first = num1.text.toString()
            val second = num2.text.toString()

            if (first.isEmpty() || second.isEmpty()) {
                Toast.makeText(this, "Enter both numbers", Toast.LENGTH_SHORT).show()
                return null
            }

            return Pair(first.toDouble(), second.toDouble())
        }

        addBtn.setOnClickListener {
            getNumbers()?.let {
                resultText.text = "Result: ${it.first + it.second}"
            }
        }

        subBtn.setOnClickListener {
            getNumbers()?.let {
                resultText.text = "Result: ${it.first - it.second}"
            }
        }

        mulBtn.setOnClickListener {
            getNumbers()?.let {
                resultText.text = "Result: ${it.first * it.second}"
            }
        }

        divBtn.setOnClickListener {
            getNumbers()?.let {
                if (it.second == 0.0) {
                    Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show()
                } else {
                    resultText.text = "Result: ${it.first / it.second}"
                }
            }
        }
    }
}