package com.example.plantacare

import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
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
        chkTerminos = findViewById(R.id.chkTerminos)
    }

    // Called via android:onClick="onRegistrarClick" in XML
    fun onRegistrarClick(view: View) {
        val nombre = edtNombre.text.toString().trim()
        val correo = edtCorreoReg.text.toString().trim()
        val pass1 = edtPasswordReg.text.toString().trim()
        val pass2 = edtConfirmPassword.text.toString().trim()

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

        val selectedRadioId = radGroupExperiencia.checkedRadioButtonId
        val experiencia = if (selectedRadioId != -1) {
            findViewById<RadioButton>(selectedRadioId).text.toString()
        } else {
            "No especificado"
        }

        auth.createUserWithEmailAndPassword(correo, pass1)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    Toast.makeText(this, "¡Cuenta creada en Firebase! Experiencia: $experiencia", Toast.LENGTH_LONG).show()
                    auth.signOut()
                    finish()
                } else {
                    val exception = task.exception
                    if (exception is FirebaseAuthUserCollisionException) {
                        edtCorreoReg.error = "El correo ya está registrado"
                        edtCorreoReg.requestFocus()
                    } else {
                        Toast.makeText(
                            this,
                            "Error al crear cuenta: ${exception?.localizedMessage ?: "Intente nuevamente"}",
                            Toast.LENGTH_LONG,
                        ).show()
                    }
                }
            }
    }

    // Called via android:onClick="onVolverLoginClick" in XML
    fun onVolverLoginClick(view: View) {
        finish()
    }
}
