package com.halil.ozel.covid19stats

import com.halil.ozel.covid19stats.data.Country
import com.halil.ozel.covid19stats.data.CovidService
import com.halil.ozel.covid19stats.data.Sort
import com.halil.ozel.covid19stats.data.search
import kotlinx.coroutines.runBlocking
import mockwebserver3.MockResponse
import mockwebserver3.MockWebServer
import org.junit.Assert.assertEquals
import org.junit.Test

class CovidServiceTest {
    @Test
    fun `reads the answer of the service, also with fields that are null or unknown`() = runBlocking {
        val server = MockWebServer()
        server.enqueue(
            MockResponse(
                body = """[{"country":"Spain","countryInfo":{"_id":724,"flag":"https://example.com/es.png"},
                    "cases":10,"deaths":2,"recovered":null,"tests":30,"continent":"Europe"}]""",
            ),
        )
        server.start()

        val countries = CovidService.create(server.url("/").toString()).countries()

        assertEquals("/countries", server.takeRequest().url.encodedPath)
        assertEquals(
            listOf(Country("Spain", Country.Info("https://example.com/es.png"), cases = 10, deaths = 2, tests = 30)),
            countries,
        )
        server.close()
    }

    @Test
    fun `searches and sorts the countries`() {
        val countries = listOf(Country("Spain", cases = 5), Country("Japan", cases = 9), Country("Italy", cases = 7))

        assertEquals(listOf("Italy", "Japan", "Spain"), countries.search("", Sort.Name).map(Country::country))
        assertEquals(listOf("Japan", "Italy", "Spain"), countries.search("", Sort.Cases).map(Country::country))
        assertEquals(listOf("Japan", "Spain"), countries.search(" PA", Sort.Name).map(Country::country))
    }
}
