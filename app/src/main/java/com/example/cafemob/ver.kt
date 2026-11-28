package com.example.cafemob

import android.os.Bundle
import android.view.Menu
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

}