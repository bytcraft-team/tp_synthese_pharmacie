package com.example.tpsynthese.repository

import android.content.Context
import com.example.tpsynthese.data.AppDatabase
import com.example.tpsynthese.models.Pharmacie
import com.example.tpsynthese.services.RetrofitClient
import com.example.tpsynthese.utils.NetworkChecker

class PharmacieRepository(val context: Context)  {

    private val dao = AppDatabase.getDatabase(context).pharmacieDao()
    private val api = RetrofitClient.instance

    suspend fun getPharmacies() : List<Pharmacie>{
        return if (NetworkChecker.isConnected(context)) {
            try {
                val pharmacies = api.getPharmacies()
                dao.insertPharmacies(pharmacies)
                dao.getAllPharmacies()
            } catch (e: Exception) {
                dao.getAllPharmacies()
            }
        } else {
            dao.getAllPharmacies()
        }
    }

    suspend fun getPharmacieById(id : String) : Pharmacie?{
        return try{
            api.getPharmacieById(id)
        }catch(e : Exception){
            null
        }
    }

    suspend fun addPharmacie(pharmacie: Pharmacie): Boolean {
        return try {
            if (NetworkChecker.isConnected(context)) {
                val response = api.addPharmacie(pharmacie)
                dao.insertPharmacie(response)
                true
            } else {
                false
            }
        } catch (e: Exception) {
            false
        }
    }

    suspend fun deletePharmacie(id: String): Boolean {
        return try {
            if (NetworkChecker.isConnected(context)) {
                val response = api.deletePharmacie(id)
                if (response.isSuccessful) {
                    dao.deletePharmacieById(id)
                    true
                } else {
                    false
                }
            } else {
                false
            }
        } catch (e: Exception) {
            false
        }
    }
}
