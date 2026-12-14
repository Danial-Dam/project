
package com.example.panapet.ui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.panapet.DetailActivity
import com.example.panapet.SosActivity
import com.example.panapet.R
import com.example.panapet.data.AppDatabase
import com.example.panapet.data.PetDao
import com.example.panapet.databinding.FragmentHomeBinding
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: PetAdapter
    private lateinit var dao: PetDao

    private val searchQuery = MutableStateFlow("")
    private val selectedCategory = MutableStateFlow("all")

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        dao = AppDatabase.getInstance(requireContext()).petDao()

        adapter = PetAdapter { pet ->
            val intent = Intent(requireContext(), DetailActivity::class.java)
            intent.putExtra("petId", pet.id)
            startActivity(intent)
        }

        binding.recyclerPets.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerPets.adapter = adapter

        setupSearch()
        setupCategories()
        setupSos()
        setupPetList()
    }

    private fun setupSearch() {
        binding.searchInput.addTextChangedListener { text ->
            searchQuery.value = text?.toString()?.trim().orEmpty()
        }
    }

    private fun setupCategories() {

        binding.categoryAll.setOnClickListener {
            selectedCategory.value = "all"
            updateCategoryStyles()
        }

        binding.categoryDogs.setOnClickListener {
            selectedCategory.value = "dogs"
            updateCategoryStyles()
        }

        binding.categoryCats.setOnClickListener {
            selectedCategory.value = "cats"
            updateCategoryStyles()
        }

        binding.seeAllText.setOnClickListener {
            selectedCategory.value = "all"
            searchQuery.value = ""
            binding.searchInput.text?.clear()
            updateCategoryStyles()
        }

        updateCategoryStyles()
    }

    private fun updateCategoryStyles() {

        val selected = selectedCategory.value

        val categories = listOf(
            binding.categoryAll to "all",
            binding.categoryDogs to "dogs",
            binding.categoryCats to "cats"
        )

        categories.forEach { (textView, category) ->

            if (selected == category) {
                textView.setBackgroundResource(R.drawable.bg_category_selected)
                textView.setTextColor(
                    ContextCompat.getColor(requireContext(), android.R.color.white)
                )
            } else {
                textView.setBackgroundResource(R.drawable.bg_category)
                textView.setTextColor(
                    ContextCompat.getColor(requireContext(), R.color.text_dark)
                )
            }
        }
    }

    private fun setupSos() {
        binding.sosButton.setOnClickListener {
            startActivity(Intent(requireContext(), SosActivity::class.java))
        }
    }

    private fun setupPetList() {

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {

                combine(
                    dao.getAllPets(),
                    searchQuery,
                    selectedCategory
                ) { pets, query, category ->

                    pets.filter { pet ->

                        val matchesSearch =
                            query.isBlank() ||
                                    pet.name.contains(query, ignoreCase = true) ||
                                    pet.type.contains(query, ignoreCase = true) ||
                                    pet.city.contains(query, ignoreCase = true)

                        val type = pet.type.lowercase()

                        val matchesCategory = when (category) {
                            "dogs" -> type.contains("ит") ||
                                    type.contains("dog")

                            "cats" -> type.contains("мысық") ||
                                    type.contains("мыш") ||
                                    type.contains("cat")

                            else -> true
                        }

                        matchesSearch && matchesCategory
                    }

                }.collect { filteredPets ->
                    adapter.submitList(filteredPets)
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
