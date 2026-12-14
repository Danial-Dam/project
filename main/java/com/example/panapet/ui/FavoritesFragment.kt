package com.example.panapet.ui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.panapet.DetailActivity
import com.example.panapet.data.AppDatabase
import com.example.panapet.databinding.FragmentFavoritesBinding
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class FavoritesFragment : Fragment() {

    private var _b: FragmentFavoritesBinding? = null
    private val b get() = _b!!

    private lateinit var adapter: PetAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _b = FragmentFavoritesBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        adapter = PetAdapter { pet ->
            val intent = Intent(requireContext(), DetailActivity::class.java)
            intent.putExtra("petId", pet.id)
            startActivity(intent)
        }

        b.favoritesRecycler.layoutManager =
            LinearLayoutManager(requireContext())

        b.favoritesRecycler.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            AppDatabase.getInstance(requireContext())
                .petDao()
                .getFavorites()
                .collect { pets ->

                    adapter.submitList(pets)

                    if (pets.isEmpty()) {
                        b.emptyFavorites.visibility = View.VISIBLE
                        b.favoritesRecycler.visibility = View.GONE
                    } else {
                        b.emptyFavorites.visibility = View.GONE
                        b.favoritesRecycler.visibility = View.VISIBLE
                    }
                }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}
