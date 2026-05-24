package com.example.studenttoolkit

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Calculator : AppCompatActivity() {

    lateinit var result: TextView

    var first = 0.0
    var second = 0.0
    var operator = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calculator)

        result = findViewById(R.id.result)

        val b0=findViewById<Button>(R.id.b0)
        val b1=findViewById<Button>(R.id.b1)
        val b2=findViewById<Button>(R.id.b2)
        val b3=findViewById<Button>(R.id.b3)
        val b4=findViewById<Button>(R.id.b4)
        val b5=findViewById<Button>(R.id.b5)
        val b6=findViewById<Button>(R.id.b6)
        val b7=findViewById<Button>(R.id.b7)
        val b8=findViewById<Button>(R.id.b8)
        val b9=findViewById<Button>(R.id.b9)

        val plus=findViewById<Button>(R.id.plusBtn)
        val minus=findViewById<Button>(R.id.minusBtn)
        val mul=findViewById<Button>(R.id.mulBtn)
        val div=findViewById<Button>(R.id.divBtn)

        val equal=findViewById<Button>(R.id.equalBtn)
        val clear=findViewById<Button>(R.id.clearBtn)
        val back=findViewById<Button>(R.id.backBtn)
        val mod=findViewById<Button>(R.id.modBtn)
        val dot=findViewById<Button>(R.id.dotBtn)

        fun append(num:String){

            if(result.text.toString()=="0")
            {
                result.text=num
            }
            else
            {
                result.text=result.text.toString()+num
            }

        }

        b0.setOnClickListener { append("0") }
        b1.setOnClickListener { append("1") }
        b2.setOnClickListener { append("2") }
        b3.setOnClickListener { append("3") }
        b4.setOnClickListener { append("4") }
        b5.setOnClickListener { append("5") }
        b6.setOnClickListener { append("6") }
        b7.setOnClickListener { append("7") }
        b8.setOnClickListener { append("8") }
        b9.setOnClickListener { append("9") }

        dot.setOnClickListener {

            if(!result.text.contains("."))
            {
                result.append(".")
            }

        }

        plus.setOnClickListener {
            first=result.text.toString().toDouble()
            operator="+"
            result.text="0"
        }

        minus.setOnClickListener {
            first=result.text.toString().toDouble()
            operator="-"
            result.text="0"
        }

        mul.setOnClickListener {
            first=result.text.toString().toDouble()
            operator="*"
            result.text="0"
        }

        div.setOnClickListener {
            first=result.text.toString().toDouble()
            operator="/"
            result.text="0"
        }

        mod.setOnClickListener {
            first=result.text.toString().toDouble()
            operator="%"
            result.text="0"
        }

        equal.setOnClickListener {

            second=result.text.toString().toDouble()

            var ans=0.0

            when(operator){

                "+" -> ans=first+second
                "-" -> ans=first-second
                "*" -> ans=first*second
                "/" -> ans=first/second
                "%" -> ans=first%second

            }

            if(ans%1==0.0)
            {
                result.text=ans.toInt().toString()
            }
            else
            {
                result.text=ans.toString()
            }

        }

        clear.setOnClickListener {

            result.text="0"
            first=0.0
            second=0.0
            operator=""

        }

        back.setOnClickListener {

            val text=result.text.toString()

            if(text.length>1)
            {
                result.text=text.dropLast(1)
            }
            else
            {
                result.text="0"
            }
        }

    }
}
