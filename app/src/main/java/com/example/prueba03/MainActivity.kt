package com.example.prueba03

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val tvMensaje = findViewById<android.widget.TextView>(R.id.tvMensaje)
        val btnAccion = findViewById<android.widget.Button>(R.id.btnAccion)

        btnAccion.setOnClickListener {
            tvMensaje.text = "¡Boton presionado con exito!"
        }
        }
    }
