package com.example.apifestivo.infrastructure.config;

import com.example.apifestivo.core.application.services.FestivoService;
import com.example.apifestivo.core.domain.repositories.FestivoRepository;
import com.example.apifestivo.core.domain.repositories.PaisRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    public FestivoService festivoService(FestivoRepository festivoRepository, PaisRepository paisRepository) {
        return new FestivoService(festivoRepository, paisRepository);
    }
}