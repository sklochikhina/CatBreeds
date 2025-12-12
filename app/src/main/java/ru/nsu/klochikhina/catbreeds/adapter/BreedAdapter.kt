package ru.nsu.klochikhina.catbreeds.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import ru.nsu.klochikhina.catbreeds.R
import ru.nsu.klochikhina.catbreeds.databinding.ItemBreedBinding
import ru.nsu.klochikhina.catbreeds.model.Breed

class BreedAdapter(
    private val breeds: List<Breed>,
    private val onClick: (Breed) -> Unit
) : RecyclerView.Adapter<BreedAdapter.BreedViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BreedViewHolder {
        val binding = ItemBreedBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BreedViewHolder(binding, onClick)
    }

    override fun onBindViewHolder(holder: BreedViewHolder, position: Int) {
        holder.bind(breeds[position])
    }

    override fun getItemCount() = breeds.size

    class BreedViewHolder(private val binding: ItemBreedBinding, val onClick: (Breed) -> Unit) : RecyclerView.ViewHolder(binding.root) {
        fun bind(breed: Breed) {
            binding.breedName.text = breed.name
            binding.breedOrigin.text = breed.origin

            binding.breedImage.load(breed.image?.url) {
                crossfade(true)
                placeholder(R.drawable.loading)
                error(R.drawable.error_image)
            }
            binding.root.setOnClickListener {
                onClick(breed)
            }
        }
    }
}
