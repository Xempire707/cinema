package com.example.cinemahub

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.cinemahub.adapter.FilmAdapter
import com.example.cinemahub.model.DatiFilm
import com.example.cinemahub.model.Film
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: FilmAdapter
    private lateinit var etCerca: EditText
    private val tuttiFilm = DatiFilm.getFilm()
    private val preferiti = mutableSetOf<Int>()

    companion object {
        const val EXTRA_FILM = "extra_film"
        const val PREFS_NAME = "cinema_prefs"
        const val KEY_PREFERITI = "preferiti"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        caricaPreferiti()

        recyclerView = findViewById(R.id.recyclerView)
        etCerca = findViewById(R.id.etCerca)

        // Griglia 2 colonne
        recyclerView.layoutManager = GridLayoutManager(this, 2)
        adapter = FilmAdapter(this, tuttiFilm, preferiti,
            onFilmClick = { film -> apriDettaglio(film) },
            onFavClick = { film -> togglePreferito(film) }
        )
        recyclerView.adapter = adapter

        // Ricerca in tempo reale
        etCerca.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val query = s.toString().lowercase()
                val filtrati = tuttiFilm.filter {
                    it.titolo.lowercase().contains(query) ||
                    it.genere.lowercase().contains(query)
                }
                adapter.aggiorna(filtrati)
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        // Bottom Navigation
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true // già qui
                R.id.nav_preferiti -> {
                    startActivity(Intent(this, PreferitiActivity::class.java))
                    true
                }
                R.id.nav_info -> {
                    startActivity(Intent(this, InfoActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }

    private fun apriDettaglio(film: Film) {
        val intent = Intent(this, DettaglioFilmActivity::class.java)
        intent.putExtra(EXTRA_FILM, film)
        startActivity(intent)
    }

    private fun togglePreferito(film: Film) {
        if (preferiti.contains(film.id)) {
            preferiti.remove(film.id)
        } else {
            preferiti.add(film.id)
        }
        salvaPreferiti()
        adapter.notifyDataSetChanged()
    }

    private fun caricaPreferiti() {
        val prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        val salvati = prefs.getStringSet(KEY_PREFERITI, emptySet()) ?: emptySet()
        preferiti.addAll(salvati.map { it.toInt() })
    }

    private fun salvaPreferiti() {
        val prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        prefs.edit()
            .putStringSet(KEY_PREFERITI, preferiti.map { it.toString() }.toSet())
            .apply()
    }

    override fun onResume() {
        super.onResume()
        // Ricarica preferiti quando si torna da un'altra Activity
        caricaPreferiti()
        adapter.notifyDataSetChanged()
    }
}
