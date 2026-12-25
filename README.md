# Covid-19 Stats

[![CI](https://github.com/halilozel1903/Covid19Stats/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/Covid19Stats/actions/workflows/ci.yml)

An Android app with the Covid-19 numbers of every country: cases, deaths, recoveries, tests and population. Written in Kotlin with Jetpack Compose.

## Screenshots

| Countries | Search | Country |
| :---: | :---: | :---: |
| <img src="docs/screenshots/countries.png" width="220" alt="Countries"> | <img src="docs/screenshots/search.png" width="220" alt="Search"> | <img src="docs/screenshots/country.png" width="220" alt="Country"> |

## Features

- Every country with its flag, sorted by name, cases or deaths
- Search while you type
- A page for each country. What a country does not report is marked as such and not shown as zero

## Where the numbers come from

The app reads the open API of [disease.sh](https://disease.sh), which needs no key. Most countries have stopped reporting, so these are the last known totals and not the numbers of today.

## How it is built

| Part | What it does |
| --- | --- |
| [`CovidService`](app/src/main/java/com/halil/ozel/covid19stats/data/CovidService.kt) | The API with Retrofit and kotlinx.serialization |
| [`StatsViewModel`](app/src/main/java/com/halil/ozel/covid19stats/StatsViewModel.kt) | Joins the list, the search and the order in one `StateFlow` |
| [`CountriesScreen`](app/src/main/java/com/halil/ozel/covid19stats/CountriesScreen.kt), [`CountryScreen`](app/src/main/java/com/halil/ozel/covid19stats/CountryScreen.kt) | The two screens |

Coil loads the flags. The [tests](app/src/test/java/com/halil/ozel/covid19stats/CovidServiceTest.kt) run against a local web server, so they need no network.

## Run it

Open the project in a current Android Studio and run the `app` configuration, or build it from the command line with JDK 21:

```bash
git clone https://github.com/halilozel1903/Covid19Stats.git
cd Covid19Stats
./gradlew installDebug
```

## Support

If this project helped you, you can [buy me a coffee](https://www.buymeacoffee.com/halilozel1903).

## License

MIT, see [LICENSE](LICENSE).
