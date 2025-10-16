package com.example.login

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.EditText
import android.content.Intent

import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets



        }
        val usuarioInput = findViewById<EditText>(R.id.usuario)
        val contrasenaInput = findViewById<EditText>(R.id.contrasena)
        val resultadoLogin = findViewById<TextView>(R.id.textView)
        val botonLogin = findViewById<Button>(R.id.button)

        botonLogin.setOnClickListener {
            val usuario = usuarioInput.text.toString()
            val contrasena = contrasenaInput.text.toString()

            if (usuario == "Dani" && contrasena == "root") {
                val intent = Intent(this, SegundaActivity::class.java)
                startActivity(intent)
            } else {
                resultadoLogin.text = "Usuario o contraseña incorrectos"
            }
        }
        }
    }
