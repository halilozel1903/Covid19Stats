package com.halil.ozel.covid19stats.data

import kotlinx.serialization.Serializable

/** The totals of one country. */
@Serializable
data class Country(
    val country: String,
    val countryInfo: Info = Info(),
    val cases: Long = 0,
    val deaths: Long = 0,
    val recovered: Long = 0,
    val tests: Long = 0,
    val population: Long = 0,
) {
    @Serializable
    data class Info(val flag: String? = null)
}

/** The countries with the text in their name, in the order of [sort]. */
fun List<Country>.search(text: String, sort: Sort): List<Country> =
    filter { it.country.contains(text.trim(), ignoreCase = true) }.sortedWith(sort.comparator)

enum class Sort(val label: String, val comparator: Comparator<Country>) {
    Name("Name", compareBy(Country::country)),
    Cases("Cases", compareByDescending(Country::cases)),
    Deaths("Deaths", compareByDescending(Country::deaths)),
}
