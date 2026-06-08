package com.example.tpsynthese.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.tpsynthese.R
import com.example.tpsynthese.models.Pharmacie

class PharmacieAdapter(
    private val pharmacies: List<Pharmacie>,
    private val onDeleteClick: (Pharmacie) -> Unit
) : RecyclerView.Adapter<PharmacieAdapter.PharmacieViewHolder>() {

    class PharmacieViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textName: TextView = itemView.findViewById(R.id.tvNomPharmacie)
        val textAddress: TextView = itemView.findViewById(R.id.tvAdresse)
        val textPhone: TextView = itemView.findViewById(R.id.tvPhone)
        val btnDelete: ImageView = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PharmacieViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_pharmacie, parent, false)
        return PharmacieViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: PharmacieViewHolder,
        position: Int
    ) {
        val pharmacie = pharmacies[position]
        holder.textName.text = pharmacie.name
        holder.textAddress.text = pharmacie.ville
        holder.textPhone.text = pharmacie.phone

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = android.content.Intent(context, com.example.tpsynthese.view.DetailPharmacieActivity::class.java).apply {
                putExtra("NOM", pharmacie.name)
                putExtra("VILLE", pharmacie.ville)
                putExtra("PHONE", pharmacie.phone)
            }
            context.startActivity(intent)
        }

        holder.btnDelete.setOnClickListener {
            onDeleteClick(pharmacie)
        }
    }

    override fun getItemCount(): Int {
        return pharmacies.size
    }
}
