package com.aman.starwarsapp.ui.home

import androidx.paging.PagingData
import com.aman.starwarsapp.domain.entity.StarWarCharacter
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow

data class HomeUiState(
    val character: Flow<PagingData<StarWarCharacter>> = emptyFlow(),
    val filters: CharacterFilters = CharacterFilters()
) {
    companion object{
        val EmptyState = HomeUiState()
    }
}

data class CharacterFilters(
    val searchQuery: String = "",
    val selectedGender: Gender = Gender.ALL
){
    enum class Gender {
    MALE,
        FEMALE,
        OTHER,
        ALL
    }
}