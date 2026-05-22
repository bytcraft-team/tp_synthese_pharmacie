package com.example.tpsynthese.view

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.tpsynthese.R
import com.example.tpsynthese.models.Pharmacie
import com.example.tpsynthese.viewModel.PharmacieViewModel
import java.util.UUID

class AddPharmacieActivity : AppCompatActivity() {

    private val viewModel: PharmacieViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_pharmacie)

        val etNom = findViewById<EditText>(R.id.etAddNom)
        val etVille = findViewById<EditText>(R.id.etAddVille)
        val etPhone = findViewById<EditText>(R.id.etAddPhone)
        val btnSave = findViewById<Button>(R.id.btnSavePharmacie)

        btnSave.setOnClickListener {
            val nom = etNom.text.toString()
            val ville = etVille.text.toString()
            val phone = etPhone.text.toString()

            if (nom.isEmpty() || ville.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Création d'un objet Pharmacie (ID généré aléatoirement pour la démo)
            val nouvellePharmacie = Pharmacie(
                id = UUID.randomUUID().toString(),
                name = nom,
                ville = ville,
                phone = phone
            )

            viewModel.ajouterPharmacie(nouvellePharmacie)
        }

        viewModel.addResult.observe(this) { success ->
            if (success) {
                Toast.makeText(this, "Pharmacie ajoutée avec succès", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Erreur lors de l'ajout (Vérifiez votre connexion)", Toast.LENGTH_LONG).show()
            }
        }
    }
}