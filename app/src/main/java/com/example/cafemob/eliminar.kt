package com.example.cafemob

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.widget.Toolbar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import elimadapter

class eliminar : AppCompatActivity() {
    lateinit var rview: RecyclerView
    lateinit var btnElim: Button
    lateinit var adapter: elimadapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_eliminar)

        val toolbar : Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        rview = findViewById(R.id.rview2)
        btnElim = findViewById(R.id.btnElim)

        adapter = elimadapter(pedidos.listapedidos)
        rview.layoutManager = LinearLayoutManager(this)
        rview.adapter = adapter

        btnElim.setOnClickListener { elimi() }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun elimi() {
        var eliminados = 0
        for (i in pedidos.listapedidos.size - 1 downTo 0) {
            if (pedidos.listapedidos[i].marcado) {
                pedidos.listapedidos.removeAt(i)
                eliminados++
            }
        }

        if (eliminados == 0) {
            Toast.makeText(this, "Selecciona al menos un pedido", Toast.LENGTH_LONG).show()
        } else {
            adapter.notifyDataSetChanged()
            Toast.makeText(this, "Se eliminaron los pedidos", Toast.LENGTH_LONG).show()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu, menu)
        return super.onCreateOptionsMenu(menu)
    }
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if(item.itemId == R.id.opt1){
            val registros = Intent(this, MainActivity::class.java)
            startActivity(registros)
        }
        if (item.getItemId() == R.id.opt2) {
            val ver = Intent(this, ver::class.java)
            startActivity(ver)
        }
        if (item.getItemId() == R.id.opt3) {
            val modificar = Intent(this, modificar::class.java)
            startActivity(modificar)
        }
        if (item.getItemId() == R.id.opt4){
            Toast.makeText(this, "Ya estas en la opcion", Toast.LENGTH_LONG).show()
        }
        return super.onOptionsItemSelected(item)
    }
}