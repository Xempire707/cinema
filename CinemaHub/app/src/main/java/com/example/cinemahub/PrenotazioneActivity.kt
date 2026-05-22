package com.example.cinemahub

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.cinemahub.model.Film
import java.util.UUID

class PrenotazioneActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_ORARIO = "extra_orario"
    }

    private val postiOccupati = setOf(2, 5, 9, 14, 17, 22, 28, 31)
    private val postiSelezionati = mutableSetOf<Int>()
    private var numeroPosti = 1
    private val bottoniPosti = mutableListOf<Button>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_prenotazione)

        val film = intent.getSerializableExtra(MainActivity.EXTRA_FILM) as? Film
        val orario = intent.getStringExtra(EXTRA_ORARIO) ?: ""

        val tvFilmOrario = findViewById<TextView>(R.id.tvFilmOrario)
        val etNome = findViewById<EditText>(R.id.etNome)
        val spinnerPosti = findViewById<Spinner>(R.id.spinnerPosti)
        val gridPosti = findViewById<GridLayout>(R.id.gridPosti)
        val btnConferma = findViewById<Button>(R.id.btnConferma)
        val btnBack = findViewById<ImageView>(R.id.btnBack)

        tvFilmOrario.text = "${film?.titolo} · $orario"

        // Spinner numero posti
        val opzioni = arrayOf("1 posto", "2 posti", "3 posti", "4 posti")
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, opzioni)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerPosti.adapter = spinnerAdapter
        spinnerPosti.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                numeroPosti = position + 1
                postiSelezionati.clear()
                aggiornaBottoniPosti()
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        // Griglia posti (4 file x 8 colonne = 32 posti)
        for (i in 0 until 32) {
            val btn = Button(this)
            btn.text = "${i + 1}"
            btn.textSize = 10f

            val params = GridLayout.LayoutParams()
            params.width = 0
            params.height = GridLayout.LayoutParams.WRAP_CONTENT
            params.columnSpec = GridLayout.spec(i % 8, 1f)
            params.rowSpec = GridLayout.spec(i / 8)
            params.setMargins(4, 4, 4, 4)
            btn.layoutParams = params

            when {
                postiOccupati.contains(i) -> {
                    btn.setBackgroundColor(getColor(R.color.posto_occupato))
                    btn.isEnabled = false
                }
                else -> {
                    btn.setBackgroundColor(getColor(R.color.posto_libero))
                    btn.setOnClickListener { togliPosto(i, btn) }
                }
            }
            gridPosti.addView(btn)
            bottoniPosti.add(btn)
        }

        // Conferma prenotazione
        btnConferma.setOnClickListener {
            val nome = etNome.text.toString().trim()
            if (nome.isEmpty()) {
                Toast.makeText(this, "Inserisci il tuo nome", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (postiSelezionati.size < numeroPosti) {
                Toast.makeText(this, "Seleziona $numeroPosti posto/i", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val codice = UUID.randomUUID().toString().take(8).uppercase()
            val intent = Intent(this, ConfermaActivity::class.java)
            intent.putExtra(MainActivity.EXTRA_FILM, film)
            intent.putExtra(EXTRA_ORARIO, orario)
            intent.putExtra("extra_nome", nome)
            intent.putExtra("extra_posti", numeroPosti)
            intent.putExtra("extra_codice", codice)
            startActivity(intent)
        }

        btnBack.setOnClickListener { finish() }
    }

    private fun togliPosto(index: Int, btn: Button) {
        if (postiSelezionati.contains(index)) {
            postiSelezionati.remove(index)
            btn.setBackgroundColor(getColor(R.color.posto_libero))
        } else {
            if (postiSelezionati.size >= numeroPosti) {
                Toast.makeText(this, "Puoi selezionare massimo $numeroPosti posti", Toast.LENGTH_SHORT).show()
                return
            }
            postiSelezionati.add(index)
            btn.setBackgroundColor(getColor(R.color.posto_selezionato))
        }
    }

    private fun aggiornaBottoniPosti() {
        bottoniPosti.forEachIndexed { index, btn ->
            if (!postiOccupati.contains(index)) {
                btn.setBackgroundColor(getColor(R.color.posto_libero))
            }
        }
    }
}
