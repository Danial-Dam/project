
package com.example.panapet

import com.example.panapet.data.Pet

object PetImage {

    fun getImage(pet: Pet): Int {

        val type = pet.type.lowercase().trim()

        return when {
            type.contains("ит") ||
                    type.contains("собак") ||
                    type.contains("dog") ||
                    type.contains("күшік") ->
                R.drawable.dog

            type.contains("мысық") ||
                    type.contains("кот") ||
                    type.contains("cat") ||
                    type.contains("марғау") ->
                R.drawable.cat

            type.contains("қоян") ||
                    type.contains("кролик") ||
                    type.contains("rabbit") ->
                R.drawable.rabbit

            type.contains("хомяк") ||
                    type.contains("атжалман") ||
                    type.contains("hamster") ->
                R.drawable.hamster

            type.contains("құс") ||
                    type.contains("птиц") ||
                    type.contains("bird") ->
                R.drawable.bird

            else -> R.drawable.dog
        }
    }
}
