package com.example.cinemahub

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.cinemahub.adapter.FilmAdapter
import com.example.cinemahub.model.DatiFilm

class PreferitiActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_preferiti)

        val prefs = getSharedPreferences(MainActivity.PREFS_NAME, MODE_PRIVATE)
        val idPreferiti = prefs.getStringSet(MainActivity.KEY_PREFERITI, emptySet())
            ?.map { it.toInt() }?.toSet() ?: emptySet()

        val filmPreferiti = DatiFilm.getFilm().filter { idPreferiti.contains(it.id) }

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewPreferiti)
        val tvVuoto = findViewById<TextView>(R.id.tvVuoto)

        if (filmPreferiti.isEmpty()) {
            tvVuoto.visibility = android.view.View.VISIBLE
            recyclerView.visibility = android.view.View.GONE
        } else {
            tvVuoto.visibility = android.view.View.GONE
            recyclerView.visibility = android.view.View.VISIBLE
            recyclerView.layoutManager = GridLayoutManager(this, 2)
            val adapter = FilmAdapter(
                this, filmPreferiti, idPreferiti.toMutableSet(),
                onFilmClick = { film ->
                    val intent = android.content.Intent(this, DettaglioFilmActivity::class.java)
                    intent.putExtra(MainActivity.EXTRA_FILM, film)
                    startActivity(intent)
                },
                onFavClick = { /* gestito nella MainActivity */ }
            )
            recyclerView.adapter = adapter
        }

        findViewById<ImageView>(R.id.btnBack).setOnClickListener { finish() }
    }
}
