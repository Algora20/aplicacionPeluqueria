package com.example.aplicacionpeluquerias.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aplicacionpeluquerias.databinding.FragmentFavBinding
import com.example.aplicacionpeluquerias.recycler.PeluqueriaAdapter
import com.example.aplicacionpeluquerias.viewmodels.ListViewModel
import kotlinx.coroutines.launch

class FavFragment : Fragment() {

    private var _binding: FragmentFavBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ListViewModel by activityViewModels()
    private lateinit var adapter: PeluqueriaAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = PeluqueriaAdapter(emptyList()) { peluqueria ->
            viewModel.onFavChanged(peluqueria)
        }

        binding.rvFavoritas.layoutManager = LinearLayoutManager(requireContext())
        binding.rvFavoritas.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.favoritas.collect { listaFavs ->
                    adapter.items = listaFavs
                    adapter.notifyDataSetChanged()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}