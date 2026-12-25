package com.halil.ozel.covid19stats

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.ListItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.getValue
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import com.halil.ozel.covid19stats.data.Country
import com.halil.ozel.covid19stats.data.Sort
import java.text.NumberFormat

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CountriesScreen(viewModel: StatsViewModel, onOpen: (Country) -> Unit) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val query by viewModel.query.collectAsStateWithLifecycle()
    val sort by viewModel.sort.collectAsStateWithLifecycle()

    Scaffold(topBar = { TopAppBar(title = { Text("Covid-19 Stats") }) }) { padding ->
        Column(Modifier.padding(padding).fillMaxSize()) {
            when (val current = state) {
                StatsState.Loading -> Centered { CircularProgressIndicator() }

                is StatsState.Failed -> Centered {
                    Text(current.message)
                    Button(onClick = viewModel::load) { Text("Try again") }
                }

                is StatsState.Loaded -> {
                    OutlinedTextField(
                        value = query,
                        onValueChange = viewModel::search,
                        label = { Text("Search for a country") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    )
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Sort.entries.forEach {
                            FilterChip(selected = it == sort, onClick = { viewModel.sortBy(it) }, label = { Text(it.label) })
                        }
                    }
                    CountryList(current.countries, sort, onOpen)
                }
            }
        }
    }
}

@Composable
private fun CountryList(countries: List<Country>, sort: Sort, onOpen: (Country) -> Unit) {
    // A new order or search starts at the top again.
    val list = key(sort, countries.size) { rememberLazyListState() }
    LazyColumn(Modifier.fillMaxSize(), state = list) {
        items(countries, key = Country::country) { country ->
            ListItem(
                supportingContent = {
                    Text("${formatCount(country.cases)} cases, ${formatCount(country.deaths)} deaths")
                },
                leadingContent = { Flag(country, Modifier.size(width = 60.dp, height = 40.dp)) },
                modifier = Modifier.clickable { onOpen(country) },
            ) {
                Text(country.country)
            }
        }
        if (countries.isEmpty()) {
            item { Text("No country has this name.", Modifier.padding(16.dp)) }
        }
    }
}

@Composable
internal fun Flag(country: Country, modifier: Modifier) {
    AsyncImage(
        model = country.countryInfo.flag,
        contentDescription = null,
        contentScale = ContentScale.Fit,
        modifier = modifier,
    )
}

@Composable
private fun Centered(content: @Composable () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) { content() }
}

internal fun formatCount(count: Long): String = NumberFormat.getIntegerInstance().format(count)
