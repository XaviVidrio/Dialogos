package com.example.practicaandroid // Asegúrate que este sea el nombre de TU paquete

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Enlazamos las variables con los componentes del XML mediante su ID
        val etNombre = findViewById<EditText>(R.id.etNombre)
        val btnAceptar = findViewById<Button>(R.id.btnAceptar)


        // 2. Configuramos el "escuchador" de clics para el botón
        btnAceptar.setOnClickListener {
            // Obtenemos el texto que el usuario escribió
            val nombreIngresado = etNombre.text.toString()

            // 3. Creamos un "Intent" (el mensajero) para ir a la siguiente pantalla
            // Nota: Marcará error en "SecondaryActivity" hasta que la creemos en el siguiente paso
            val intent = Intent(this, SecondaryActivity::class.java)

            // 4. Le pasamos el nombre a la otra pantalla para que sepa quién es el usuario
            intent.putExtra("NOMBRE_USUARIO", nombreIngresado)

            // 5. ¡Arrancamos la nueva actividad!
            startActivity(intent)
        }
    }
}