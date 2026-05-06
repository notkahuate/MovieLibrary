package com.example.movielibrary.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.movielibrary.databinding.FragmentMovieEditBinding
import com.example.movielibrary.model.Movie
import com.example.movielibrary.viewmodel.MovieViewModel

class MovieEditFragment : Fragment() {
    private var _b: FragmentMovieEditBinding? = null
    private val b get() = _b!!
    private val args: MovieEditFragmentArgs by navArgs()
    private val vm: MovieViewModel by viewModels()
    private var existing: Movie? = null

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentMovieEditBinding.inflate(i, c, false); return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        if (args.movieId != -1) {
            vm.getMovie(args.movieId).observe(viewLifecycleOwner) { m ->
                m ?: return@observe
                if (existing == null) {
                    existing = m
                    b.etTitle.setText(m.title)
                    b.etYear.setText(m.year.toString())
                    b.etGenre.setText(m.genre)
                    b.etRating.setText(m.rating.toString())
                    b.cbWatched.isChecked = m.watched
                }
            }
        }

        b.btnSave.setOnClickListener {
            val title = b.etTitle.text.toString().trim()
            val year = b.etYear.text.toString().toIntOrNull() ?: 0
            val genre = b.etGenre.text.toString().trim()
            val rating = b.etRating.text.toString().toFloatOrNull() ?: 0f
            val watched = b.cbWatched.isChecked
            if (title.isEmpty()) { b.etTitle.error = "Requerido"; return@setOnClickListener }

            val movie = Movie(
                id = existing?.id ?: 0,
                title = title, year = year, genre = genre,
                rating = rating, watched = watched
            )
            if (existing == null) vm.insert(movie) else vm.update(movie)
            findNavController().popBackStack()
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
