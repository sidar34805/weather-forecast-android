package com.example.sidartanriverdiproject.model;
public class WeatherData {
    private String date;
    private String temperature;

    public WeatherData(String date, String temperature) {
        this.date = date;
        this.temperature = temperature;
    }

    public String getDate() {
        return date;
    }

    public String getTemperature() {
        return temperature;
    }
}