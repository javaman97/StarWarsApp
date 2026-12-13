package com.aman.starwarsapp.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.PrimaryKey
import com.aman.starwarsapp.data.local.entity.Character.TableInfo
import com.aman.starwarsapp.data.network.model.FilmResponse
import com.aman.starwarsapp.domain.StarWarsMovie

data class Film(
    @PrimaryKey(autoGenerate = false)
    @ColumnInfo(TableInfo.ID_COLUMN_NAME)
    val id:Int,
    @ColumnInfo(TableInfo.OPENING_CRAWL_COLUMN_NAME)
    val openingCrawl: String,
    @ColumnInfo(TableInfo.TITLE_COLUMN_NAME)
    val title: String,
    @ColumnInfo(TableInfo.DIRECTOR_COLUMN_NAME)
    val director: String,
    @ColumnInfo(TableInfo.PRODUCER_COLUMN_NAME)
    val producer: String,
) {
    object TableInfo {
        const val ID_COLUMN_NAME = "id"
        const val OPENING_CRAWL_COLUMN_NAME = "opening_crawl"
        const val TITLE_COLUMN_NAME = "title"
        const val DIRECTOR_COLUMN_NAME = "director"
        const val PRODUCER_COLUMN_NAME = "producer"
    }

    companion object {
        fun FilmResponse.toFilm() = Film(
            id = id,
            openingCrawl = openingCrawl,
            title = title,
            director = director,
            producer = producer
        )
    }
}

fun Film.toDomain() = StarWarsMovie(
    id = id,
    openingCrawl = openingCrawl,
    title = title,
    director = director,
    producer = producer
)
