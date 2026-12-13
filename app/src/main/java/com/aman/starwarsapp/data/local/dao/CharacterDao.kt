package com.aman.starwarsapp.data.local.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.aman.starwarsapp.data.local.entity.Character

@Dao
interface CharacterDao {

    @Query("SELECT * From character")
    fun getCharacters(): PagingSource<Int, Character>

    @Query(
        "SELECT * FROM character"+
        " WHERE( "+
        " :searchQuery is null or "+
        " LENGTH(:searchQuery)=0 or "+
        " character.name LIKE '%'|| :searchQuery || '%' "+
        ")"
    )
    fun getCharacters(searchQuery: String?): PagingSource<Int,Character>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCharacters(characters: List<Character>): List<Long>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCharacter(character:Character): Long

    @Query("DELETE From character")
    suspend fun deleteCharacters()

}