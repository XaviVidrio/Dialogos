package com.example.practicaandroid

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondaryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_secondary)

        // 1. Enlazamos (Asegúrate que los IDs coincidan con tu activity_secondary.xml)
        val tvCardSubtitle = findViewById<TextView>(R.id.tvCardSubtitle)
        val btnInicio = findViewById<Button>(R.id.btnInicio)
        val btnWeb = findViewById<Button>(R.id.btnWeb)

        // 2. Recibimos el nombre
        val nombre = intent.getStringExtra("NOMBRE_USUARIO")

        if (nombre != null && nombre.isNotEmpty()) {
            tvCardSubtitle.text = "Usuario: $nombre"
        }

        // 3. Botón Regresar
        btnInicio.setOnClickListener {
            finish()
        }

        // 4. Botón Web
        btnWeb.setOnClickListener {
            val url = "https://www.valles.udg.mx/"
            val i = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(i)
        }
    }
}