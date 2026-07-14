package com.weather.weatherapp.controller;

import com.weather.weatherapp.service.WeatherService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@Controller
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/weather")
    public String getWeather(@RequestParam String city, Model model) {

        Map<String, Object> weatherData = weatherService.getWeather(city);

        Map<String, Object> main =
                (Map<String, Object>) weatherData.get("main");

        Map<String, Object> wind =
                (Map<String, Object>) weatherData.get("wind");

        List<Map<String, Object>> weather =
                (List<Map<String, Object>>) weatherData.get("weather");

        model.addAttribute("city", weatherData.get("name"));
        model.addAttribute("temperature", main.get("temp") + " °C");
        model.addAttribute("humidity", main.get("humidity") + " %");
        model.addAttribute("windSpeed", wind.get("speed") + " m/s");
        model.addAttribute("description",
                weather.get(0).get("description"));

        return "weather";
    }
}