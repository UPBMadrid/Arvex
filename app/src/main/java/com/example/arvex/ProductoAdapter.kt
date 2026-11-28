package com.example.arvex

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.FirebaseDatabase
import java.text.NumberFormat
import java.util.Locale

class ProductoAdapter(
    private val listaProductos: MutableList<Producto>
) : RecyclerView.Adapter<ProductoAdapter.ProductoViewHolder>() {

    private val formatoMoneda =
        NumberFormat.getCurrencyInstance(Locale("es", "CO"))

    class ProductoViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val tvNumeroProducto: TextView =
            itemView.findViewById(R.id.tvNumeroProducto)

        val tvNombre: TextView =
            itemView.findViewById(R.id.tvNombre)

        val tvDescripcion: TextView =
            itemView.findViewById(R.id.tvDescripcion)

        val tvPrecio: TextView =
            itemView.findViewById(R.id.tvValor)

        val btnEliminar: Button =
            itemView.findViewById(R.id.btnEliminarProducto)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductoViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_producto, parent, false)

        return ProductoViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ProductoViewHolder,
        position: Int
    ) {

        val producto = listaProductos[position]

        // Numeración consecutiva de productos
        val numeroProducto = String.format(
            Locale.US,
            "%03d",
            position + 1
        )

        holder.tvNumeroProducto.text =
            "PRODUCTO #$numeroProducto"

        holder.tvNombre.text =
            "Nombre: ${producto.nombre}"

        holder.tvDescripcion.text =
            "Descripción: ${producto.descripcion}"

        holder.tvPrecio.text =
            "Precio: ${formatoMoneda.format(producto.precio)}"

        holder.btnEliminar.setOnClickListener {

            FirebaseDatabase.getInstance()
                .reference
                .child("productos")
                .child(producto.id)
                .removeValue()
                .addOnSuccessListener {
                    Toast.makeText(
                        holder.itemView.context,
                        "Producto eliminado correctamente",
                        Toast.LENGTH_SHORT
                    ).show()
                }
                .addOnFailureListener { error ->
                    Toast.makeText(
                        holder.itemView.context,
                        "Error al eliminar: ${error.message}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
        }
    }

    override fun getItemCount(): Int {
        return listaProductos.size
    }

    fun actualizarProductos(nuevosProductos: List<Producto>) {
        listaProductos.clear()
        listaProductos.addAll(nuevosProductos)
        notifyDataSetChanged()
    }
}
