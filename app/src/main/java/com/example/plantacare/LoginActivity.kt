package com.example.plantacare

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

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

        val edtCorreo = findViewById<EditText>(R.id.edtCorreo)
        val edtPassword = findViewById<EditText>(R.id.edtPassword)
        val btnIngresar = findViewById<Button>(R.id.btnIngresar)
        val btnIrRegistro = findViewById<Button>(R.id.btnIrRegistro)

        // Fabricated sample data
        edtCorreo.setText("botanico_demo@plantacare.com")
        edtPassword.setText("PlantaSecure2024*")

        btnIngresar.setOnClickListener {
            val correo = edtCorreo.text.toString().trim()
            val password = edtPassword.text.toString().trim()

            // Strict validations per Session 4 rubric
            if (correo.isEmpty()) {
                edtCorreo.error = "El correo no puede estar vacío"
                edtCorreo.requestFocus()
                return@setOnClickListener
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
                edtCorreo.error = "Formato de correo inválido"
                edtCorreo.requestFocus()
                return@setOnClickListener
            }

            if (password.length < 6) {
                edtPassword.error = "La contraseña debe tener al menos 6 caracteres"
                edtPassword.requestFocus()
                return@setOnClickListener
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

        btnIrRegistro.setOnClickListener {
            val intent = Intent(this, RegistroActivity::class.java)
            startActivity(intent)
        }
    }
}
