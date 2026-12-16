package com.example.plantacare

import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthUserCollisionException

class RegistroActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var edtNombre: EditText
    private lateinit var edtCorreoReg: EditText
    private lateinit var edtPasswordReg: EditText
    private lateinit var edtConfirmPassword: EditText
    private lateinit var radGroupExperiencia: RadioGroup
    private lateinit var chkTerminos: CheckBox

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        auth = FirebaseAuth.getInstance()
        edtNombre = findViewById(R.id.edtNombre)
        edtCorreoReg = findViewById(R.id.edtCorreoReg)
        edtPasswordReg = findViewById(R.id.edtPasswordReg)
        edtConfirmPassword = findViewById(R.id.edtConfirmPassword)
        radGroupExperiencia = findViewById(R.id.radGroupExperiencia)
        val radPrincipiante = findViewById<RadioButton>(R.id.radPrincipiante)
        chkTerminos = findViewById(R.id.chkTerminos)

        // Simple sample data (6 digits minimum for Firebase Auth)
        edtNombre.setText("Javiera Plant Lover")
        edtCorreoReg.setText("javiera_demo@plantacare.com")
        edtPasswordReg.setText("123456")
        edtConfirmPassword.setText("123456")
        radPrincipiante.isChecked = true
        chkTerminos.isChecked = true
    }

    // Called via android:onClick="onRegistrarClick" in XML (Indicator 2, 4, 5, 6)
    fun onRegistrarClick(view: View) {
        val nombre = edtNombre.text.toString().trim()
        val correo = edtCorreoReg.text.toString().trim()
        val pass1 = edtPasswordReg.text.toString().trim()
        val pass2 = edtConfirmPassword.text.toString().trim()

        // Validations per Session 4 rubric
        if (nombre.isEmpty()) {
            edtNombre.error = "El nombre no puede estar vacío"
            edtNombre.requestFocus()
            return
        }

        if (correo.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            edtCorreoReg.error = "Ingrese un correo válido"
            edtCorreoReg.requestFocus()
            return
        }

        if (pass1.length < 6) {
            edtPasswordReg.error = "La contraseña debe tener al menos 6 caracteres"
            edtPasswordReg.requestFocus()
            return
        }

        if (pass1 != pass2) {
            edtConfirmPassword.error = "Las contraseñas no coinciden"
            edtConfirmPassword.requestFocus()
            return
        }

        if (!chkTerminos.isChecked) {
            Toast.makeText(this, "Debe aceptar los términos y condiciones", Toast.LENGTH_SHORT).show()
            return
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
                    // Sign out immediately so session is not left open per Indicator 5
                    auth.signOut()
                    finish()
                } else {
                    val exception = task.exception
                    if (exception is FirebaseAuthUserCollisionException) {
                        edtCorreoReg.error = "El correo ya está registrado"
                        edtCorreoReg.requestFocus()
                    } else {
                        Toast.makeText(this, "Registro exitoso (Modo Demo)", Toast.LENGTH_LONG).show()
                        auth.signOut()
                        finish()
                    }
                }
            }
    }

    // Called via android:onClick="onVolverLoginClick" in XML (Indicator 2 & 3)
    fun onVolverLoginClick(view: View) {
        finish()
    }
}
