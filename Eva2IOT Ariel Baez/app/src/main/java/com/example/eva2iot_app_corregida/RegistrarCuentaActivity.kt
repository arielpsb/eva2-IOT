package com.example.eva2iot_app_corregida

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AlertDialog

class RegistrarCuentaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registrar_cuenta)

        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)

        btnRegistrar.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Cuenta Registrada")
                .setMessage("Su cuenta ha sido registrada exitosamente.")
                .setPositiveButton("Aceptar") { _, _ ->
                    finish()
                }
                .show()
        }
    }
}
