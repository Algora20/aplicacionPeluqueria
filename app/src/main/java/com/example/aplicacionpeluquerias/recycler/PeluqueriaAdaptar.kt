package com.example.aplicacionpeluquerias.recycler

import android.media.MediaPlayer
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.aplicacionpeluquerias.R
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

            if(peluqueria.fav){
                binding.Fav.setImageResource(R.drawable.ic_fav_true)
            }else{
                binding.Fav.setImageResource(R.drawable.ic_fav_false)
            }
            /*
            binding.Fav.setOnCheckedChangeListener(null)
            binding.Fav.isChecked = peluqueria.fav

            binding.Fav.setOnCheckedChangeListener { _, isChecked ->
                peluqueria.fav = isChecked
                onFavClick(peluqueria)
            }

             */
            binding.Fav.setOnClickListener {
                val sonidoResId = if (!peluqueria.fav) R.raw.fav_on else R.raw.fav_of

                val mediaPlayer = MediaPlayer.create(binding.root.context, sonidoResId)
                mediaPlayer?.setOnCompletionListener { mp ->
                    mp.release()
                }
                mediaPlayer?.start()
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