package com.example.tpsynthese.view

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.tpsynthese.R
import com.example.tpsynthese.utils.NetworkChecker

class DetailPharmacieActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_pharmacie)

        val tvOfflineMessage = findViewById<TextView>(R.id.tvOfflineMessage)
        val tvNom = findViewById<TextView>(R.id.tvDetailNom)
        val tvVille = findViewById<TextView>(R.id.tvDetailVille)
        val tvPhone = findViewById<TextView>(R.id.tvDetailPhone)

        // Afficher le message hors ligne si pas de connexion
        if (!NetworkChecker.isConnected(this)) {
            tvOfflineMessage.visibility = View.VISIBLE
        } else {
            tvOfflineMessage.visibility = View.GONE
        }

        // Récupérer les données passées via Intent
        val nom = intent.getStringExtra("NOM")
        val ville = intent.getStringExtra("VILLE")
        val phone = intent.getStringExtra("PHONE")

        tvNom.text = nom
        tvVille.text = ville
        tvPhone.text = phone
    }
}