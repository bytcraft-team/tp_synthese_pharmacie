package com.example.tpsynthese.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.tpsynthese.models.Pharmacie
import com.example.tpsynthese.repository.PharmacieRepository
import kotlinx.coroutines.launch

class PharmacieViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = PharmacieRepository(application)

    private val _pharmacies = MutableLiveData<List<Pharmacie>>()
    val pharmacies: LiveData<List<Pharmacie>> = _pharmacies

    private val _addResult = MutableLiveData<Boolean>()
    val addResult: LiveData<Boolean> = _addResult

    fun afficherPharmacies() {
        viewModelScope.launch {
            val result = repository.getPharmacies()
            _pharmacies.postValue(result)
        }
    }

    fun ajouterPharmacie(pharmacie: Pharmacie) {
        viewModelScope.launch {
            val success = repository.addPharmacie(pharmacie)
            if (success) {
                _addResult.postValue(true)
                afficherPharmacies() // Actualiser la liste après l'ajout
            } else {
                _addResult.postValue(false)
            }
        }
    }

    private val _deleteResult = MutableLiveData<Boolean>()
    val deleteResult: LiveData<Boolean> = _deleteResult

    fun supprimerPharmacie(id: String) {
        viewModelScope.launch {
            val success = repository.deletePharmacie(id)
            _deleteResult.postValue(success)
            if (success) {
                afficherPharmacies() // Actualiser la liste après la suppression
            }
        }
    }
}
