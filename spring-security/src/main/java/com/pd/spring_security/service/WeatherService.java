package com.pd.spring_security.service;

import com.pd.spring_security.entity.Weather;
import com.pd.spring_security.repository.WeatherRepositry;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.ArrayList;
import java.util.List;

@Service
public class WeatherService {

    @Autowired
    private WeatherRepositry weatherRepositry;

    @Cacheable(value="weather",key="#city")
    public String getWeather(String city) {
        Optional<Weather> weather = weatherRepositry.findByCity(city);
        return weather.get().toString();
    }

    @CachePut(value="weather",key="#city")
    public String updateWeather(String city, String updatedWeather) {
        weatherRepositry.findByCity(city).ifPresent(weather ->{
            weather.setForcast(updatedWeather);
            weatherRepositry.save(weather);
        });
        return updatedWeather;
    }

    @Transactional
    @CacheEvict(value="weather",key="#city")
    public String deleteWeather(String city) {
        weatherRepositry.deleteByCity(city);
        return "Deleted";
    }
}
