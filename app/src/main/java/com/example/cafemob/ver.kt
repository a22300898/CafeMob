package com.example.cafemob

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import pedidosadapter

class ver : AppCompatActivity() {
    lateinit var recy: RecyclerView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ver)

        val toolbar : Toolbar=findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        recy= findViewById(R.id.rview)

        recy.layoutManager= LinearLayoutManager(this)
        val adapter = pedidosadapter(pedidos.listapedidos)
        recy.adapter = adapter

    }
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.getItemId() == R.id.opt1) {
            val Registros = Intent(this, MainActivity::class.java)
            startActivity(Registros)
        }
        if (item.getItemId() == R.id.opt2) {
            Toast.makeText(this, "Ya estas en la opcion", Toast.LENGTH_LONG).show()
        }
        if (item.getItemId() == R.id.opt3) {
            val modificar = Intent(this, modificar::class.java)
            startActivity(modificar)
        }
        if (item.getItemId() == R.id.opt4){
            val eliminar = Intent(this, eliminar::class.java)
            startActivity(eliminar)
        }
        if (item.getItemId() == R.id.opt6){
            val creadores = Intent(this, creadores::class.java)
            startActivity(creadores)
        }
        if (item.getItemId() == R.id.opt7){
            val contacto = Intent(this, contacto::class.java)
            startActivity(contacto)
        }
        return super.onOptionsItemSelected(item)
    }
}