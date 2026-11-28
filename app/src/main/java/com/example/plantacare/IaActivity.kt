package com.example.plantacare

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class IaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ia)

        val edtConsultaIa = findViewById<EditText>(R.id.edtConsultaIa)
        val btnPreguntarIa = findViewById<Button>(R.id.btnPreguntarIa)
        val txtRespuesta = findViewById<TextView>(R.id.txtRespuesta)
        val btnVolverListaIa = findViewById<Button>(R.id.btnVolverListaIa)

        // Fabricated sample question
        edtConsultaIa.setText("¿Por qué las hojas de mi Monstera tienen puntas marrones?")

        btnPreguntarIa.setOnClickListener {
            val pregunta = edtConsultaIa.text.toString().trim()
            if (pregunta.isEmpty()) {
                edtConsultaIa.error = "La consulta no puede estar vacía"
                edtConsultaIa.requestFocus()
                return@setOnClickListener
            }

            txtRespuesta.text = "Consejo IA: Las puntas marrones en la Monstera suelen deberse a falta de humedad ambiental o exceso de riego. Te recomiendo pulverizar agua en sus hojas cada 2 días."
            Toast.makeText(this, "Respuesta generada con éxito", Toast.LENGTH_SHORT).show()
        }

        btnVolverListaIa.setOnClickListener {
            finish()
        }
    }
}
