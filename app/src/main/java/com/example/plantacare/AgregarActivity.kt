package com.example.plantacare

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class AgregarActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar)

        val spnTipoPlanta = findViewById<Spinner>(R.id.spnTipoPlanta)
        val edtNombrePlanta = findViewById<EditText>(R.id.edtNombrePlanta)
        val edtFrecuenciaRiego = findViewById<EditText>(R.id.edtFrecuenciaRiego)
        val edtUbicacion = findViewById<EditText>(R.id.edtUbicacion)
        val btnGuardarPlanta = findViewById<Button>(R.id.btnGuardarPlanta)
        val btnCancelarAgregar = findViewById<Button>(R.id.btnCancelarAgregar)

        // Populate Spinner
        val categorias = arrayOf("Interior", "Exterior", "Suculenta", "Frutal")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categorias)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spnTipoPlanta.adapter = adapter

        // Fabricated sample data
        edtNombrePlanta.setText("Ficus Lyrata")
        edtFrecuenciaRiego.setText("Cada 10 días")
        edtUbicacion.setText("Living principal")

        btnGuardarPlanta.setOnClickListener {
            val nombre = edtNombrePlanta.text.toString().trim()
            val frecuencia = edtFrecuenciaRiego.text.toString().trim()
            val ubicacion = edtUbicacion.text.toString().trim()
            val categoriaSeleccionada = spnTipoPlanta.selectedItem.toString()

            if (nombre.isEmpty()) {
                edtNombrePlanta.error = "El nombre no puede estar vacío"
                edtNombrePlanta.requestFocus()
                return@setOnClickListener
            }

            if (frecuencia.isEmpty() || ubicacion.isEmpty()) {
                Toast.makeText(this, "Complete todos los campos del formulario", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Toast.makeText(this, "Opción Spinner: $categoriaSeleccionada | Buscado/Guardado: $nombre", Toast.LENGTH_LONG).show()
            finish()
        }

        btnCancelarAgregar.setOnClickListener {
            finish()
        }
    }
}
