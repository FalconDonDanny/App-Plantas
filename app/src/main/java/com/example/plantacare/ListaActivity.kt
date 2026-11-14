package com.example.plantacare

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class ListaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista)

        val btnAgregarPlanta = findViewById<Button>(R.id.btnAgregarPlanta)
        val btnIrIa = findViewById<Button>(R.id.btnIrIa)
        val cardPlanta1 = findViewById<CardView>(R.id.cardPlanta1)
        val cardPlanta2 = findViewById<CardView>(R.id.cardPlanta2)
        val cardPlanta3 = findViewById<CardView>(R.id.cardPlanta3)

        btnAgregarPlanta.setOnClickListener {
            val intent = Intent(this, AgregarActivity::class.java)
            startActivity(intent)
        }

        btnIrIa.setOnClickListener {
            val intent = Intent(this, IaActivity::class.java)
            startActivity(intent)
        }

        val detalleClickListener = android.view.View.OnClickListener {
            val intent = Intent(this, DetalleActivity::class.java)
            startActivity(intent)
        }

        cardPlanta1.setOnClickListener(detalleClickListener)
        cardPlanta2.setOnClickListener(detalleClickListener)
        cardPlanta3.setOnClickListener(detalleClickListener)
    }
}
