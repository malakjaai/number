package com.example.picker;

import android.R
import android.os.Bundle
import android.widget.NumberPicker
import android.widget.NumberPicker.OnValueChangeListener
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.picker.activity_main
import com.example.picker.numberPicker
import com.example.picker.textViewSelected

private val Unit.textViewSelected: Int
private val Unit.numberPicker: Int
private val Unit.activity_main: Any

class MainActivity : AppCompatActivity() {
    var numberPicker: NumberPicker? = null
    var textViewSelected: TextView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        numberPicker = findViewById<NumberPicker?>(R.id.numberPicker)
        textViewSelected = findViewById<TextView?>(R.id.textViewSelected)


        numberPicker!!.setMinValue(0)
        numberPicker!!.setMaxValue(10)
        numberPicker!!.setValue(5)

        numberPicker!!.setOnValueChangedListener(object : OnValueChangeListener {
            override fun onValueChange(picker: NumberPicker?, oldVal: Int, newVal: Int) {
                textViewSelected!!.setText("Valeur choisie : " + newVal)
                Toast.makeText(
                    this@MainActivity,
                    "Vous avez choisi : " + newVal,
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }
}