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
import com.google.firebase.firestore.Query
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
                    // Update number in Firestore using update("riegos", value) on document id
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

        // Read in onResume with get() and orderBy by main text field ("nombre")
        db.collection("usuarios").document(uid).collection("plantas")
            .orderBy("nombre", Query.Direction.ASCENDING)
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
                plantaAdapter.notifyDataSetChanged()
            }
            .addOnFailureListener {
                Toast.makeText(this, "Error cargando desde Firestore", Toast.LENGTH_SHORT).show()
            }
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
