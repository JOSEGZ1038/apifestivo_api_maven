package com.example.apifestivo.core.domain.repositories;

import com.example.apifestivo.core.domain.entities.Festivo;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


public interface FestivoRepository {
    List<Festivo> findAll();

    Optional<Festivo> findById(Integer id);

    List<Festivo> findByPaisId(Integer paisId);

    Optional<Festivo> findByPaisIdAndFecha(Integer paisId, LocalDate fecha, int year);

    Festivo save(Festivo festivo);

    void deleteById(Integer id);

    boolean existsById(Integer id);
}