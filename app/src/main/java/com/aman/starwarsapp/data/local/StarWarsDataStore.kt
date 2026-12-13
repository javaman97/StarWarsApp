package com.aman.starwarsapp.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.DatabaseView
import androidx.room.Room
import androidx.room.RoomDatabase
import com.aman.starwarsapp.data.local.dao.CharacterDao
import com.aman.starwarsapp.data.local.dao.CharacterRemoteKeyDao
import com.aman.starwarsapp.data.local.dao.FilmCharacterDao
import com.aman.starwarsapp.data.local.dao.FilmDao
import com.aman.starwarsapp.data.local.entity.Character
import com.aman.starwarsapp.data.local.entity.CharacterRemoteKey
import com.aman.starwarsapp.data.local.entity.Film
import com.aman.starwarsapp.data.local.entity.FilmCharacterRelation
import com.aman.starwarsapp.data.network.model.CharacterFilms
import com.aman.starwarsapp.data.network.model.FilmResponse
import com.aman.starwarsapp.data.network.model.PeopleResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
import retrofit2.http.Url

@Database(
    entities = [Character::class, CharacterRemoteKey::class, Film::class, FilmCharacterRelation::class],
    version = 1
)
abstract class StarWarsDataStore : RoomDatabase() {

    abstract fun characterDao(): CharacterDao

    abstract fun characterRemoteKeyDao(): CharacterRemoteKeyDao

    abstract fun filmDao(): FilmDao

    abstract fun filmCharacterDao(): FilmCharacterDao

    companion object {
        private const val DATABASE_NAME = "star_wars_app"
        fun createDatabase(context: Context) = Room.databaseBuilder(
            context, StarWarsDataStore::class.java, DATABASE_NAME
        ).build()
    }

}