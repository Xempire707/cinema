package com.example.cinemahub

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.cinemahub.model.Film

class ConfermaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_conferma)

        val film = intent.getSerializableExtra(MainActivity.EXTRA_FILM) as? Film
        val orario = intent.getStringExtra(PrenotazioneActivity.EXTRA_ORARIO)
        val nome = intent.getStringExtra("extra_nome")
        val posti = intent.getIntExtra("extra_posti", 1)
        val codice = intent.getStringExtra("extra_codice")

        findViewById<TextView>(R.id.tvNome).text = "Ciao, $nome!"
        findViewById<TextView>(R.id.tvRiepilogo).text =
            "${film?.titolo}\nOrario: $orario\nPosti: $posti"
        findViewById<TextView>(R.id.tvCodice).text = codice ?: ""

        // Torna alla home eliminando tutte le activity intermedie
        findViewById<Button>(R.id.btnTornaHome).setOnClickListener {
            finishAffinity()
            startActivity(android.content.Intent(this, MainActivity::class.java))
        }
    }
}
