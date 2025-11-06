package com.example.apifestivo.core.domain.repositories;

import com.example.apifestivo.core.domain.entities.Pais;
import java.util.List;
import java.util.Optional;


public interface PaisRepository {
    List<Pais> findAll();

    Optional<Pais> findById(Integer id);

    Optional<Pais> findByNombre(String nombre);

    Pais save(Pais pais);

    void deleteById(Integer id);

    boolean existsById(Integer id);
}