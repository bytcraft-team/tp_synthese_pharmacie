package com.example.tpsynthese.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pharmacies")
data class Pharmacie(
    @PrimaryKey
    val id : String ,
    val name : String,
    val ville : String ,
    val phone : String
)
