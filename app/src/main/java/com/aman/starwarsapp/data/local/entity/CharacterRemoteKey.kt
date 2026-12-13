package com.aman.starwarsapp.data.local.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey


@Entity(tableName = "character_remote_key")
data class CharacterRemoteKey(
    @PrimaryKey(autoGenerate = false) val id: Int = 0,
    @ColumnInfo(name = "prev_page") val prevPage: Int? = null,
    @ColumnInfo(name = "next_page") val nextPage: Int? = null,
)