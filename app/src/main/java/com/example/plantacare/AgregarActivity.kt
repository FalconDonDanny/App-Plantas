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
    private lateinit var edtNombrePlanta: EditText
    private lateinit var edtEspeciePlanta: EditText
    private lateinit var edtRiegosPlanta: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar)

        db = FirebaseFirestore.getInstance()
        auth = FirebaseAuth.getInstance()
        edtNombrePlanta = findViewById(R.id.edtNombrePlanta)
        edtEspeciePlanta = findViewById(R.id.edtEspeciePlanta)
        edtRiegosPlanta = findViewById(R.id.edtRiegosPlanta)

        // Fabricated sample data
        edtNombrePlanta.setText("Palmera Areca")
        edtEspeciePlanta.setText("Dypsis lutescens")
        edtRiegosPlanta.setText("2")
    }

    // Called via android:onClick="onGuardarPlantaClick" in XML
    fun onGuardarPlantaClick(view: View) {
        val nombre = edtNombrePlanta.text.toString().trim()
        val especie = edtEspeciePlanta.text.toString().trim()
        val riegosStr = edtRiegosPlanta.text.toString().trim()

        // Validations with .error, requestFocus() and return
        if (nombre.isEmpty()) {
            edtNombrePlanta.error = "El nombre no puede estar vacío"
            edtNombrePlanta.requestFocus()
            return
        }

        if (especie.isEmpty()) {
            edtEspeciePlanta.error = "La especie no puede estar vacía"
            edtEspeciePlanta.requestFocus()
            return
        }

        val riegos = riegosStr.toIntOrNull()
        if (riegos == null) {
            edtRiegosPlanta.error = "Ingrese un número válido de riegos"
            edtRiegosPlanta.requestFocus()
            return
        }

        val uid = auth.currentUser?.uid ?: return

        // Save new plant in Firestore: usuarios / {uid} / plantas / {id}
        val nuevaPlanta = hashMapOf(
            "nombre" to nombre,
            "especie" to especie,
            "riegos" to riegos
        )

        db.collection("usuarios").document(uid).collection("plantas")
            .add(nuevaPlanta)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    Toast.makeText(this, "¡Planta agregada exitosamente!", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this, "Error al guardar: ${task.exception?.localizedMessage ?: "Desconocido"}", Toast.LENGTH_LONG).show()
                    // Form remains open per instruction if failed
                }
            }
    }

    // Called via android:onClick="onCancelarAgregarClick" in XML
    fun onCancelarAgregarClick(view: View) {
        finish()
    }
}
