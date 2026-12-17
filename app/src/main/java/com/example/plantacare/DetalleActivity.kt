package com.example.plantacare

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class DetalleActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore
    private lateinit var auth: FirebaseAuth
    private lateinit var txtDetalleNombre: TextView
    private lateinit var txtDetalleInfo: TextView

    private var plantaId: String = ""
    private var nombrePlanta: String = ""
    private var especiePlanta: String = ""
    private var riegosPlanta: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        db = FirebaseFirestore.getInstance()
        auth = FirebaseAuth.getInstance()

        txtDetalleNombre = findViewById(R.id.txtDetalleNombre)
        txtDetalleInfo = findViewById(R.id.txtDetalleInfo)

        plantaId = intent.getStringExtra("ID_PLANTA") ?: ""
        nombrePlanta = intent.getStringExtra("NOMBRE_PLANTA") ?: ""
        especiePlanta = intent.getStringExtra("ESPECIE_PLANTA") ?: ""
        riegosPlanta = intent.getIntExtra("RIEGOS_PLANTA", 0)

        actualizarVistaDetalle()
    }

    private fun actualizarVistaDetalle() {
        txtDetalleNombre.text = nombrePlanta
        txtDetalleInfo.text = getString(R.string.detalle_info_format, especiePlanta, riegosPlanta)
    }

    fun onMarcarRiegoClick(view: View) {
        val uid = auth.currentUser?.uid
        if (uid == null || plantaId.isEmpty()) {
            Toast.makeText(this, "No se pudo identificar la planta en Firestore", Toast.LENGTH_SHORT).show()
            return
        }

        val nuevosRiegos = riegosPlanta + 1
        db.collection("usuarios").document(uid).collection("plantas")
            .document(plantaId)
            .update("riegos", nuevosRiegos)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    riegosPlanta = nuevosRiegos
                    actualizarVistaDetalle()
                    Toast.makeText(this, "¡Riego registrado! Total: $riegosPlanta", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Error al actualizar riego en Firestore", Toast.LENGTH_SHORT).show()
                }
            }
    }

    fun onEditarPlantaClick(view: View) {
        val uid = auth.currentUser?.uid
        if (uid == null || plantaId.isEmpty()) {
            Toast.makeText(this, "No se pudo identificar la planta en Firestore", Toast.LENGTH_SHORT).show()
            return
        }

        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            val pad = (16 * resources.displayMetrics.density).toInt()
            setPadding(pad, pad / 2, pad, 0)
        }

        val edtNombre = EditText(this).apply {
            hint = getString(R.string.hint_nombre_planta)
            setText(nombrePlanta)
        }
        val edtEspecie = EditText(this).apply {
            hint = getString(R.string.hint_especie_planta)
            setText(especiePlanta)
        }
        container.addView(edtNombre)
        container.addView(edtEspecie)

        AlertDialog.Builder(this)
            .setTitle(R.string.btn_editar)
            .setView(container)
            .setPositiveButton(R.string.btn_guardar_planta) { _, _ ->
                val nuevoNombre = edtNombre.text.toString().trim()
                val nuevaEspecie = edtEspecie.text.toString().trim()

                if (nuevoNombre.isEmpty() || nuevaEspecie.isEmpty()) {
                    Toast.makeText(this, "Nombre y especie son obligatorios", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                db.collection("usuarios").document(uid).collection("plantas")
                    .document(plantaId)
                    .update(
                        mapOf(
                            "nombre" to nuevoNombre,
                            "especie" to nuevaEspecie,
                        ),
                    )
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            nombrePlanta = nuevoNombre
                            especiePlanta = nuevaEspecie
                            actualizarVistaDetalle()
                            Toast.makeText(this, "Planta actualizada", Toast.LENGTH_SHORT).show()
                        } else {
                            Toast.makeText(this, "Error al actualizar en Firestore", Toast.LENGTH_SHORT).show()
                        }
                    }
            }
            .setNegativeButton(R.string.btn_volver, null)
            .show()
    }

    // Delete record from Firestore using document id and finish()
    fun onEliminarPlantaClick(view: View) {
        val uid = auth.currentUser?.uid
        if (uid == null || plantaId.isEmpty()) {
            Toast.makeText(this, "No se pudo identificar la planta en Firestore", Toast.LENGTH_SHORT).show()
            return
        }

        db.collection("usuarios").document(uid).collection("plantas")
            .document(plantaId)
            .delete()
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Toast.makeText(this, "Planta eliminada del registro", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(
                        this,
                        "Error al eliminar de Firestore: ${task.exception?.localizedMessage ?: ""}",
                        Toast.LENGTH_SHORT,
                    ).show()
                }
            }
    }

    fun onVolverListaClick(view: View) {
        finish()
    }
}