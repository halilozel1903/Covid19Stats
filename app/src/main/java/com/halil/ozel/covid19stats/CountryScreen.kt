package com.halil.ozel.covid19stats

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.halil.ozel.covid19stats.data.Country

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CountryScreen(country: Country, onClose: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(country.country) },
                actions = { TextButton(onClick = onClose) { Text("All countries") } },
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Flag(country, Modifier.fillMaxWidth().height(140.dp))
            Figure(R.drawable.totalcases, "Cases", country.cases)
            Figure(R.drawable.totaldeath, "Deaths", country.deaths)
            Figure(R.drawable.liferecovered, "Recovered", country.recovered)
            Figure(R.drawable.test, "Tests", country.tests)
            Figure(R.drawable.cases, "Population", country.population)
            Text(
                text = "The service no longer gets new numbers, so these are the last known totals.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

/** One number. The service sends 0 for what a country does not report. */
@Composable
private fun Figure(@DrawableRes icon: Int, label: String, count: Long) {
    Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
        Image(painterResource(icon), contentDescription = null, modifier = Modifier.size(48.dp))
        Column {
            Text(label, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(if (count > 0) formatCount(count) else "Not reported", style = MaterialTheme.typography.titleLarge)
        }
    }
}
