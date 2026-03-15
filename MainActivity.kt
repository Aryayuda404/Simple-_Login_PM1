package com.ilham.simple_login2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {

    private lateinit var usernameInput : EditText
    private lateinit var passwordInput : EditText
    private lateinit var loginBtn : Button

    private val validUsername = "Ilham"
    private val validPassword = "Ilham123"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        usernameInput = findViewById(R.id.username_input)
        passwordInput = findViewById(R.id.password_input)
        loginBtn = findViewById(R.id.login_btn)

        loginBtn.setOnClickListener {
            validateLogin()
        }
    }

    private fun validateLogin() {
        val username = usernameInput.text.toString(). trim()
        val password = passwordInput.text.toString().trim()

        when {
            username.isEmpty() && password.isEmpty() -> {
                showMessage("Error", "Username dan Password tidak boleh kosong")
            }
            username.isEmpty() -> {
                showMessage("Error", "Username tidak boleh kosong")
            }
            password.isEmpty() -> {
                showMessage("Error", "Password tidak boleh kosong")
            }
            else -> {
                if (username == validUsername && password == validPassword){
                    showMessage("Sukses", "Login Berhasil, Selamat datang $validUsername")
                } else {
                    showMessage("Error", "Username atau Password Salah")
                }
            }
        }
    }

    private fun showMessage(title: String, message: String) {
        AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton("OK") { dialog, _ -> 
                dialog.dismiss()
            }

            .show()
    }
}