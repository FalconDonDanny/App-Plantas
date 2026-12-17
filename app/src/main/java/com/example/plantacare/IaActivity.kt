package com.example.plantacare

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.QuerySnapshot
import kotlinx.coroutines.launch

class IaActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore
    private lateinit var auth: FirebaseAuth
    private lateinit var generativeModel: GenerativeModel
    private lateinit var edtConsultaIa: EditText
    private lateinit var btnPreguntarIa: Button
    private lateinit var txtRespuesta: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ia)

        db = FirebaseFirestore.getInstance()
        auth = FirebaseAuth.getInstance()
        generativeModel = Firebase.ai(backend = GenerativeBackend.googleAI())
            .generativeModel(getString(R.string.ai_model_name))

        edtConsultaIa = findViewById(R.id.edtConsultaIa)
        btnPreguntarIa = findViewById(R.id.btnPreguntarIa)
        txtRespuesta = findViewById(R.id.txtRespuesta)
    }

    // Called via android:onClick="onPreguntarIaClick" in XML (Indicators 10-14)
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
        btnPreguntarIa.isEnabled = false

        // Indicator 14: Read records from Firestore with get() and addOnCompleteListener
        db.collection("usuarios").document(uid).collection("plantas")
            .get()
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val result: QuerySnapshot? = task.result
                    val registrosList = mutableListOf<String>()

                    if ((result != null) && !result.isEmpty) {
                        for (doc in result) {
                            val nombre = doc.getString("nombre") ?: ""
                            val especie = doc.getString("especie") ?: ""
                            val riegos = (doc.getLong("riegos") ?: 0L).toInt()
                            registrosList.add("- Planta: $nombre, Especie: $especie, Riegos realizados: $riegos")
                        }
                    }

                    // Indicator 10: If no records, show "no records" text and do NOT call Gemini
                    if (registrosList.isEmpty()) {
                        txtRespuesta.text = getString(R.string.ai_sin_registros)
                        btnPreguntarIa.isEnabled = true
                        return@addOnCompleteListener
                    }

                    val resumenPlantas = registrosList.joinToString("\n")
                    // Indicator 14: Instruction built with getString and placeholders %1$s & %2$s (no email/UID)
                    val promptFinal = getString(R.string.prompt_instruccion, pregunta, resumenPlantas)

                    // Indicator 14: Request response inside lifecycleScope.launch with try/catch (Indicator 13)
                    consultarGeminiAi(promptFinal)
                } else {
                    txtRespuesta.text = "${getString(R.string.ai_error)}\nError al leer Firestore: ${task.exception?.localizedMessage ?: "Sin conexión"}"
                    btnPreguntarIa.isEnabled = true
                }
            }
    }

    private fun consultarGeminiAi(promptFinal: String) {
        lifecycleScope.launch {
            try {
                val response = generativeModel.generateContent(promptFinal)
                val texto = response.text?.trim()
                txtRespuesta.text = if (!texto.isNullOrEmpty()) {
                    texto
                } else {
                    getString(R.string.ai_error)
                }
            } catch (e: Exception) {
                // Indicator 13: Airplane mode or network error handling
                txtRespuesta.text = "${getString(R.string.ai_error)}\nDetalle: ${e.localizedMessage ?: "Sin conexión"}"
            } finally {
                btnPreguntarIa.isEnabled = true
            }
        }
    }

    // Called via android:onClick="onVolverListaIaClick" in XML
    fun onVolverListaIaClick(view: View) {
        finish()
    }
}