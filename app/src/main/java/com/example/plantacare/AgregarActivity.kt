package com.example.plantacare

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AgregarActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar)

        val edtNombrePlanta = findViewById<EditText>(R.id.edtNombrePlanta)
        val edtFrecuenciaRiego = findViewById<EditText>(R.id.edtFrecuenciaRiego)
        val edtUbicacion = findViewById<EditText>(R.id.edtUbicacion)
        val btnGuardarPlanta = findViewById<Button>(R.id.btnGuardarPlanta)
        val btnCancelarAgregar = findViewById<Button>(R.id.btnCancelarAgregar)

        // Fabricated sample data
        edtNombrePlanta.setText("Ficus Lyrata")
        edtFrecuenciaRiego.setText("Cada 10 días")
        edtUbicacion.setText("Living principal")

        btnGuardarPlanta.setOnClickListener {
            val nombre = edtNombrePlanta.text.toString().trim()
            val frecuencia = edtFrecuenciaRiego.text.toString().trim()
            val ubicacion = edtUbicacion.text.toString().trim()

            if (nombre.isNotEmpty() && frecuencia.isNotEmpty() && ubicacion.isNotEmpty()) {
                Toast.makeText(this, "Planta guardada exitosamente", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Complete todos los campos del formulario", Toast.LENGTH_SHORT).show()
            }
        }

        btnCancelarAgregar.setOnClickListener {
            finish()
        }
    }
}
