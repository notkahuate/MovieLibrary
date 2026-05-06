package com.example.movielibrary.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.movielibrary.databinding.FragmentMovieDetailBinding
import com.example.movielibrary.model.Movie
import com.example.movielibrary.viewmodel.MovieViewModel

class MovieDetailFragment : Fragment() {
    private var _b: FragmentMovieDetailBinding? = null
    private val b get() = _b!!
    private val args: MovieDetailFragmentArgs by navArgs()
    private val vm: MovieViewModel by viewModels()
    private var current: Movie? = null

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentMovieDetailBinding.inflate(i, c, false); return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        vm.getMovie(args.movieId).observe(viewLifecycleOwner) { m ->
            m ?: return@observe
            current = m
            b.tvTitle.text = m.title
            b.tvYear.text = "Año: ${m.year}"
            b.tvGenre.text = "Género: ${m.genre}"
            b.tvRating.text = "Rating: ${m.rating}"
            b.tvWatched.text = if (m.watched) "Estado: Vista ✓" else "Estado: Pendiente"
        }

        b.btnToggleWatched.setOnClickListener {
            current?.let { vm.toggleWatched(it) }
        }
        b.btnEdit.setOnClickListener {
            current?.let {
                findNavController().navigate(
                    MovieDetailFragmentDirections.actionDetailToEdit(it.id)
                )
            }
        }
        b.btnDelete.setOnClickListener {
            current?.let {
                vm.delete(it)
                findNavController().popBackStack()
            }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
