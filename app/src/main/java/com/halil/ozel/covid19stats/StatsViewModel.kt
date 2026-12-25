package com.halil.ozel.covid19stats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.halil.ozel.covid19stats.data.Country
import com.halil.ozel.covid19stats.data.CovidService
import com.halil.ozel.covid19stats.data.Sort
import com.halil.ozel.covid19stats.data.search
import java.io.IOException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import retrofit2.HttpException

sealed interface StatsState {
    data object Loading : StatsState
    data class Failed(val message: String) : StatsState
    data class Loaded(val countries: List<Country>) : StatsState
}

class StatsViewModel(private val service: CovidService = CovidService.create()) : ViewModel() {
    private val loaded = MutableStateFlow<StatsState>(StatsState.Loading)
    private val _query = MutableStateFlow("")
    private val _sort = MutableStateFlow(Sort.Name)
    val query = _query.asStateFlow()
    val sort = _sort.asStateFlow()

    /** What is on the screen: the countries that match the search, in the chosen order. */
    val state: StateFlow<StatsState> = combine(loaded, _query, _sort) { state, query, sort ->
        if (state is StatsState.Loaded) StatsState.Loaded(state.countries.search(query, sort)) else state
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), StatsState.Loading)

    init {
        load()
    }

    fun load() {
        loaded.value = StatsState.Loading
        viewModelScope.launch {
            loaded.value = try {
                StatsState.Loaded(service.countries())
            } catch (_: IOException) {
                StatsState.Failed("No connection. Check the internet and try again.")
            } catch (error: HttpException) {
                StatsState.Failed("The service answered with error ${error.code()}.")
            }
        }
    }

    fun search(text: String) {
        _query.value = text
    }

    fun sortBy(sort: Sort) {
        _sort.value = sort
    }
}
