# Weather Forecast App (Android)

A native Android app that shows a live hourly temperature forecast for a city the user enters.

## Features
- Enter a city name and see the forecast for the next 5 hours
- Live data from the free [Open-Meteo](https://open-meteo.com/) REST API
- Input validation (empty city) and error messages when the request fails

## How it works
- **MVC structure:** `model/WeatherData`, `view/MainActivity` + `view/ForecastActivity`, `controller/WeatherController`
- The network request runs on a background thread (`ExecutorService`) and the result is posted back to the UI thread, so the app stays responsive
- The JSON response is parsed with `org.json`
- Unit tests with JUnit (`WeatherDataTest`)

## Tech
Java · Android Studio · Gradle (Kotlin DSL) · AndroidX AppCompat · Material Components · minSdk 24

## Run it
1. Clone the repository and open the folder in Android Studio
2. Let Gradle sync
3. Run on an emulator or a phone (needs internet)

Author: Sidar Tanrıverdi
