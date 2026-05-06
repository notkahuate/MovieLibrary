package com.example.movielibrary.db

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.movielibrary.model.Movie

@Entity(tableName = "movies")
data class MovieEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val year: Int,
    val genre: String,
    val rating: Float,
    val watched: Boolean
) {
    fun toDomain() = Movie(id, title, year, genre, rating, watched)

    companion object {
        fun fromDomain(m: Movie) = MovieEntity(m.id, m.title, m.year, m.genre, m.rating, m.watched)
    }
}
