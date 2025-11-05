package com.noctis.sky.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@RestController
public class ApodController {

    @Value("${nasa.api.key}")
    private String apiKey;

    private static final String APOD_URL = "https://api.nasa.gov/planetary/apod";

    @GetMapping("/apod")
    public Map<String, Object> getApod() {
        String url = APOD_URL + "?api_key=" + apiKey;
        RestTemplate restTemplate = new RestTemplate();
        return restTemplate.getForObject(url, Map.class);
    }
}
