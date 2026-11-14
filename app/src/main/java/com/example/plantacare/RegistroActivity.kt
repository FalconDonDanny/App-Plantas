package com.example.plantacare

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class RegistroActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        val edtNombre = findViewById<EditText>(R.id.edtNombre)
        val edtCorreoReg = findViewById<EditText>(R.id.edtCorreoReg)
        val edtPasswordReg = findViewById<EditText>(R.id.edtPasswordReg)
        val edtConfirmPassword = findViewById<EditText>(R.id.edtConfirmPassword)
        val radGroupExperiencia = findViewById<RadioGroup>(R.id.radGroupExperiencia)
        val chkTerminos = findViewById<CheckBox>(R.id.chkTerminos)
        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)
        val btnVolverLogin = findViewById<Button>(R.id.btnVolverLogin)

        // Fabricated sample data
        edtNombre.setText("Javiera Plant Lover")
        edtCorreoReg.setText("javiera_demo@plantacare.com")
        edtPasswordReg.setText("Plantas2024*")
        edtConfirmPassword.setText("Plantas2024*")
        chkTerminos.isChecked = true

        btnRegistrar.setOnClickListener {
            val nombre = edtNombre.text.toString().trim()
            val correo = edtCorreoReg.text.toString().trim()
            val pass1 = edtPasswordReg.text.toString().trim()
            val pass2 = edtConfirmPassword.text.toString().trim()

            if (nombre.isEmpty() || correo.isEmpty() || pass1.isEmpty() || pass2.isEmpty()) {
                Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (pass1 != pass2) {
                Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!chkTerminos.isChecked) {
                Toast.makeText(this, "Debe aceptar los términos y condiciones", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Toast.makeText(this, "Registro exitoso", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, ListaActivity::class.java)
            startActivity(intent)
            finish()
        }

        btnVolverLogin.setOnClickListener {
            finish()
        }
    }
}
