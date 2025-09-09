package com.pd.spring_security.Controller;

import com.pd.spring_security.entity.Weather;
import com.pd.spring_security.repository.WeatherRepositry;
import com.pd.spring_security.service.CacheInspectionService;
import com.pd.spring_security.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    @Autowired
    private WeatherService weatherService;

    @Autowired
    private CacheInspectionService cacheInspectionService;

    @Autowired
    private WeatherRepositry weatherRepositry;

    @GetMapping
    public String getWeather(@RequestParam("city") String city) {
        String result = weatherService.getWeather(city);
        return result;
    }
    @GetMapping("/getCacheData")
    public void getCacheData() {
        cacheInspectionService.printCacheContents("weather");
    }
    @PostMapping
    public Weather addWeather(@RequestBody Weather weather) {
        return  weatherRepositry.save(weather);
    }

    @GetMapping("/all")
    public List<Weather> getAllWeather() {
        return weatherRepositry.findAll();
    }
    @PutMapping("/{city}")
    public String updateWeather(@PathVariable String city,@RequestParam String updatedWeather) {
        return weatherService.updateWeather(city,updatedWeather);
    }
    @DeleteMapping("/{city}")
    public String deleteWeather(@PathVariable String city) {
        weatherService.deleteWeather(city);
        return "Weather deleted for "+city+"also deleted from cache.";
    }
    @GetMapping("/health")
    public String getHealth() {
        return "Healthy";
    }
}
