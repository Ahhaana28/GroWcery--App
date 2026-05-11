package com.example.growcery

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeActivity : AppCompatActivity() {

    lateinit var recyclerView: RecyclerView

    lateinit var productList: MutableList<Product>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_home)

        recyclerView =
            findViewById(R.id.recyclerView)

        val cartButton =
            findViewById<Button>(R.id.btnCart)

        val search =
            findViewById<EditText>(R.id.etSearch)

        val all =
            findViewById<Button>(R.id.btnAll)

        val dairy =
            findViewById<Button>(R.id.btnDairy)

        val bakery =
            findViewById<Button>(R.id.btnBakery)

        val fruits =
            findViewById<Button>(R.id.btnFruits)

        val grains =
            findViewById<Button>(R.id.btnGrains)

        productList = mutableListOf(

            Product("Milk", 50, R.drawable.milk, "Dairy"),

            Product("Bread", 30, R.drawable.bread, "Bakery"),

            Product("Apple", 120, R.drawable.apple, "Fruits"),

            Product("Rice", 500, R.drawable.rice, "Grains"),

            Product("Eggs", 90, R.drawable.eggs, "Dairy")
        )

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        recyclerView.adapter =
            ProductAdapter(productList)

        cartButton.setOnClickListener {

            startActivity(
                Intent(this, CartActivity::class.java)
            )
        }

        search.addTextChangedListener(object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {
            }

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {

                val filteredList = productList.filter {

                    it.name.contains(
                        s.toString(),
                        ignoreCase = true
                    )
                }

                recyclerView.adapter =
                    ProductAdapter(filteredList)
            }

            override fun afterTextChanged(s: Editable?) {
            }
        })

        all.setOnClickListener {

            recyclerView.adapter =
                ProductAdapter(productList)
        }

        dairy.setOnClickListener {

            val dairyList = productList.filter {

                it.category == "Dairy"
            }

            recyclerView.adapter =
                ProductAdapter(dairyList)
        }

        bakery.setOnClickListener {

            val bakeryList = productList.filter {

                it.category == "Bakery"
            }

            recyclerView.adapter =
                ProductAdapter(bakeryList)
        }

        fruits.setOnClickListener {

            val fruitsList = productList.filter {

                it.category == "Fruits"
            }

            recyclerView.adapter =
                ProductAdapter(fruitsList)
        }

        grains.setOnClickListener {

            val grainsList = productList.filter {

                it.category == "Grains"
            }

            recyclerView.adapter =
                ProductAdapter(grainsList)
        }
    }
}