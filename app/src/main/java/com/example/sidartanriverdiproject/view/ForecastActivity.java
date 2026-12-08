package com.example.sidartanriverdiproject.view;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.sidartanriverdiproject.R;
import com.example.sidartanriverdiproject.controller.WeatherController;
import com.example.sidartanriverdiproject.model.WeatherData;
import java.util.List;

public class ForecastActivity extends AppCompatActivity {

    @SuppressLint("SetTextI18n") // Clears the hardcoded warnings for dynamic text
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forecast);

        // Added 'final' to fix the inner-class access error
        final TextView weatherResultText = findViewById(R.id.weatherResultText);

        // Get the city name passed from MainActivity
        String cityName = getIntent().getStringExtra("CITY_NAME");

        if (cityName != null) {
            weatherResultText.setText("Loading live forecast for " + cityName + "...");

            // Call the Controller to fetch live API data
            WeatherController controller = new WeatherController();
            controller.getForecastData(cityName, new WeatherController.WeatherCallback() {
                @Override
                public void onSuccess(List<WeatherData> forecast) {
                    StringBuilder resultBuilder = new StringBuilder();
                    resultBuilder.append("Live Forecast for: ").append(cityName).append("\n\n");

                    // Append each hourly forecast to the screen
                    for (WeatherData data : forecast) {
                        resultBuilder.append(data.getDate())
                                .append("  ->  ")
                                .append(data.getTemperature())
                                .append("\n");
                    }

                    // Display the final structured result
                    weatherResultText.setText(resultBuilder.toString());
                }

                @Override
                public void onError(String errorMessage) {
                    // Display error message if the API call fails
                    weatherResultText.setText(errorMessage);
                }
            });
        }
    }
}