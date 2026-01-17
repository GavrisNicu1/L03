package com.example.galerieimaginiapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class DetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        val editText = findViewById<EditText>(R.id.editTextDescriere)
        val btnBack = findViewById<Button>(R.id.btnBack)

        val descriereVeche = intent.getStringExtra("descriere_veche")
        editText.setText(descriereVeche)

        btnBack.setOnClickListener {
            val resultIntent = Intent()
            resultIntent.putExtra("descriere_noua", editText.text.toString())
            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }
}