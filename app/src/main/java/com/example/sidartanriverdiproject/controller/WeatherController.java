package com.example.sidartanriverdiproject.controller;
import android.os.Handler;
import android.os.Looper;
import com.example.sidartanriverdiproject.model.WeatherData;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class WeatherController {

    public interface WeatherCallback {
        void onSuccess(List<WeatherData> forecast);
        void onError(String errorMessage);
    }

    public void getForecastData(String cityName, WeatherCallback callback) {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            try {
                // Default coordinates: Warsaw
                String lat = "52.2298";
                String lon = "21.0118";

                // Dynamically change coordinates based on the entered city name
                switch (cityName.toLowerCase().trim()) {
                    case "kocaeli":
                        lat = "40.7654";
                        lon = "29.9408";
                        break;
                    case "poznan":
                        lat = "52.4064";
                        lon = "16.9252";
                        break;
                    case "istanbul":
                        lat = "41.0082";
                        lon = "28.9784";
                        break;
                    case "ankara":
                        lat = "39.9208";
                        lon = "32.8541";
                        break;
                    case "warsaw":
                        lat = "52.2298";
                        lon = "21.0118";
                        break;
                }

                // Build the Open-Meteo API request with dynamic coordinates
                String urlString = "https://api.open-meteo.com/v1/forecast?latitude=" + lat + "&longitude=" + lon + "&hourly=temperature_2m";
                URL url = new URL(urlString);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");

                // Read data from the API response
                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder result = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    result.append(line);
                }
                reader.close();

                // Parse the JSON data
                JSONObject jsonObject = new JSONObject(result.toString());
                JSONObject hourly = jsonObject.getJSONObject("hourly");
                JSONArray times = hourly.getJSONArray("time");
                JSONArray temps = hourly.getJSONArray("temperature_2m");

                List<WeatherData> forecastList = new ArrayList<>();

                // Extract the forecast for the next 5 hours
                for (int i = 0; i < 5; i++) {
                    String time = times.getString(i).replace("T", " ");
                    String temp = temps.getDouble(i) + " °C";
                    forecastList.add(new WeatherData(time, temp));
                }

                handler.post(() -> callback.onSuccess(forecastList));

            } catch (Exception e) {
                handler.post(() -> callback.onError("Error fetching data: " + e.getMessage()));
            }
        });
    }
}