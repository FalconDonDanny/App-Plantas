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
    private lateinit var edtEspeciePlanta: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar)

        db = FirebaseFirestore.getInstance()
        auth = FirebaseAuth.getInstance()
        spnTipoPlanta = findViewById(R.id.spnTipoPlanta)
        edtNombrePlanta = findViewById(R.id.edtNombrePlanta)
        edtEspeciePlanta = findViewById(R.id.edtEspeciePlanta)

        // Populate Spinner
        val categorias = arrayOf("Interior", "Exterior", "Suculenta", "Frutal")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categorias)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spnTipoPlanta.adapter = adapter

        // Fabricated sample data
        edtNombrePlanta.setText("Palmera Areca")
        edtEspeciePlanta.setText("Dypsis lutescens")
    }

    // Called via android:onClick="onGuardarPlantaClick" in XML ("Parte en 0")
    fun onGuardarPlantaClick(view: View) {
        val nombre = edtNombrePlanta.text.toString().trim()
        val especieInput = edtEspeciePlanta.text.toString().trim()
        val categoriaSeleccionada = spnTipoPlanta.selectedItem.toString()

        // Validations with .error, requestFocus() and return
        if (nombre.isEmpty()) {
            edtNombrePlanta.error = "El nombre no puede estar vacío"
            edtNombrePlanta.requestFocus()
            return
        }

        if (especieInput.isEmpty()) {
            edtEspeciePlanta.error = "La especie no puede estar vacía"
            edtEspeciePlanta.requestFocus()
            return
        }

        val uid = auth.currentUser?.uid ?: return

        // Save new plant in Firestore: usuarios / {uid} / plantas / {id} with riegos starting at 0 ("Parte en 0")
        val nuevaPlanta = hashMapOf(
            "nombre" to nombre,
            "especie" to "$especieInput ($categoriaSeleccionada)",
            "riegos" to 0
        )

        db.collection("usuarios").document(uid).collection("plantas")
            .add(nuevaPlanta)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    Toast.makeText(this, "¡Planta agregada con 0 riegos!", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this, "Error al guardar: ${task.exception?.localizedMessage ?: "Desconocido"}", Toast.LENGTH_LONG).show()
                }
            }
    }

    // Called via android:onClick="onCancelarAgregarClick" in XML
    fun onCancelarAgregarClick(view: View) {
        finish()
    }
}
