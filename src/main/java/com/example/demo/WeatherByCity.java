package com.example.demo;
import org.springframework.web.client.RestTemplate;


public class WeatherByCity {
    private static final String GEO_API = "http://api.openweathermap.org/geo/1.0/direct?q=%s&limit=1&appid=%s";
    private static final String WEATHER_API = "https://api.openweathermap.org/data/2.5/weather?lat=%s&lon=%s&units=metric&appid=%s";
    private static final String API_KEY = "5a7876a58dcdee34f7cfd242e8126b33";

    public String getWeather(String city) {
        try {
            RestTemplate restTemplate = new RestTemplate();

            String geoUrl = String.format(GEO_API, city, API_KEY);
            GeocodeResponse[] geoResponse = restTemplate.getForObject(geoUrl, GeocodeResponse[].class);

            if (geoResponse == null || geoResponse.length == 0) {
                return "Ciudad no encontrada.";
            }

            double lat = geoResponse[0].lat;
            double lon = geoResponse[0].lon;

            String weatherUrl = String.format(WEATHER_API, lat, lon, API_KEY);
            return restTemplate.getForObject(weatherUrl, String.class);

        } catch (Exception e) {
            return "Error al obtener datos: " + e.getMessage();
        }
    }

    private static class GeocodeResponse {
        public double lat;
        public double lon;
    }
}