package com.example.cinemahub.model

import com.example.cinemahub.R

object DatiFilm {
    fun getFilm(): List<Film> = listOf(
        Film(
            id = 1,
            titolo = "Dune: Parte Due",
            genere = "Fantascienza",
            durata = "2h 46m",
            voto = 8.5,
            descrizione = "Paul Atreides si unisce ai Fremen e intraprende un viaggio spirituale e militare per vendicare la sua famiglia, mentre forze oscure tramano nell'ombra dell'universo conosciuto.",
            orari = listOf("14:30", "17:00", "20:15", "22:45"),
            immagineRes = R.drawable.poster_dune
        ),
        Film(
            id = 2,
            titolo = "Oppenheimer",
            genere = "Drammatico",
            durata = "3h 00m",
            voto = 8.9,
            descrizione = "La storia del fisico J. Robert Oppenheimer e il suo ruolo nello sviluppo della bomba atomica durante la Seconda Guerra Mondiale.",
            orari = listOf("15:00", "18:30", "21:00"),
            immagineRes = R.drawable.poster_oppenheimer
        ),
        Film(
            id = 3,
            titolo = "Poor Things",
            genere = "Grottesco",
            durata = "2h 21m",
            voto = 8.0,
            descrizione = "Bella Baxter, riportata in vita dallo stravagante scienziato Dr. Godwin Baxter, fugge con il dissoluto avvocato Duncan Wedderburn in un'odissea attraverso i continenti.",
            orari = listOf("16:15", "19:00", "21:30"),
            immagineRes = R.drawable.poster_poor_things
        ),
        Film(
            id = 4,
            titolo = "Past Lives",
            genere = "Romantico",
            durata = "1h 46m",
            voto = 7.8,
            descrizione = "Due amici d'infanzia coreani si separano e si rincontrano due decenni dopo, esplorando il concetto di destino e i legami che persistono attraverso le vite.",
            orari = listOf("14:00", "16:30", "19:15"),
            immagineRes = R.drawable.poster_past_lives
        ),
        Film(
            id = 5,
            titolo = "Killers of the Flower Moon",
            genere = "Thriller storico",
            durata = "3h 26m",
            voto = 7.6,
            descrizione = "Negli anni '20, membri della nazione Osage vengono assassinati dopo la scoperta del petrolio nelle loro terre. L'FBI indaga su uno dei primi casi di omicidio di massa.",
            orari = listOf("13:30", "17:30", "21:15"),
            immagineRes = R.drawable.poster_killers
        ),
        Film(
            id = 6,
            titolo = "The Zone of Interest",
            genere = "Drammatico",
            durata = "1h 45m",
            voto = 7.9,
            descrizione = "Il comandante di Auschwitz e sua moglie cercano di costruire una vita da sogno vicino al campo. Un ritratto agghiacciante della banalità del male.",
            orari = listOf("15:45", "18:15", "20:45"),
            immagineRes = R.drawable.poster_zone
        )
    )
}
