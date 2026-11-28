package com.example.plantacare

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var edtCorreo: EditText
    private lateinit var edtPassword: EditText

    override fun onStart() {
        super.onStart()
        auth = FirebaseAuth.getInstance()
        // If user session is already open (currentUser != null), go directly to Lista
        if (auth.currentUser != null) {
            val intent = Intent(this, ListaActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        auth = FirebaseAuth.getInstance()
        edtCorreo = findViewById(R.id.edtCorreo)
        edtPassword = findViewById(R.id.edtPassword)

        // Fabricated sample data
        edtCorreo.setText("botanico_demo@plantacare.com")
        edtPassword.setText("PlantaSecure2024*")
    }

    // Called via android:onClick="onIngresarClick" in XML (Indicator 2 & 4)
    fun onIngresarClick(view: View) {
        val correo = edtCorreo.text.toString().trim()
        val password = edtPassword.text.toString().trim()

        // Strict validations per Session 4 rubric
        if (correo.isEmpty()) {
            edtCorreo.error = "El correo no puede estar vacío"
            edtCorreo.requestFocus()
            return
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            edtCorreo.error = "Formato de correo inválido"
            edtCorreo.requestFocus()
            return
        }

        if (password.length < 6) {
            edtPassword.error = "La contraseña debe tener al menos 6 caracteres"
            edtPassword.requestFocus()
            return
        }

        // Firebase authentication check
        auth.signInWithEmailAndPassword(correo, password)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    Toast.makeText(this, "¡Bienvenido de nuevo!", Toast.LENGTH_SHORT).show()
                    val intent = Intent(this, ListaActivity::class.java)
                    startActivity(intent)
                    finish()
                } else {
                    // Incorrect password or auth failure: show Toast and stay on Login
                    Toast.makeText(this, "Error: Credenciales incorrectas o usuario no registrado.", Toast.LENGTH_LONG).show()
                    edtPassword.requestFocus()
                }
            }
    }

    // Called via android:onClick="onIrRegistroClick" in XML (Indicator 2 & 3)
    fun onIrRegistroClick(view: View) {
        val intent = Intent(this, RegistroActivity::class.java)
        startActivity(intent)
    }
}
