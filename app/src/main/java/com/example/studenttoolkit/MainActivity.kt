package com.example.studenttoolkit

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var evenCard:Button
    lateinit var factCard:Button
    lateinit var calCard:Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        evenCard=findViewById(R.id.evenCard)
        factCard=findViewById(R.id.factCard)
        calCard=findViewById(R.id.calCard)

        evenCard.setOnClickListener {
            startActivity(
                Intent(this,EvenOdd::class.java)
            )
        }

        factCard.setOnClickListener {
            startActivity(
                Intent(this,Factorial::class.java)
            )
        }

        calCard.setOnClickListener {
            startActivity(
                Intent(this,Calculator::class.java)
            )
        }

    }
}
