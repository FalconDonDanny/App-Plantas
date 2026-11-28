package com.example.plantacare

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth

class ListaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista)

        val btnAgregarPlanta = findViewById<Button>(R.id.btnAgregarPlanta)
        val btnIrIa = findViewById<Button>(R.id.btnIrIa)
        val btnCerrarSesion = findViewById<Button>(R.id.btnCerrarSesion)
        val rcvPlantas = findViewById<RecyclerView>(R.id.rcvPlantas)

        btnAgregarPlanta.setOnClickListener {
            val intent = Intent(this, AgregarActivity::class.java)
            startActivity(intent)
        }

        btnIrIa.setOnClickListener {
            val intent = Intent(this, IaActivity::class.java)
            startActivity(intent)
        }

        btnCerrarSesion.setOnClickListener {
            FirebaseAuth.getInstance().signOut()
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }

        // 5 coherent sample records with numeric var (riegosRealizados)
        val listaPlantas = mutableListOf(
            Planta("Monstera Deliciosa", "Planta tropical de interior. Luz indirecta.", "Sala principal", 3),
            Planta("Suculenta Echeveria", "Requiere sol directo y poco riego.", "Balcón", 1),
            Planta("Helecho de Boston", "Alta humedad y sombra parcial.", "Baño", 5),
            Planta("Ficus Lyrata", "Luz brillante y riego moderado.", "Living", 2),
            Planta("Cactus San Pedro", "Sol pleno y riego escaso cada 20 días.", "Terraza", 0)
        )

        rcvPlantas.layoutManager = LinearLayoutManager(this)
        rcvPlantas.adapter = PlantaAdapter(
            listaPlantas,
            onClick = { planta ->
                val intent = Intent(this, DetalleActivity::class.java).apply {
                    putExtra("NOMBRE_PLANTA", planta.nombre)
                    putExtra("DESC_PLANTA", planta.descripcion)
                    putExtra("UBICACION_PLANTA", planta.ubicacion)
                    putExtra("RIEGOS_PLANTA", planta.riegosRealizados)
                }
                startActivity(intent)
            },
            onIncrement = { planta, _ ->
                Toast.makeText(this, "¡Riego incrementado para ${planta.nombre} (Total: ${planta.riegosRealizados})!", Toast.LENGTH_SHORT).show()
            }
        )
    }
}
