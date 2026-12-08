package com.example.sidartanriverdiproject;
import org.junit.Test;
import static org.junit.Assert.*;
import com.example.sidartanriverdiproject.model.WeatherData;

public class WeatherDataTest {

    @Test
    public void testWeatherDataCreationAndGetters() {
        // 1. Arrange: Prepare the mock data for testing
        String expectedDate = "2026-09-12 14:00";
        String expectedTemp = "15.5 °C";

        // 2. Act: Create a new WeatherData object with the mock data
        WeatherData weatherData = new WeatherData(expectedDate, expectedTemp);

        // 3. Assert: Verify that the getters return the exact same data we put in
        assertEquals("The retrieved date must match the expected input", expectedDate, weatherData.getDate());
        assertEquals("The retrieved temperature must match the expected input", expectedTemp, weatherData.getTemperature());
    }
}