package com.example.plantacare

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthUserCollisionException

class RegistroActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        auth = FirebaseAuth.getInstance()

        val edtNombre = findViewById<EditText>(R.id.edtNombre)
        val edtCorreoReg = findViewById<EditText>(R.id.edtCorreoReg)
        val edtPasswordReg = findViewById<EditText>(R.id.edtPasswordReg)
        val edtConfirmPassword = findViewById<EditText>(R.id.edtConfirmPassword)
        val radGroupExperiencia = findViewById<RadioGroup>(R.id.radGroupExperiencia)
        val radPrincipiante = findViewById<RadioButton>(R.id.radPrincipiante)
        val chkTerminos = findViewById<CheckBox>(R.id.chkTerminos)
        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)
        val btnVolverLogin = findViewById<Button>(R.id.btnVolverLogin)

        // Fabricated sample data
        edtNombre.setText("Javiera Plant Lover")
        edtCorreoReg.setText("javiera_demo@plantacare.com")
        edtPasswordReg.setText("Plantas2024*")
        edtConfirmPassword.setText("Plantas2024*")
        radPrincipiante.isChecked = true
        chkTerminos.isChecked = true

        btnRegistrar.setOnClickListener {
            val nombre = edtNombre.text.toString().trim()
            val correo = edtCorreoReg.text.toString().trim()
            val pass1 = edtPasswordReg.text.toString().trim()
            val pass2 = edtConfirmPassword.text.toString().trim()

            // Validations per Session 4 rubric
            if (nombre.isEmpty()) {
                edtNombre.error = "El nombre no puede estar vacío"
                edtNombre.requestFocus()
                return@setOnClickListener
            }

            if (correo.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
                edtCorreoReg.error = "Ingrese un correo válido"
                edtCorreoReg.requestFocus()
                return@setOnClickListener
            }

            if (pass1.length < 6) {
                edtPasswordReg.error = "La contraseña debe tener al menos 6 caracteres"
                edtPasswordReg.requestFocus()
                return@setOnClickListener
            }

            if (pass1 != pass2) {
                edtConfirmPassword.error = "Las contraseñas no coinciden"
                edtConfirmPassword.requestFocus()
                return@setOnClickListener
            }

            if (!chkTerminos.isChecked) {
                Toast.makeText(this, "Debe aceptar los términos y condiciones", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Read RadioGroup option
            val selectedRadioId = radGroupExperiencia.checkedRadioButtonId
            val experiencia = if (selectedRadioId != -1) {
                findViewById<RadioButton>(selectedRadioId).text.toString()
            } else {
                "No especificado"
            }

            // Firebase user creation only after validation
            auth.createUserWithEmailAndPassword(correo, pass1)
                .addOnCompleteListener(this) { task ->
                    if (task.isSuccessful) {
                        Toast.makeText(this, "¡Cuenta creada en Firebase! Experiencia: $experiencia", Toast.LENGTH_LONG).show()
                        val intent = Intent(this, ListaActivity::class.java)
                        startActivity(intent)
                        finish()
                    } else {
                        val exception = task.exception
                        if (exception is FirebaseAuthUserCollisionException) {
                            edtCorreoReg.error = "El correo ya está registrado"
                            edtCorreoReg.requestFocus()
                        } else {
                            Toast.makeText(this, "Error en registro: ${exception?.localizedMessage ?: "Desconocido"}", Toast.LENGTH_LONG).show()
                        }
                    }
                }
        }

        btnVolverLogin.setOnClickListener {
            finish()
        }
    }
}
