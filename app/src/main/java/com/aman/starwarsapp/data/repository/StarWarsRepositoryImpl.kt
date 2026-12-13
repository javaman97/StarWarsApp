package com.aman.starwarsapp.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.aman.starwarsapp.data.network.StarWarsDataSource
import com.aman.starwarsapp.data.local.StarWarsDataStore
import com.aman.starwarsapp.data.repository.paging.CharacterRemoteMediator
import com.aman.starwarsapp.domain.StarWarCharacter
import com.aman.starwarsapp.domain.StarWarsMovie
import com.aman.starwarsapp.domain.StarWarsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class StarWarsRepositoryImpl @Inject constructor(
    private val starWarsDataSource: StarWarsDataSource,
    private val starWarsDataStore: StarWarsDataStore
): StarWarsRepository {
    override fun getCharacters(searchQuery: String?): Flow<PagingData<StarWarCharacter>> = Pager(
        config = PagingConfig(
            pageSize = 10,
            maxSize = 100
        ),
        remoteMediator = CharacterRemoteMediator(
            searchQuery,
            starWarsDataStore,
            starWarsDataSource
        ),
        pagingSourceFactory = {starWarsDataStore.ch}

    )

    override fun getMovies(characterId: Int): Flow<PagingData<StarWarsMovie>> = Pager(
        config = PagingConfig(
            pageSize = 10,
            maxSize = 100
        ),
        remoteMediator = Fil
    )
}