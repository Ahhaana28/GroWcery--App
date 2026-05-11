package com.example.growcery

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CheckoutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_checkout)

        val placeOrder =
            findViewById<Button>(R.id.btnPlaceOrder)

        val online =
            findViewById<RadioButton>(R.id.rbOnline)

        val cod =
            findViewById<RadioButton>(R.id.rbCOD)

        placeOrder.setOnClickListener {

            if(online.isChecked){

                Toast.makeText(
                    this,
                    "Online Payment Selected",
                    Toast.LENGTH_SHORT
                ).show()
            }

            if(cod.isChecked){

                Toast.makeText(
                    this,
                    "Cash On Delivery Selected",
                    Toast.LENGTH_SHORT
                ).show()
            }

            startActivity(
                Intent(this, SuccessActivity::class.java)
            )
        }
    }
}
