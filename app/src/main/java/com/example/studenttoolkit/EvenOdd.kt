package com.example.studenttoolkit

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class EvenOdd : AppCompatActivity() {

    lateinit var numberInput: EditText
    lateinit var checkBtn: Button
    lateinit var resultText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_even_odd)

        numberInput = findViewById(R.id.numberInput)
        checkBtn = findViewById(R.id.checkBtn)
        resultText = findViewById(R.id.resultText)

        checkBtn.setOnClickListener {

            val num = numberInput.text.toString().toInt()

            if(num % 2 == 0)
            {
                resultText.text = "Even Number"
            }
            else
            {
                resultText.text = "Odd Number"
            }

        }

    }
}
