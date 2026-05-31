package com.example.weather;

import com.example.weather.client.WeatherServiceClient;
import com.example.weather.model.WeatherResponse;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@ApplicationScoped
public class ActivityService {

    @RestClient
    WeatherServiceClient weatherClient;

    /**
     * Recommends an activity using current weather data for the requested location.
     *
     * @param lat latitude
     * @param lon longitude
     * @return activity recommendation string
     */
    public String getRecommendation(double lat, double lon) {
        WeatherResponse response = weatherClient.getCurrentWeather(lat, lon, true);
        if (response == null || response.currentWeather() == null) {
            return "Weather data unavailable";
        }

        double temperature = response.currentWeather().temperature();
        int weatherCode = response.currentWeather().weatherCode();
        String recommendation = recommendFor(temperature, weatherCode);

        return applyAnomalyLogic(temperature, weatherCode, recommendation);
    }

    /**
     * Applies the assignment's anomaly scoring rule to the recommendation text.
     */
    public String applyAnomalyLogic(double temp, int weatherCode, String recommendation) {
        String safeRecommendation = recommendation == null ? "" : recommendation;
        int score = (int) ((temp * 0.8) + (weatherCode * 0.2));
        if ((weatherCode & 1) == 1) {
            score = score ^ 0x0F;
        }

        if (isTwinPrime(score)) {
            return new StringBuilder(safeRecommendation).reverse().toString();
        }

        return safeRecommendation;
    }

    private String recommendFor(double temperature, int weatherCode) {
        if (weatherCode >= 51) {
            return "Stay home and read a book";
        }
        if (temperature > 25 && weatherCode == 0) {
            return "Go to the beach";
        }
        if (temperature >= 15 && temperature <= 25 && (weatherCode == 0 || weatherCode == 1)) {
            return "Go for a hike";
        }
        if (temperature < 15) {
            return "Visit a museum";
        }

        return "Check local conditions before choosing an activity";
    }

    private boolean isTwinPrime(int number) {
        return isPrime(number) && (isPrime(number - 2) || isPrime(number + 2));
    }

    private boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        if (number == 2) {
            return true;
        }
        if (number % 2 == 0) {
            return false;
        }

        for (int divisor = 3; divisor <= number / divisor; divisor += 2) {
            if (number % divisor == 0) {
                return false;
            }
        }
        return true;
    }
}
