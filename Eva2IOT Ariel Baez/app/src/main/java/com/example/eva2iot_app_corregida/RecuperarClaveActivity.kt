package com.example.eva2iot_app_corregida

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AlertDialog

class RecuperarClaveActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recuperar_clave)

        val btnRecuperar = findViewById<Button>(R.id.btnRecuperar)

        btnRecuperar.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Recuperar Clave")
                .setMessage("Se ha enviado un correo para recuperar su clave.")
                .setPositiveButton("Aceptar") { _, _ ->
                    finish()
                }
                .show()
        }
    }
}
