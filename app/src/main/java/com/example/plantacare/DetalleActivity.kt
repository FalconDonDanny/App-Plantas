package com.example.plantacare

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class DetalleActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore
    private lateinit var auth: FirebaseAuth
    private var plantaId: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        db = FirebaseFirestore.getInstance()
        auth = FirebaseAuth.getInstance()

        val txtDetalleNombre = findViewById<TextView>(R.id.txtDetalleNombre)
        val txtDetalleInfo = findViewById<TextView>(R.id.txtDetalleInfo)

        // Receive data via Intent (getStringExtra and getIntExtra) including ID_PLANTA
        plantaId = intent.getStringExtra("ID_PLANTA") ?: ""
        val nombre = intent.getStringExtra("NOMBRE_PLANTA") ?: "Monstera Deliciosa"
        val especie = intent.getStringExtra("ESPECIE_PLANTA") ?: "Monstera deliciosa"
        val riegos = intent.getIntExtra("RIEGOS_PLANTA", 0)

        txtDetalleNombre.text = nombre
        txtDetalleInfo.text = "Especie: $especie\nTotal de Riegos: $riegos\nEstado: Planta saludable y en óptimas condiciones de cuidado."
    }

    fun onMarcarRiegoClick(view: View) {
        Toast.makeText(this, "¡Planta marcada como regada hoy!", Toast.LENGTH_SHORT).show()
    }

    fun onEditarPlantaClick(view: View) {
        Toast.makeText(this, "Abriendo modo edición...", Toast.LENGTH_SHORT).show()
    }

    // Delete record from Firestore using document id and finish()
    fun onEliminarPlantaClick(view: View) {
        val uid = auth.currentUser?.uid ?: return
        if (plantaId.isNotEmpty()) {
            db.collection("usuarios").document(uid).collection("plantas")
                .document(plantaId)
                .delete()
                .addOnSuccessListener {
                    Toast.makeText(this, "Planta eliminada del registro", Toast.LENGTH_SHORT).show()
                    finish()
                }
                .addOnFailureListener {
                    Toast.makeText(this, "Error al eliminar de Firestore", Toast.LENGTH_SHORT).show()
                }
        } else {
            Toast.makeText(this, "Planta eliminada del registro", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    fun onVolverListaClick(view: View) {
        finish()
    }
}
