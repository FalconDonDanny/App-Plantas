package com.example.plantacare

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PlantaAdapter(
    private val listaPlantas: List<Planta>,
    private val onClick: (Planta) -> Unit,
    private val onIncrement: (Planta, Int) -> Unit
) : RecyclerView.Adapter<PlantaAdapter.PlantaViewHolder>() {

    class PlantaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtNombre: TextView = view.findViewById(R.id.txtItemNombre)
        val txtEspecie: TextView = view.findViewById(R.id.txtItemEspecie)
        val txtRiegos: TextView = view.findViewById(R.id.txtItemRiegos)
        val btnIncrementar: Button = view.findViewById(R.id.btnIncrementarRiego)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlantaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_planta, parent, false)
        return PlantaViewHolder(view)
    }

    override fun onBindViewHolder(holder: PlantaViewHolder, position: Int) {
        val planta = listaPlantas[position]
        val context = holder.itemView.context
        holder.txtNombre.text = planta.nombre
        holder.txtEspecie.text = context.getString(R.string.item_especie_format, planta.especie)
        holder.txtRiegos.text = context.getString(R.string.item_riegos_format, planta.riegos)

        // Button click requests numeric increment (+1 al regar)
        holder.btnIncrementar.setOnClickListener {
            val pos = holder.adapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                onIncrement(planta, pos)
            }
        }

        // Row click opens Detail
        holder.itemView.setOnClickListener {
            onClick(planta)
        }
    }

    override fun getItemCount() = listaPlantas.size
}
