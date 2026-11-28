package com.example.plantacare

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DetalleActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        val txtDetalleNombre = findViewById<TextView>(R.id.txtDetalleNombre)
        val txtDetalleInfo = findViewById<TextView>(R.id.txtDetalleInfo)

        // Receive data via Intent using getStringExtra and getIntExtra matching teacher's table model
        val nombre = intent.getStringExtra("NOMBRE_PLANTA") ?: "Monstera Deliciosa"
        val especie = intent.getStringExtra("ESPECIE_PLANTA") ?: "Monstera deliciosa"
        val riegos = intent.getIntExtra("RIEGOS_PLANTA", 0)

        txtDetalleNombre.text = nombre
        txtDetalleInfo.text = "Especie: $especie\nTotal de Riegos: $riegos\nEstado: Planta saludable y en óptimas condiciones de cuidado."
    }

    // Called via android:onClick="onMarcarRiegoClick" in XML (Indicator 2)
    fun onMarcarRiegoClick(view: View) {
        Toast.makeText(this, "¡Planta marcada como regada hoy!", Toast.LENGTH_SHORT).show()
    }

    // Called via android:onClick="onEditarPlantaClick" in XML (Indicator 2)
    fun onEditarPlantaClick(view: View) {
        Toast.makeText(this, "Abriendo modo edición...", Toast.LENGTH_SHORT).show()
    }

    // Called via android:onClick="onEliminarPlantaClick" in XML (Indicator 2)
    fun onEliminarPlantaClick(view: View) {
        Toast.makeText(this, "Planta eliminada del registro", Toast.LENGTH_SHORT).show()
        finish()
    }

    // Called via android:onClick="onVolverListaClick" in XML (Indicator 2 & 3)
    fun onVolverListaClick(view: View) {
        finish()
    }
}
