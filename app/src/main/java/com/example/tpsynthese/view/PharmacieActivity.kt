package com.example.tpsynthese.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tpsynthese.R
import com.example.tpsynthese.adapter.PharmacieAdapter
import com.example.tpsynthese.viewModel.PharmacieViewModel

class PharmacieActivity : AppCompatActivity() {

    val viewModel : PharmacieViewModel by viewModels()

    override fun onResume() {
        super.onResume()
        viewModel.afficherPharmacies()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val recycler = findViewById<RecyclerView>(R.id.recyclerId)
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        recycler.layoutManager = LinearLayoutManager(this)

        viewModel.pharmacies.observe(this){pharmacies ->
            recycler.adapter = PharmacieAdapter(pharmacies) { pharmacie ->
                // Afficher un dialogue de confirmation
                androidx.appcompat.app.AlertDialog.Builder(this)
                    .setTitle("Supprimer")
                    .setMessage("Voulez-vous vraiment supprimer cette pharmacie ?")
                    .setPositiveButton("Oui") { _, _ ->
                        viewModel.supprimerPharmacie(pharmacie.id)
                    }
                    .setNegativeButton("Non", null)
                    .show()
            }
        }

        viewModel.deleteResult.observe(this) { success ->
            if (success) {
                android.widget.Toast.makeText(this, "Pharmacie supprimée", android.widget.Toast.LENGTH_SHORT).show()
            } else {
                android.widget.Toast.makeText(this, "Erreur lors de la suppression (Mode en ligne requis)", android.widget.Toast.LENGTH_LONG).show()
            }
        }

        btnAdd.setOnClickListener {
            startActivity( Intent(this , AddPharmacieActivity::class.java))
        }
    }
}