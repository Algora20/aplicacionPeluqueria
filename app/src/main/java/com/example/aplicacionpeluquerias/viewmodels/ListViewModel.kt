package com.example.aplicacionpeluquerias.viewmodels

import kotlinx.coroutines.flow.MutableStateFlow
import androidx.lifecycle.ViewModel
import com.example.aplicacionpeluquerias.R
import com.example.aplicacionpeluquerias.recycler.Peluqueria
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ListViewModel : ViewModel() {

    private val listaOriginal = mutableListOf(
        Peluqueria(
            1,
            "Corte + Lavado + Peinado (18 €)",
            "Corte personalizado adaptado a tu estilo, lavado con masaje capilar relajante y peinado final.",
            R.drawable.corte_lavado_peinado,
            true
        ),
        Peluqueria(
            2,
            "Promoción Pack Corte y Barba (22 €)",
            "Oferta especial de lunes a jueves: corte de cabello completo más arreglo y perfilado de barba con toalla caliente.",
            R.drawable.promocion_corte_barba,
            true
        ),
        Peluqueria(
            3,
            "Mechas Balayage + Matiz (65 €)",
            "Técnica de aclarado natural sin efecto raíz, incluye tratamiento protector de fibra capilar y secado.",
            R.drawable.mechas_balayage_matiz,
            false
        ),
        Peluqueria(
            4,
            "Tratamiento Keratina Orgánica (55 €)",
            "Alisado progresivo libre de formol que elimina el encrespamiento y aporta brillo intenso durante 3 meses.",
            R.drawable.tratamiento_keratina_organica,
            false
        ),
        Peluqueria(
            5,
            "Tinte Completo + Hidratación (35 €)",
            "Coloración sin amoníaco de larga duración con mascarilla nutritiva de argán incluida.",
            R.drawable.tinte_hidratacion,
            false
        )
    )

    private var currentQuery: String = ""
    private var isAscending: Boolean = true

    private val _peluquerias = MutableStateFlow<List<Peluqueria>>(emptyList())
    val peluquerias: StateFlow<List<Peluqueria>> = _peluquerias.asStateFlow()

    private val _favoritas = MutableStateFlow<List<Peluqueria>>(emptyList())
    val favoritas: StateFlow<List<Peluqueria>> = _favoritas.asStateFlow()

    init {
        actualizarListas()
    }

    fun setSearchText(query: String) {
        currentQuery = query
        actualizarListas()
    }

    fun toggleSortOrder() {
        isAscending = !isAscending
        actualizarListas()
    }

    fun onFavChanged(peluqueria: Peluqueria) {
        val index = listaOriginal.indexOfFirst { it.id == peluqueria.id }
        if (index != -1) {
            listaOriginal[index] = listaOriginal[index].copy(fav = !listaOriginal[index].fav)
            actualizarListas()
        }
    }

    private fun actualizarListas() {
        val filtradas = if (currentQuery.isBlank()) {
            listaOriginal.toList()
        } else {
            listaOriginal.filter {
                it.nombre.contains(currentQuery, ignoreCase = true)
            }
        }

        val ordenadas = if (isAscending) {
            filtradas.sortedBy { it.nombre.lowercase() }
        } else {
            filtradas.sortedByDescending { it.nombre.lowercase() }
        }

        _peluquerias.value = ordenadas
        _favoritas.value = ordenadas.filter { it.fav }
    }
}