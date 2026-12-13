package com.example.plantacare

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class AgregarActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore
    private lateinit var auth: FirebaseAuth
    private lateinit var spnTipoPlanta: Spinner
    private lateinit var edtNombrePlanta: EditText
    private lateinit var edtFrecuenciaRiego: EditText
    private lateinit var edtUbicacion: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar)

        db = FirebaseFirestore.getInstance()
        auth = FirebaseAuth.getInstance()
        spnTipoPlanta = findViewById(R.id.spnTipoPlanta)
        edtNombrePlanta = findViewById(R.id.edtNombrePlanta)
        edtFrecuenciaRiego = findViewById(R.id.edtFrecuenciaRiego)
        edtUbicacion = findViewById(R.id.edtUbicacion)

        // Populate Spinner
        val categorias = arrayOf("Interior", "Exterior", "Suculenta", "Frutal")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categorias)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spnTipoPlanta.adapter = adapter

        // Fabricated sample data
        edtNombrePlanta.setText("Palmera Areca")
        edtFrecuenciaRiego.setText("Cada 5 días")
        edtUbicacion.setText("Terraza")
    }

    // Called via android:onClick="onGuardarPlantaClick" in XML
    fun onGuardarPlantaClick(view: View) {
        val nombre = edtNombrePlanta.text.toString().trim()
        val frecuencia = edtFrecuenciaRiego.text.toString().trim()
        val ubicacion = edtUbicacion.text.toString().trim()
        val categoriaSeleccionada = spnTipoPlanta.selectedItem.toString()

        if (nombre.isEmpty()) {
            edtNombrePlanta.error = "El nombre no puede estar vacío"
            edtNombrePlanta.requestFocus()
            return
        }

        if (frecuencia.isEmpty() || ubicacion.isEmpty()) {
            Toast.makeText(this, "Complete todos los campos del formulario", Toast.LENGTH_SHORT).show()
            return
        }

        val uid = auth.currentUser?.uid ?: return

        // Save new plant in user-scoped subcollection: usuarios / {uid} / plantas / {id}
        val nuevaPlanta = hashMapOf(
            "nombre" to nombre,
            "especie" to "$categoriaSeleccionada - $ubicacion ($frecuencia)",
            "riegos" to 0
        )

        db.collection("usuarios").document(uid).collection("plantas")
            .add(nuevaPlanta)
            .addOnSuccessListener {
                Toast.makeText(this, "¡Planta guardada en Firestore! Opción: $categoriaSeleccionada", Toast.LENGTH_LONG).show()
                finish()
            }
            .addOnFailureListener {
                Toast.makeText(this, "Error guardando en Firestore", Toast.LENGTH_SHORT).show()
                finish()
            }
    }

    // Called via android:onClick="onCancelarAgregarClick" in XML
    fun onCancelarAgregarClick(view: View) {
        finish()
    }
}
