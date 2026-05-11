package com.example.growcery

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val otp = findViewById<EditText>(R.id.etOtp)

        val loginButton =
            findViewById<Button>(R.id.btnLogin)

        loginButton.setOnClickListener {

            if (otp.text.toString() == "1234") {

                startActivity(
                    Intent(this, HomeActivity::class.java)
                )

            } else {

                Toast.makeText(
                    this,
                    "Wrong OTP",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}