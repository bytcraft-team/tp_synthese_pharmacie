package com.example.tpsynthese.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.tpsynthese.R
import com.example.tpsynthese.utils.PrefManager

class MainActivity : AppCompatActivity() {

    lateinit var etEmail : EditText
    lateinit var etPassword : EditText
    lateinit var btnLogin : Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val prefs = PrefManager(this)

        if(prefs.isLoggedIn()){
            home()

        }


        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()

            if(email.isEmpty() || password.isEmpty()){
                Toast.makeText(this , "Veuillez remplir toutes les champs !!" , Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            prefs.saveEmail(email)
            prefs.savePassword(password)
            prefs.setLoggedIn(true)

            home()


        }


    }
    fun home(){
        val intent = Intent(this , PharmacieActivity::class.java)
        startActivity(intent)
    }
}