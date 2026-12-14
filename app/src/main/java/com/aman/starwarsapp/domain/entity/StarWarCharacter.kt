package com.aman.starwarsapp.domain.entity

data class StarWarCharacter(
    val id:Int,
    val name:String,
    val gender:String,
    val height: String,
    val birthYear:String,
    val mass:String
)