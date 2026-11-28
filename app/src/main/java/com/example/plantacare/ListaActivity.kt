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

        cardPlanta1.setOnClickListener {
            val intent = Intent(this, DetalleActivity::class.java).apply {
                putExtra("NOMBRE_PLANTA", "Monstera Deliciosa")
                putExtra("DESC_PLANTA", "Riego cada 7 días. Luz indirecta. Planta tropical de interior. Requiere luz brillante indirecta y riego moderado cuando la capa superior de tierra esté seca.")
            }
            startActivity(intent)
        }

        cardPlanta2.setOnClickListener {
            val intent = Intent(this, DetalleActivity::class.java).apply {
                putExtra("NOMBRE_PLANTA", "Suculenta Echeveria")
                putExtra("DESC_PLANTA", "Riego cada 14 días. Sol directo. Planta suculenta de bajo mantenimiento que almacena agua en sus hojas y resiste sequías.")
            }
            startActivity(intent)
        }

        cardPlanta3.setOnClickListener {
            val intent = Intent(this, DetalleActivity::class.java).apply {
                putExtra("NOMBRE_PLANTA", "Helecho de Boston")
                putExtra("DESC_PLANTA", "Riego cada 3 días. Humedad alta. Requiere ambientes húmedos y sombra parcial para un crecimiento óptimo y frondoso.")
            }
            startActivity(intent)
        }
    }
}
