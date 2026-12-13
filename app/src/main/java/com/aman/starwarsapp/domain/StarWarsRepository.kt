package com.aman.starwarsapp.domain

import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow

interface StarWarsRepository {
    fun getCharacters(searchQuery:String? = null): Flow<PagingData<StarWarCharacter>>

    fun getMovies(characterId:Int): Flow<PagingData<StarWarsMovie>>
}