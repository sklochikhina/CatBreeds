package ru.nsu.klochikhina.catbreeds

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ru.nsu.klochikhina.catbreeds.adapter.BreedAdapter
import ru.nsu.klochikhina.catbreeds.databinding.ActivityMainBinding
import ru.nsu.klochikhina.catbreeds.network.ApiClient

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        loadBreeds()
    }

    private fun loadBreeds() {
        lifecycleScope.launch {
            try {
                val breeds = withContext(Dispatchers.IO) {
                    val initialBreeds = ApiClient.api.getBreeds()
                    initialBreeds.map { breed ->
                        if (breed.image == null) {
                            val images = ApiClient.api.getImageForBreed(breed.id)
                            if (images.isNotEmpty()) {
                                breed.copy(image = images[0])
                            } else {
                                breed
                            }
                        } else {
                            breed
                        }
                    }
                }
                binding.recyclerView.adapter = BreedAdapter(breeds) { breed ->
                    val intent = Intent(this@MainActivity, BreedDetailsActivity::class.java)
                    intent.putExtra("breed", breed)
                    startActivity(intent)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
