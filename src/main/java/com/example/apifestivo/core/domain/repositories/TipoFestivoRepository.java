package com.example.apifestivo.core.domain.repositories;

import com.example.apifestivo.core.domain.entities.TipoFestivo;
import java.util.List;
import java.util.Optional;


public interface TipoFestivoRepository {
    List<TipoFestivo> findAll();

    Optional<TipoFestivo> findById(Integer id);

    Optional<TipoFestivo> findByTipo(String tipo);

    TipoFestivo save(TipoFestivo tipoFestivo);

    void deleteById(Integer id);

    boolean existsById(Integer id);
}