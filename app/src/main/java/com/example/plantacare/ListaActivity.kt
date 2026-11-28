package com.example.plantacare

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth

class ListaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista)

        val rcvPlantas = findViewById<RecyclerView>(R.id.rcvPlantas)

        // 5 coherent sample records following teacher's suggested model: nombre, especie, riegos
        val listaPlantas = mutableListOf(
            Planta("Monstera Deliciosa", "Monstera deliciosa", 3),
            Planta("Suculenta Echeveria", "Echeveria elegans", 1),
            Planta("Helecho de Boston", "Nephrolepis exaltata", 5),
            Planta("Ficus Lyrata", "Ficus lyrata", 2),
            Planta("Cactus San Pedro", "Echinopsis pachanoi", 0)
        )

        rcvPlantas.layoutManager = LinearLayoutManager(this)
        rcvPlantas.adapter = PlantaAdapter(
            listaPlantas,
            onClick = { planta ->
                val intent = Intent(this, DetalleActivity::class.java).apply {
                    putExtra("NOMBRE_PLANTA", planta.nombre)
                    putExtra("ESPECIE_PLANTA", planta.especie)
                    putExtra("RIEGOS_PLANTA", planta.riegos)
                }
                startActivity(intent)
            },
            onIncrement = { planta, _ ->
                Toast.makeText(this, "¡Regado! Riegos totales de ${planta.nombre}: ${planta.riegos}", Toast.LENGTH_SHORT).show()
            }
        )
    }

    // Called via android:onClick="onAgregarPlantaClick" in XML (Indicator 2 & 3)
    fun onAgregarPlantaClick(view: View) {
        val intent = Intent(this, AgregarActivity::class.java)
        startActivity(intent)
    }

    // Called via android:onClick="onIrIaClick" in XML (Indicator 2 & 3)
    fun onIrIaClick(view: View) {
        val intent = Intent(this, IaActivity::class.java)
        startActivity(intent)
    }

    // Called via android:onClick="onCerrarSesionClick" in XML (Indicator 2, 3, 10)
    fun onCerrarSesionClick(view: View) {
        FirebaseAuth.getInstance().signOut()
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish()
    }
}
