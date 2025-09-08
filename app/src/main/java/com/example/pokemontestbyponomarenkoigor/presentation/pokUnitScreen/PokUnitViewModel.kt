package com.example.pokemontestbyponomarenkoigor.presentation.pokUnitScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokemontestbyponomarenkoigor.domain.main.PokInteractor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PokUnitViewModel(
    private val pokInteractor: PokInteractor
) : ViewModel() {

    private val _state = MutableStateFlow(PokUnitState())
    val state: StateFlow<PokUnitState> = _state.asStateFlow()


    fun loadPok(pokId: Int) {
        viewModelScope.launch {
            val pok = pokInteractor.getPokById(pokId)
            _state.value = PokUnitState(
                image = pok.image,
                id = pok.id,
                name = pok.name,
                hp = pok.hp,
                attack = pok.attack,
                defence = pok.defence,
                type = pok.type
            )
        }
    }
}