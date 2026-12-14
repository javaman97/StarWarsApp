package com.aman.starwarsapp.domain.repository

import androidx.paging.PagingData
import com.aman.starwarsapp.domain.entity.StarWarsMovie
import com.aman.starwarsapp.domain.entity.StarWarCharacter
import kotlinx.coroutines.flow.Flow

interface StarWarsRepository {
    fun getCharacters(searchQuery:String? = null): Flow<PagingData<StarWarCharacter>>

    fun getMovies(characterId:Int): Flow<PagingData<StarWarsMovie>>
}