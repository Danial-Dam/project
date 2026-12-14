
package com.example.panapet.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.panapet.PetImage
import com.example.panapet.data.Pet
import com.example.panapet.databinding.ItemPetBinding

class PetAdapter(private val onClick: (Pet) -> Unit) :
    ListAdapter<Pet, PetAdapter.VH>(Diff) {

    inner class VH(val b: ItemPetBinding) :
        RecyclerView.ViewHolder(b.root) {

        fun bind(pet: Pet) {
            b.petName.text = pet.name
            b.petInfo.text = "${pet.type} • ${pet.age} жас • ${pet.city}"
            b.petStatus.text = pet.status

            b.petImage.setImageResource(
                PetImage.getImage(pet)
            )

            b.root.setOnClickListener {
                onClick(pet)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(
            ItemPetBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(getItem(position))
    }

    object Diff : DiffUtil.ItemCallback<Pet>() {
        override fun areItemsTheSame(a: Pet, b: Pet) = a.id == b.id

        override fun areContentsTheSame(a: Pet, b: Pet) = a == b
    }
}
