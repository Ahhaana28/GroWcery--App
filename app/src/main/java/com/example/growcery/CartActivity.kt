package com.example.growcery

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CartActivity : AppCompatActivity() {

    private var milkQty = 1
    private var breadQty = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_cart)

        val milkQuantity =
            findViewById<TextView>(R.id.tvMilkQty)

        val breadQuantity =
            findViewById<TextView>(R.id.tvBreadQty)

        val total =
            findViewById<TextView>(R.id.tvTotal)

        val milkPlus =
            findViewById<Button>(R.id.btnMilkPlus)

        val milkMinus =
            findViewById<Button>(R.id.btnMilkMinus)

        val breadPlus =
            findViewById<Button>(R.id.btnBreadPlus)

        val breadMinus =
            findViewById<Button>(R.id.btnBreadMinus)

        fun updateTotal(){

            val totalPrice =
                (milkQty * 50) + (breadQty * 30)

            total.text = "Total ₹$totalPrice"
        }

        milkQuantity.text = milkQty.toString()

        breadQuantity.text = breadQty.toString()

        updateTotal()

        milkPlus.setOnClickListener {

            milkQty++

            milkQuantity.text =
                milkQty.toString()

            updateTotal()
        }

        milkMinus.setOnClickListener {

            if(milkQty > 1){

                milkQty--

                milkQuantity.text =
                    milkQty.toString()

                updateTotal()
            }
        }

        breadPlus.setOnClickListener {

            breadQty++

            breadQuantity.text =
                breadQty.toString()

            updateTotal()
        }

        breadMinus.setOnClickListener {

            if(breadQty > 1){

                breadQty--

                breadQuantity.text =
                    breadQty.toString()

                updateTotal()
            }
        }
    }
}