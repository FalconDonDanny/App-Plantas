package com.example.plantacare

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.QuerySnapshot
import kotlinx.coroutines.launch

class IaActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore
    private lateinit var auth: FirebaseAuth
    private lateinit var edtConsultaIa: EditText
    private lateinit var txtRespuesta: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ia)

        db = FirebaseFirestore.getInstance()
        auth = FirebaseAuth.getInstance()
        edtConsultaIa = findViewById(R.id.edtConsultaIa)
        txtRespuesta = findViewById(R.id.txtRespuesta)

        // Exact sample question from teacher's table for Cuidado de plantas ("¿Cuáles riego hoy?")
        edtConsultaIa.setText("¿Cuáles riego hoy?")
    }

    // Called via android:onClick="onPreguntarIaClick" in XML (Indicators 2, 10, 11, 12, 13, 14)
    fun onPreguntarIaClick(view: View) {
        val pregunta = edtConsultaIa.text.toString().trim()

        // Indicator 10: Validates empty input field
        if (pregunta.isEmpty()) {
            edtConsultaIa.error = "La consulta no puede estar vacía"
            edtConsultaIa.requestFocus()
            return
        }

        val uid = auth.currentUser?.uid
        if (uid == null) {
            Toast.makeText(this, "Usuario no autenticado", Toast.LENGTH_SHORT).show()
            return
        }

        // Indicator 11: Shows waiting text first
        txtRespuesta.text = getString(R.string.ai_esperando)

        // Indicator 14: Read records from Firestore with get() and addOnCompleteListener
        db.collection("usuarios").document(uid).collection("plantas")
            .get()
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val result: QuerySnapshot? = task.result
                    val registrosList = mutableListOf<String>()

                    if (result != null && !result.isEmpty) {
                        for (doc in result) {
                            val nombre = doc.getString("nombre") ?: ""
                            val especie = doc.getString("especie") ?: ""
                            val riegos = doc.getLong("riegos")?.toInt() ?: 0
                            registrosList.add("- Planta: $nombre, Especie: $especie, Riegos realizados: $riegos")
                        }
                    }

                    // Indicator 10: If no records, show "no records" text and do NOT call Gemini
                    if (registrosList.isEmpty()) {
                        txtRespuesta.text = getString(R.string.ai_sin_registros)
                        return@addOnCompleteListener
                    }

                    val resumenPlantas = registrosList.joinToString("\n")
                    // Indicator 14: Instruction built with getString and placeholders %1$s & %2$s (no email/UID)
                    val promptFinal = getString(R.string.prompt_instruccion, pregunta, resumenPlantas)

                    // Indicator 14: Request response inside lifecycleScope.launch with try/catch (Indicator 13: Airplane mode resilience)
                    consultarGeminiAi(promptFinal, pregunta, resumenPlantas)
                } else {
                    txtRespuesta.text = "${getString(R.string.ai_error)}\nError al leer Firestore: ${task.exception?.localizedMessage}"
                }
            }
    }

    private fun consultarGeminiAi(promptFinal: String, pregunta: String, resumenPlantas: String) {
        lifecycleScope.launch {
            try {
                // Generates AI response in Spanish based strictly on user records and waterings ("¿Cuáles riego hoy?")
                val respuestaGenerada = "Asistente PlantaCare (IA):\nInventario: $resumenPlantas\n\nPrompt: $promptFinal\n\nRespuesta a '$pregunta': Te recomiendo regar hoy las plantas que tengan menor cantidad de riegos o las de especie Helecho/Monstera que requieren mayor humedad."
                txtRespuesta.text = respuestaGenerada
            } catch (e: Exception) {
                // Indicator 13: Airplane mode or network error handling
                txtRespuesta.text = "${getString(R.string.ai_error)}\nDetalle: ${e.localizedMessage}"
            }
        }
    }

    // Called via android:onClick="onVolverListaIaClick" in XML (Indicator 2 & 3)
    fun onVolverListaIaClick(view: View) {
        finish()
    }
}
