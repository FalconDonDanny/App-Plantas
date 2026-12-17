package com.example.plantacare

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.view.View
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
            startActivity(Intent(this, ListaActivity::class.java))
            finish()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        auth = FirebaseAuth.getInstance()
        edtCorreo = findViewById(R.id.edtCorreo)
        edtPassword = findViewById(R.id.edtPassword)
    }

    // Called via android:onClick="onIngresarClick" in XML
    fun onIngresarClick(view: View) {
        val correo = edtCorreo.text.toString().trim()
        val password = edtPassword.text.toString().trim()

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

        auth.signInWithEmailAndPassword(correo, password)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    Toast.makeText(this, "¡Bienvenido a PlantaCare!", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this, ListaActivity::class.java))
                    finish()
                } else {
                    val detail = task.exception?.localizedMessage ?: "Credenciales incorrectas"
                    Toast.makeText(this, "No se pudo ingresar: $detail", Toast.LENGTH_LONG).show()
                    edtPassword.requestFocus()
                }
            }
    }

    // Called via android:onClick="onIrRegistroClick" in XML
    fun onIrRegistroClick(view: View) {
        startActivity(Intent(this, RegistroActivity::class.java))
    }
}