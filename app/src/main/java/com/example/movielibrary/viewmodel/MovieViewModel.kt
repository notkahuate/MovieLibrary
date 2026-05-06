package com.example.movielibrary.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.movielibrary.data.MovieRepository
import com.example.movielibrary.db.AppDatabase
import com.example.movielibrary.model.Movie
import kotlinx.coroutines.launch

class MovieViewModel(app: Application) : AndroidViewModel(app) {
    private val repository: MovieRepository =
        MovieRepository(AppDatabase.getInstance(app).movieDao())

    val movies: LiveData<List<Movie>> = repository.getMovies()

    fun getMovie(id: Int): LiveData<Movie?> = repository.getMovie(id)

    fun insert(movie: Movie) = viewModelScope.launch { repository.insert(movie) }
    fun update(movie: Movie) = viewModelScope.launch { repository.update(movie) }
    fun delete(movie: Movie) = viewModelScope.launch { repository.delete(movie) }

    fun toggleWatched(movie: Movie) = viewModelScope.launch {
        repository.update(movie.copy(watched = !movie.watched))
    }
}
