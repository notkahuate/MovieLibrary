package com.example.movielibrary.data

import androidx.lifecycle.LiveData
import androidx.lifecycle.map
import com.example.movielibrary.db.MovieDao
import com.example.movielibrary.db.MovieEntity
import com.example.movielibrary.model.Movie

class MovieRepository(private val dao: MovieDao) {

    fun getMovies(): LiveData<List<Movie>> =
        dao.getAllMovies().map { list -> list.map { it.toDomain() } }

    fun getMovie(id: Int): LiveData<Movie?> =
        dao.getMovieById(id).map { it?.toDomain() }

    suspend fun insert(movie: Movie) = dao.insert(MovieEntity.fromDomain(movie))
    suspend fun update(movie: Movie) = dao.update(MovieEntity.fromDomain(movie))
    suspend fun delete(movie: Movie) = dao.delete(MovieEntity.fromDomain(movie))
}
