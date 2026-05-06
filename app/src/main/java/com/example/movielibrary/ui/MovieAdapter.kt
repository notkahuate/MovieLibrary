package com.example.movielibrary.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.movielibrary.databinding.ItemMovieBinding
import com.example.movielibrary.model.Movie

class MovieAdapter(private val onClick: (Movie) -> Unit) :
    ListAdapter<Movie, MovieAdapter.VH>(DIFF) {

    inner class VH(val b: ItemMovieBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemMovieBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val m = getItem(position)
        holder.b.tvTitle.text = m.title
        holder.b.tvInfo.text = "${m.year} • ${m.genre} • ${m.rating}★"
        holder.b.tvWatched.text = if (m.watched) "✓ Vista" else "Pendiente"
        holder.itemView.setOnClickListener { onClick(m) }
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<Movie>() {
            override fun areItemsTheSame(a: Movie, b: Movie) = a.id == b.id
            override fun areContentsTheSame(a: Movie, b: Movie) = a == b
        }
    }
}
