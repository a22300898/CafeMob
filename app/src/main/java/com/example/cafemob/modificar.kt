package com.example.cafemob

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import datos
import kotlin.collections.indexOf

class modificar : AppCompatActivity() {
    lateinit var NombreMOD : EditText
    lateinit var CorreoMOD: EditText
    lateinit var NumTelMOD: EditText
    lateinit var SaveChMOD: Button
    lateinit var NextMOD: Button
    lateinit var PrevMOD: Button
    lateinit var TipoBMOD: Spinner
    lateinit var SizeMOD: Spinner
    lateinit var LlevarMOD: CheckBox
    lateinit var ObsMOD: EditText
    lateinit var TotalMOD : EditText
    lateinit var FechapedMOD : EditText
    lateinit var HorapedMOD: EditText
    private var currentNode: Node? = null

    val tipob = arrayOf("Espresso", "Americano", "Cappuccino", "Latte")
    val size = arrayOf("Small", "Medium", "Big")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_modificar)

        NombreMOD = findViewById<EditText>(R.id.nombreMod)
        CorreoMOD = findViewById<EditText>(R.id.correoMod)
        NumTelMOD = findViewById<EditText>(R.id.numtelMod)
        SaveChMOD = findViewById<Button>(R.id.btnSaveCh)
        NextMOD = findViewById<Button>(R.id.btnNext)
        PrevMOD = findViewById<Button>(R.id.btnPrev)
        TipoBMOD = findViewById<Spinner>(R.id.tipobebidaMod)
        SizeMOD = findViewById<Spinner>(R.id.sizeMod)
        LlevarMOD = findViewById<CheckBox>(R.id.llevarcheckMod)
        ObsMOD = findViewById<EditText>(R.id.observacionesMod)
        TotalMOD = findViewById<EditText>(R.id.totalMod)
        FechapedMOD = findViewById<EditText>(R.id.fechpedMod)
        HorapedMOD = findViewById<EditText>(R.id.horapedMod)
        val toolbar : Toolbar=findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)



        TipoBMOD.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, tipob)
        SizeMOD.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, size)

        val headNode = buildCircularLinkedList(pedidos.listapedidos)

        if (headNode != null) {
            currentNode = headNode
            displayCurrentNode()
        } else {
            Toast.makeText(this, "No hay pedidos para modificar", Toast.LENGTH_LONG).show()
        }

        NextMOD.setOnClickListener { moveToNextNode() }
        PrevMOD.setOnClickListener { moveToPreviousNode() }
        SaveChMOD.setOnClickListener { saveCurrentNode() }
    }
    class Node(var itemData: datos) {
        var next: Node? = null
        var prev: Node? = null
    }
    private fun buildCircularLinkedList(list: MutableList<datos>): Node? {
        if (list.isEmpty()) return null

        val head = Node(list[0])
        var currentPointer = head

        for (i in 1 until list.size) {
            val newNode = Node(list[i])
            currentPointer.next = newNode
            newNode.prev = currentPointer
            currentPointer = newNode
        }

        currentPointer.next = head
        head.prev = currentPointer

        return head
    }
    private fun displayCurrentNode() {
        currentNode?.let { node ->
            val data = node.itemData
            NombreMOD.setText(data.nombre)
            CorreoMOD.setText(data.correo)
            NumTelMOD.setText(data.numerotel)
            LlevarMOD.setText(if(data.llevar) "Si" else "No")
            ObsMOD.setText(data.obser)
            TotalMOD.setText(data.costo.toString())
            FechapedMOD.setText(data.fechpe)
            HorapedMOD.setText(data.horape)


            val tipoIndex = tipob.indexOf(data.tipobebida)
            if (tipoIndex >= 0) TipoBMOD.setSelection(tipoIndex)

            val cantIndex = size.indexOf(data.size)
            if (cantIndex >= 0) SizeMOD.setSelection(cantIndex)
        }
    }
    private fun moveToNextNode() {
        currentNode = currentNode?.next
        displayCurrentNode()
    }
    private fun moveToPreviousNode() {
        currentNode = currentNode?.prev
        displayCurrentNode()
    }
    private fun saveCurrentNode() {
        currentNode?.let { node ->
            val updatedData = datos(
                nombre = NombreMOD.text.toString(),
                correo = CorreoMOD.text.toString(),
                numerotel = NumTelMOD.text.toString(),
                costo = TotalMOD.text.toString().toDoubleOrNull()?:0.0,
                tipobebida = TipoBMOD.selectedItem.toString(),
                llevar = LlevarMOD.isChecked,
                size = SizeMOD.selectedItem.toString(),
                obser = ObsMOD.text.toString(),
                fechpe = FechapedMOD.text.toString(),
                horape = HorapedMOD.text.toString()
            )

            val index = pedidos.listapedidos.indexOfFirst { it == node.itemData }
            if (index != -1) {
                pedidos.listapedidos[index] = updatedData
            }
            node.itemData = updatedData
            Toast.makeText(this, "Cambios guardados", Toast.LENGTH_LONG).show()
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
        if(item.itemId == R.id.opt3){
            Toast.makeText(this, "Ya estas en la opcion", Toast.LENGTH_LONG).show()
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
