
package com.example.panapet

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.panapet.data.AppDatabase
import com.example.panapet.data.Pet
import com.example.panapet.databinding.ActivityDetailBinding
import kotlinx.coroutines.launch

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private var pet: Pet? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.backButton.setOnClickListener {
            finish()
        }

        val petId = intent.getIntExtra("petId", -1)

        if (petId == -1) {
            finish()
            return
        }

        lifecycleScope.launch {
            val database = AppDatabase.getInstance(this@DetailActivity)
            pet = database.petDao().getPetById(petId)

            pet?.let {
                bind(it)
            } ?: finish()
        }
    }

    private fun bind(p: Pet) {

        binding.detailName.text = p.name
        binding.detailType.text = "${p.type} • ${p.city}"
        binding.detailAge.text = "${p.age} жас"
        binding.detailGender.text = p.gender

        binding.detailVaccinated.text =
            if (p.vaccinated) "Вакцина бар" else "Вакцина жоқ"

        binding.detailDescription.text = p.description
        binding.detailOwner.text = "Иесі: ${p.ownerName}"
        binding.detailPhone.text = "Телефон: ${p.phone}"
        binding.detailStatus.text = p.status

        // Жануардың суретін автоматты көрсету
        binding.detailImage.setImageResource(
            PetImage.getImage(p)
        )

        updateFavoriteIcon(p.isFavorite)

        binding.callButton.setOnClickListener {
            if (p.phone.isNotBlank()) {
                val intent = Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:${p.phone}")
                )
                startActivity(intent)
            }
        }

        binding.emailButton.setOnClickListener {
            if (p.email.isNotBlank()) {
                val intent = Intent(
                    Intent.ACTION_SENDTO,
                    Uri.parse("mailto:${p.email}")
                )
                startActivity(intent)
            }
        }

        binding.favoriteButton.setOnClickListener {
            lifecycleScope.launch {
                val newFavorite = !p.isFavorite

                AppDatabase.getInstance(this@DetailActivity)
                    .petDao()
                    .setFavorite(p.id, newFavorite)

                pet = p.copy(isFavorite = newFavorite)
                updateFavoriteIcon(newFavorite)
            }
        }
    }

    private fun updateFavoriteIcon(isFavorite: Boolean) {
        binding.favoriteButton.setImageResource(
            if (isFavorite) {
                android.R.drawable.btn_star_big_on
            } else {
                android.R.drawable.btn_star_big_off
            }
        )
    }
}
