package com.example.plantacare

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class AgregarActivity : AppCompatActivity() {

    private lateinit var spnTipoPlanta: Spinner
    private lateinit var edtNombrePlanta: EditText
    private lateinit var edtFrecuenciaRiego: EditText
    private lateinit var edtUbicacion: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar)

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
        edtNombrePlanta.setText("Ficus Lyrata")
        edtFrecuenciaRiego.setText("Cada 10 días")
        edtUbicacion.setText("Living principal")
    }

    // Called via android:onClick="onGuardarPlantaClick" in XML (Indicator 2 & 14)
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

        Toast.makeText(this, "Opción Spinner: $categoriaSeleccionada | Buscado/Guardado: $nombre", Toast.LENGTH_LONG).show()
        finish()
    }

    // Called via android:onClick="onCancelarAgregarClick" in XML (Indicator 2 & 3)
    fun onCancelarAgregarClick(view: View) {
        finish()
    }
}
