package com.example.cinemahub.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.cinemahub.R
import com.example.cinemahub.model.Film

class FilmAdapter(
    private val context: Context,
    private var lista: List<Film>,
    private val preferiti: MutableSet<Int>,
    private val onFilmClick: (Film) -> Unit,
    private val onFavClick: (Film) -> Unit
) : RecyclerView.Adapter<FilmAdapter.FilmViewHolder>() {

    inner class FilmViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgPoster: ImageView = itemView.findViewById(R.id.imgPoster)
        val tvTitolo: TextView = itemView.findViewById(R.id.tvTitolo)
        val tvGenere: TextView = itemView.findViewById(R.id.tvGenere)
        val tvDurata: TextView = itemView.findViewById(R.id.tvDurata)
        val tvVoto: TextView = itemView.findViewById(R.id.tvVoto)
        val btnFavorite: ImageButton = itemView.findViewById(R.id.btnFavorite)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FilmViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_film, parent, false)
        return FilmViewHolder(view)
    }

    override fun onBindViewHolder(holder: FilmViewHolder, position: Int) {
        val film = lista[position]

        holder.imgPoster.setImageResource(film.immagineRes)
        holder.tvTitolo.text = film.titolo
        holder.tvGenere.text = film.genere
        holder.tvDurata.text = film.durata
        holder.tvVoto.text = "⭐ ${film.voto}"

        // Icona preferito
        val icona = if (preferiti.contains(film.id))
            R.drawable.ic_star_filled
        else
            R.drawable.ic_star_outline
        holder.btnFavorite.setImageResource(icona)

        holder.itemView.setOnClickListener { onFilmClick(film) }
        holder.btnFavorite.setOnClickListener { onFavClick(film) }
    }

    override fun getItemCount() = lista.size

    fun aggiorna(nuovaLista: List<Film>) {
        lista = nuovaLista
        notifyDataSetChanged()
    }
}
