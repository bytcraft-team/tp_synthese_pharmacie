package com.example.tpsynthese.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.tpsynthese.models.Pharmacie

@Dao
interface PharmacieDao {

    @Query("SELECT * FROM pharmacies")

    suspend fun getAllPharmacies(): List<Pharmacie>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPharmacies(pharmacies: List<Pharmacie>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPharmacie(pharmacie: Pharmacie)

    @Query("DELETE FROM pharmacies WHERE id = :id")
    suspend fun deletePharmacieById(id: String)

}