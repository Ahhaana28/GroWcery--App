package com.example.growcery

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class ProductAdapter(
    private val list: List<Product>
) : RecyclerView.Adapter<ProductAdapter.ViewHolder>() {

    class ViewHolder(view: View)
        : RecyclerView.ViewHolder(view) {

        val name =
            view.findViewById<TextView>(R.id.tvName)

        val price =
            view.findViewById<TextView>(R.id.tvPrice)

        val button =
            view.findViewById<Button>(R.id.btnAdd)

        val image =
            view.findViewById<ImageView>(R.id.imageProduct)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.product_item, parent, false)

        return ViewHolder(view)
    }

    override fun getItemCount(): Int {

        return list.size
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val product = list[position]

        holder.name.text = product.name

        holder.price.text = "₹${product.price}"

        holder.image.setImageResource(product.image)

        holder.button.setOnClickListener {

            CartManager.cartItems.add(product)

            Toast.makeText(
                holder.itemView.context,
                "Added To Cart",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}