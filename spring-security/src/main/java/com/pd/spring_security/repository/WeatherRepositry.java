package com.pd.spring_security.repository;

import java.util.Optional;
import com.pd.spring_security.entity.Weather;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WeatherRepositry extends JpaRepository<Weather, Long>{
    Optional<Weather> findByCity(String city);

    void deleteByCity(String city);
}
