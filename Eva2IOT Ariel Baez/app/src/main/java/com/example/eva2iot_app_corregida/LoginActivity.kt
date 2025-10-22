package com.example.eva2iot_app_corregida

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AlertDialog

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRecuperarClave = findViewById<Button>(R.id.btnRecuperarClave)
        val btnRegistrarCuenta = findViewById<Button>(R.id.btnRegistrarCuenta)

        btnLogin.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Login Exitoso")
                .setMessage("¡Bienvenido!")
                .setPositiveButton("Aceptar", null)
                .show()
        }

        btnRecuperarClave.setOnClickListener {
            startActivity(Intent(this, RecuperarClaveActivity::class.java))
        }

        btnRegistrarCuenta.setOnClickListener {
            startActivity(Intent(this, RegistrarCuentaActivity::class.java))
        }
    }
}
