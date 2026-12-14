package com.aman.starwarsapp.ui.movie

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.aman.starwarsapp.databinding.RvItemMovieBinding
import com.aman.starwarsapp.domain.entity.StarWarsMovie

class MovieAdapter :
    PagingDataAdapter<StarWarsMovie, MovieAdapter.MovieItemViewHolder>(CHARACTER_COMPARATOR) {

    inner class MovieItemViewHolder(private val binding: RvItemMovieBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(film: StarWarsMovie?) {
            binding.film = film
        }
    }

    override fun onCreateViewHolder(
        p0: ViewGroup,
        p1: Int,
    ): MovieAdapter.MovieItemViewHolder {
        return MovieItemViewHolder(
            RvItemMovieBinding.inflate(
                LayoutInflater.from(p0.context), p0, false
            )
        )
    }

    override fun onBindViewHolder(p0: MovieAdapter.MovieItemViewHolder, p1: Int) {
        getItem(p1)?.let {
            p0.bind(it)
        }
    }

    companion object {
        private val CHARACTER_COMPARATOR = object : DiffUtil.ItemCallback<StarWarsMovie>() {
            override fun areItemsTheSame(
                p0: StarWarsMovie,
                p1: StarWarsMovie,
            ): Boolean {
                return p0.id == p1.id
            }

            override fun areContentsTheSame(
                p0: StarWarsMovie,
                p1: StarWarsMovie,
            ): Boolean {
                return p0 == p1
            }

        }
    }


}