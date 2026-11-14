package com.example.plantacare

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DetalleActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        val btnMarcar = findViewById<Button>(R.id.btnMarcar)
        val btnEditar = findViewById<Button>(R.id.btnEditar)
        val btnEliminar = findViewById<Button>(R.id.btnEliminar)
        val btnVolverLista = findViewById<Button>(R.id.btnVolverLista)

        btnMarcar.setOnClickListener {
            Toast.makeText(this, "¡Planta marcada como regada hoy!", Toast.LENGTH_SHORT).show()
        }

        btnEditar.setOnClickListener {
            Toast.makeText(this, "Abriendo modo edición...", Toast.LENGTH_SHORT).show()
        }

        btnEliminar.setOnClickListener {
            Toast.makeText(this, "Planta eliminada del registro", Toast.LENGTH_SHORT).show()
            finish()
        }

        btnVolverLista.setOnClickListener {
            finish()
        }
    }
}
