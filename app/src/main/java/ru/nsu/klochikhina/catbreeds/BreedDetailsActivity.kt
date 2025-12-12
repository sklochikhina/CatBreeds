package ru.nsu.klochikhina.catbreeds

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri
import coil.load
import ru.nsu.klochikhina.catbreeds.databinding.ActivityBreedDetailsBinding
import ru.nsu.klochikhina.catbreeds.model.Breed

class BreedDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBreedDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBreedDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val breed = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("breed", Breed::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("breed")
        }

        breed?.let { populateUi(it) }
    }

    private fun populateUi(breed: Breed) {
        supportActionBar?.title = breed.name
        binding.breedImage.load(breed.image?.url) {
            crossfade(true)
            placeholder(R.drawable.loading)
            error(R.drawable.error_image)
        }
        binding.breedName.text = breed.name

        breed.altNames?.takeIf { it.isNotBlank() }?.let {
            binding.breedAltNames.text = "Also known as: $it"
            binding.breedAltNames.visibility = View.VISIBLE
        } ?: run {
            binding.breedAltNames.visibility = View.GONE
        }

        breed.origin?.let {
            binding.breedOrigin.text = "Origin: $it"
            binding.breedOrigin.visibility = View.VISIBLE
        } ?: run {
            binding.breedOrigin.visibility = View.GONE
        }

        breed.weight?.metric?.let {
            binding.breedWeight.text = "Weight: $it kg"
            binding.breedWeight.visibility = View.VISIBLE
        } ?: run {
            binding.breedWeight.visibility = View.GONE
        }

        binding.breedDescription.text = breed.description
        binding.breedTemperament.text = "Temperament: ${breed.temperament}"

        binding.wikipediaButton.setOnClickListener {
            breed.wikipediaUrl?.let { url ->
                val intent = Intent(Intent.ACTION_VIEW, url.toUri())
                startActivity(intent)
            }
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
