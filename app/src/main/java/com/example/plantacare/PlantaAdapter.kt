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
        val txtDesc: TextView = view.findViewById(R.id.txtItemDesc)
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
        holder.txtNombre.text = planta.nombre
        holder.txtDesc.text = planta.descripcion
        holder.txtRiegos.text = "Riegos realizados: ${planta.riegosRealizados}"

        // Button click changes the numeric data (+1)
        holder.btnIncrementar.setOnClickListener {
            planta.riegosRealizados++
            holder.txtRiegos.text = "Riegos realizados: ${planta.riegosRealizados}"
            onIncrement(planta, holder.adapterPosition)
        }

        // Row click opens Detail
        holder.itemView.setOnClickListener {
            onClick(planta)
        }
    }

    override fun getItemCount() = listaPlantas.size
}
