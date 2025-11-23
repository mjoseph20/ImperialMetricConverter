package com.example.imperialmetricconverter

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    private lateinit var enterInches : EditText
    private lateinit var convertButton : Button
    private lateinit var textViewCentimeters : TextView
    private val inchValue = 2.54

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        enterInches = findViewById(R.id.editTextInches)
        convertButton = findViewById(R.id.button_convert)
        textViewCentimeters = findViewById(R.id.textViewConvert)

        convertButton.setOnClickListener {
            if (!enterInches.text.toString().isEmpty()) {
                val result = enterInches.text.toString().toDouble() * inchValue
                textViewCentimeters.text = result.toString()
            } else {
                textViewCentimeters.text = getString(R.string.else_text)
            }
        }
    }
}
