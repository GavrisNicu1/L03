package com.example.galerieimaginiapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val imagini = listOf(R.drawable.imagine1, R.drawable.imagine2, R.drawable.imagine3)
    private val descrieri = mutableListOf("Descriere Imagine 1", "Descriere Imagine 2", "Descriere Imagine 3")
    private var indexCurent = 0

    // 1. Definim launcher-ul care va primi rezultatul
    private lateinit var editLauncher: ActivityResultLauncher<Intent>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 2. Initializăm launcher-ul
        editLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val nouaDescriere = result.data?.getStringExtra("descriere_noua")
                if (nouaDescriere != null) {
                    // Salvăm noua descriere în lista noastră
                    descrieri[indexCurent] = nouaDescriere
                    // Actualizăm fragmentul ca să afișeze noul text
                    afiseazaFragment()
                }
            }
        }

        afiseazaFragment()

        val btnNext = findViewById<Button>(R.id.btnNext)
        val btnPrev = findViewById<Button>(R.id.btnPrev)
        val btnDetails = findViewById<Button>(R.id.btnDetails)

        btnNext.setOnClickListener {
            if (indexCurent < imagini.size - 1) {
                indexCurent++
                afiseazaFragment()
            }
        }

        btnPrev.setOnClickListener {
            if (indexCurent > 0) {
                indexCurent--
                afiseazaFragment()
            }
        }

        btnDetails.setOnClickListener {
            val intent = Intent(this, DetailsActivity::class.java)
            intent.putExtra("descriere_veche", descrieri[indexCurent])
            // 3. Folosim launcher-ul în loc de startActivity simplu
            editLauncher.launch(intent)
        }
    }

    private fun afiseazaFragment() {
        val fragment = ContentFragment.newInstance(imagini[indexCurent], descrieri[indexCurent])
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}