package com.aman.starwarsapp.domain

import kotlinx.coroutines.flow.Flow

interface StarWarsRepository {
    fun getCharacters(searchQuery:String? = null): Flow<PagingData<StarWarCharacter>>

    fun getMovies(characterId:Int): Flow<PagingData<StarWarsMovie>>
}