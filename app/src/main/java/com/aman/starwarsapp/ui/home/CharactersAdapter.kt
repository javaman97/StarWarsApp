package com.aman.starwarsapp.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.aman.starwarsapp.databinding.RvItemCharacterBinding
import com.aman.starwarsapp.domain.entity.StarWarCharacter

class CharactersAdapter(
    private val onClickListener: (StarWarCharacter) -> Unit,
) : PagingDataAdapter<StarWarCharacter, CharactersAdapter.MyViewHolder>(CHARACTER_COMPARATOR) {


    inner class MyViewHolder(private val binding: RvItemCharacterBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(character: StarWarCharacter) {
            binding.character = character
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return MyViewHolder(
            RvItemCharacterBinding.inflate(
                LayoutInflater.from(parent.context), parent, false
            )
        )
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        getItem(position)?.let {
            holder.bind(it)
            holder.itemView.setOnClickListener { _ ->
                onClickListener(it)
            }
        }
    }

    companion object {
        private val CHARACTER_COMPARATOR = object : DiffUtil.ItemCallback<StarWarCharacter>() {
            override fun areItemsTheSame(
                p0: StarWarCharacter,
                p1: StarWarCharacter,
            ): Boolean {
                return p0.id == p1.id
            }

            override fun areContentsTheSame(
                p0: StarWarCharacter,
                p1: StarWarCharacter,
            ): Boolean {
                return p0 == p1
            }

        }
    }

}