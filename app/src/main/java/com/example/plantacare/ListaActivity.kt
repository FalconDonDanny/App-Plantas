package com.example.plantacare

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.QuerySnapshot

class ListaActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore
    private lateinit var auth: FirebaseAuth
    private lateinit var rcvPlantas: RecyclerView
    private val listaPlantas = mutableListOf<Planta>()
    private lateinit var plantaAdapter: PlantaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista)

        db = FirebaseFirestore.getInstance()
        auth = FirebaseAuth.getInstance()
        rcvPlantas = findViewById(R.id.rcvPlantas)
        rcvPlantas.layoutManager = LinearLayoutManager(this)

        plantaAdapter = PlantaAdapter(
            listaPlantas,
            onClick = { planta ->
                val intent = Intent(this, DetalleActivity::class.java).apply {
                    putExtra("ID_PLANTA", planta.id)
                    putExtra("NOMBRE_PLANTA", planta.nombre)
                    putExtra("ESPECIE_PLANTA", planta.especie)
                    putExtra("RIEGOS_PLANTA", planta.riegos)
                }
                startActivity(intent)
            },
            onIncrement = { planta, _ ->
                val uid = auth.currentUser?.uid ?: ""
                if (uid.isNotEmpty() && planta.id.isNotEmpty()) {
                    db.collection("usuarios").document(uid).collection("plantas")
                        .document(planta.id)
                        .update("riegos", planta.riegos)
                        .addOnSuccessListener {
                            Toast.makeText(this, "¡Regado! Riegos de ${planta.nombre}: ${planta.riegos}", Toast.LENGTH_SHORT).show()
                        }
                }
            }
        )
        rcvPlantas.adapter = plantaAdapter
    }

    override fun onResume() {
        super.onResume()
        cargarPlantasDesdeFirestore()
    }

    private fun cargarPlantasDesdeFirestore() {
        val uid = auth.currentUser?.uid ?: return

        db.collection("usuarios").document(uid).collection("plantas")
            .get()
            .addOnSuccessListener { result: QuerySnapshot ->
                listaPlantas.clear()
                for (document in result) {
                    val id = document.id
                    val nombre = document.getString("nombre") ?: ""
                    val especie = document.getString("especie") ?: ""
                    val riegos = document.getLong("riegos")?.toInt() ?: 0
                    val planta = Planta(id, nombre, especie, riegos)
                    listaPlantas.add(planta)
                }

                if (listaPlantas.isEmpty()) {
                    seedDefaultPlantas(uid)
                } else {
                    plantaAdapter.notifyDataSetChanged()
                }
            }
            .addOnFailureListener {
                Toast.makeText(this, "Error cargando desde Firestore", Toast.LENGTH_SHORT).show()
            }
    }

    private fun seedDefaultPlantas(uid: String) {
        val defaults = listOf(
            Planta("", "Monstera Deliciosa", "Monstera deliciosa", 3),
            Planta("", "Suculenta Echeveria", "Echeveria elegans", 1),
            Planta("", "Helecho de Boston", "Nephrolepis exaltata", 5),
            Planta("", "Ficus Lyrata", "Ficus lyrata", 2),
            Planta("", "Cactus San Pedro", "Echinopsis pachanoi", 0)
        )

        val collectionRef = db.collection("usuarios").document(uid).collection("plantas")
        for (p in defaults) {
            collectionRef.add(hashMapOf(
                "nombre" to p.nombre,
                "especie" to p.especie,
                "riegos" to p.riegos
            ))
        }

        rcvPlantas.postDelayed({ cargarPlantasDesdeFirestore() }, 1000)
    }

    fun onAgregarPlantaClick(view: View) {
        val intent = Intent(this, AgregarActivity::class.java)
        startActivity(intent)
    }

    fun onIrIaClick(view: View) {
        val intent = Intent(this, IaActivity::class.java)
        startActivity(intent)
    }

    fun onCerrarSesionClick(view: View) {
        auth.signOut()
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish()
    }
}
