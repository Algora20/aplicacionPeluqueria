package com.example.aplicacionpeluquerias.recycler

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.aplicacionpeluquerias.databinding.ItemPeluqueriaBinding

class PeluqueriaAdapter(
    var items: List<Peluqueria>,
    private val onFavClick: (Peluqueria) -> Unit
) : RecyclerView.Adapter<PeluqueriaAdapter.PeluqueriaViewHolder>() {

    inner class PeluqueriaViewHolder(private val binding: ItemPeluqueriaBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(peluqueria: Peluqueria) {
            binding.tvTitulo.text = peluqueria.nombre
            binding.tvDescripcion.text = peluqueria.descripcion
            binding.ivPeluqueria.setImageResource(peluqueria.imagenResId)

            binding.cbFav.setOnCheckedChangeListener(null)
            binding.cbFav.isChecked = peluqueria.fav

            binding.cbFav.setOnCheckedChangeListener { _, isChecked ->
                peluqueria.fav = isChecked
                onFavClick(peluqueria)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PeluqueriaViewHolder {
        val binding = ItemPeluqueriaBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PeluqueriaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PeluqueriaViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}