package com.example.cinemahub

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.cinemahub.model.Film
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup

class DettaglioFilmActivity : AppCompatActivity() {

    private var orarioSelezionato: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dettaglio_film)

        // Prendi il film passato dall'Intent
        val film = intent.getSerializableExtra(MainActivity.EXTRA_FILM) as? Film
        if (film == null) {
            finish()
            return
        }

        // Collega le view
        val imgPoster = findViewById<ImageView>(R.id.imgPosterGrande)
        val tvTitolo = findViewById<TextView>(R.id.tvTitolo)
        val tvGenere = findViewById<TextView>(R.id.tvGenere)
        val tvDurata = findViewById<TextView>(R.id.tvDurata)
        val tvVoto = findViewById<TextView>(R.id.tvVoto)
        val tvDescrizione = findViewById<TextView>(R.id.tvDescrizione)
        val chipGroupOrari = findViewById<ChipGroup>(R.id.chipGroupOrari)
        val btnPrenota = findViewById<Button>(R.id.btnPrenota)
        val btnBack = findViewById<ImageView>(R.id.btnBack)

        // Popola i dati
        imgPoster.setImageResource(film.immagineRes)
        tvTitolo.text = film.titolo
        tvGenere.text = film.genere
        tvDurata.text = film.durata
        tvVoto.text = "⭐ ${film.voto}"
        tvDescrizione.text = film.descrizione

        // Crea un Chip per ogni orario
        film.orari.forEach { orario ->
            val chip = Chip(this)
            chip.text = orario
            chip.isCheckable = true
            chip.setOnCheckedChangeListener { _, isChecked ->
                if (isChecked) {
                    orarioSelezionato = orario
                    btnPrenota.isEnabled = true
                    btnPrenota.text = "Prenota per le $orario"
                }
            }
            chipGroupOrari.addView(chip)
        }

        // Bottone prenota
        btnPrenota.isEnabled = false
        btnPrenota.setOnClickListener {
            if (orarioSelezionato == null) {
                Toast.makeText(this, "Seleziona un orario", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val intent = Intent(this, PrenotazioneActivity::class.java)
            intent.putExtra(MainActivity.EXTRA_FILM, film)
            intent.putExtra(PrenotazioneActivity.EXTRA_ORARIO, orarioSelezionato)
            startActivity(intent)
        }

        // Bottone indietro
        btnBack.setOnClickListener { finish() }
    }
}
