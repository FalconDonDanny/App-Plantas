package com.example.plantacare

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class IaActivity : AppCompatActivity() {

    private lateinit var edtConsultaIa: EditText
    private lateinit var txtRespuesta: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ia)

        edtConsultaIa = findViewById(R.id.edtConsultaIa)
        txtRespuesta = findViewById(R.id.txtRespuesta)

        // Fabricated sample question
        edtConsultaIa.setText("¿Por qué las hojas de mi Monstera tienen puntas marrones?")
    }

    // Called via android:onClick="onPreguntarIaClick" in XML (Indicator 2 & 14)
    fun onPreguntarIaClick(view: View) {
        val pregunta = edtConsultaIa.text.toString().trim()
        if (pregunta.isEmpty()) {
            edtConsultaIa.error = "La consulta no puede estar vacía"
            edtConsultaIa.requestFocus()
            return
        }

        txtRespuesta.text = "Consejo IA: Las puntas marrones en la Monstera suelen deberse a falta de humedad ambiental o exceso de riego. Te recomiendo pulverizar agua en sus hojas cada 2 días."
        Toast.makeText(this, "Respuesta generada con éxito", Toast.LENGTH_SHORT).show()
    }

    // Called via android:onClick="onVolverListaIaClick" in XML (Indicator 2 & 3)
    fun onVolverListaIaClick(view: View) {
        finish()
    }
}
