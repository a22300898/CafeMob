package com.example.cafemob

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.json.JSONObject

class iniciosesion : AppCompatActivity() {
    lateinit var usuario: EditText
    lateinit var contra: EditText
    lateinit var inicio: Button
    lateinit var archivo: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_iniciosesion)

        usuario = findViewById<EditText>(R.id.edusu)
        contra = findViewById<EditText>(R.id.edcontra)
        inicio = findViewById<Button>(R.id.btninicio)

        inicio.setOnClickListener { iniciar() }

        archivo = getSharedPreferences("sesion",Context.MODE_PRIVATE)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun iniciar() {
        if (usuario.text.toString() == "Usuario" && contra.text.toString() == "12345") {
            val inicio = Intent(this, MainActivity::class.java)
            val editor = archivo.edit()
            editor.putString("usuario", "Usuario")
            editor.putString("contra", "12345")
            editor.putBoolean("valido", true)
            editor.apply()

            startActivity(inicio)
        } else {
            usuario.setText("")
            contra.setText("")

            Toast.makeText(this, "Usuario o contraseña no valida", Toast.LENGTH_LONG).show()
        }
    }
}