package com.example.apifestivo.core.application.services;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.example.apifestivo.core.domain.entities.Festivo;
import com.example.apifestivo.core.domain.entities.Pais;
import com.example.apifestivo.core.domain.repositories.FestivoRepository;
import com.example.apifestivo.core.domain.repositories.PaisRepository;

public class FestivoService {

    private final FestivoRepository festivoRepository;
    private final PaisRepository paisRepository;

    public FestivoService(FestivoRepository festivoRepository, PaisRepository paisRepository) {
        this.festivoRepository = festivoRepository;
        this.paisRepository = paisRepository;
    }

    public boolean esFestivo(LocalDate fecha, Integer paisId) {
        if (fecha == null || paisId == null) {
            throw new IllegalArgumentException("La fecha y el ID del país no pueden ser nulos");
        }

        Optional<Pais> pais = paisRepository.findById(paisId);
        if (pais.isEmpty()) {
            throw new IllegalArgumentException("No se encontró el país con ID: " + paisId);
        }

        List<Festivo> festivos = festivoRepository.findByPaisId(paisId);

        return festivos.stream()
                .anyMatch(festivo -> festivo.esFestivo(fecha, fecha.getYear()));
    }

    public List<Festivo> obtenerFestivosPorPaisYAnio(Integer paisId, int anio) {
        if (paisId == null) {
            throw new IllegalArgumentException("El ID del país no puede ser nulo");
        }

        Optional<Pais> pais = paisRepository.findById(paisId);
        if (pais.isEmpty()) {
            throw new IllegalArgumentException("No se encontró el país con ID: " + paisId);
        }

        return festivoRepository.findByPaisId(paisId);
    }

}