package com.example.movielibrary.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.movielibrary.databinding.FragmentMovieListBinding
import com.example.movielibrary.viewmodel.MovieViewModel

class MovieListFragment : Fragment() {
    private var _b: FragmentMovieListBinding? = null
    private val b get() = _b!!
    private val vm: MovieViewModel by viewModels()

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentMovieListBinding.inflate(i, c, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val adapter = MovieAdapter { movie ->
            // Bundle manual (descomentar para demostrar):
            // val bundle = Bundle().apply { putInt("movieId", movie.id) }
            // findNavController().navigate(R.id.action_list_to_detail, bundle)

            // Safe Args:
            val action = MovieListFragmentDirections
                .actionListToDetail(movie.id)
            findNavController().navigate(action)
        }
        b.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        b.recyclerView.adapter = adapter

        vm.movies.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
            b.emptyView.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
        }

        b.fabAdd.setOnClickListener {
            findNavController().navigate(
                MovieListFragmentDirections.actionListToEdit(-1)
            )
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
