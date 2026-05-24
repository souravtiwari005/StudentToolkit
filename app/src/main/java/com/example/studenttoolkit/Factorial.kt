package com.example.studenttoolkit

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Factorial : AppCompatActivity() {

    lateinit var inputNumber: EditText
    lateinit var findBtn: Button
    lateinit var factResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_factorial)

        inputNumber = findViewById(R.id.inputNumber)
        findBtn = findViewById(R.id.findBtn)
        factResult = findViewById(R.id.factResult)

        findBtn.setOnClickListener {

            val num = inputNumber.text.toString().toInt()

            factResult.text =
                "Factorial = ${factorial(num)}"

        }

    }

    fun factorial(n:Int):Int{

        if(n==1)
        {
            return 1
        }

        return n * factorial(n-1)

    }

}