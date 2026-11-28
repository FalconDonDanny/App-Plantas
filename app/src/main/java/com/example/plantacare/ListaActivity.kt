package com.example.plantacare

import android.content.Intent
import android.os.Bundle
import android.widget.Button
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

        // Close session with X button
        btnCerrarSesion.setOnClickListener {
            FirebaseAuth.getInstance().signOut()
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Dynamic list created via Data Class, Adapter and RecyclerView
        val listaPlantas = listOf(
            Planta("Monstera Deliciosa", "Riego cada 7 días. Luz indirecta.", "Cada 7 días"),
            Planta("Suculenta Echeveria", "Riego cada 14 días. Sol directo.", "Cada 14 días"),
            Planta("Helecho de Boston", "Riego cada 3 días. Humedad alta.", "Cada 3 días"),
            Planta("Ficus Lyrata", "Riego cada 10 días. Ubicación luminosa.", "Cada 10 días")
        )

        rcvPlantas.layoutManager = LinearLayoutManager(this)
        rcvPlantas.adapter = PlantaAdapter(listaPlantas) { planta ->
            val intent = Intent(this, DetalleActivity::class.java).apply {
                putExtra("NOMBRE_PLANTA", planta.nombre)
                putExtra("DESC_PLANTA", "${planta.descripcion} Riego recomendado: ${planta.riego}")
            }
            startActivity(intent)
        }
    }
}
