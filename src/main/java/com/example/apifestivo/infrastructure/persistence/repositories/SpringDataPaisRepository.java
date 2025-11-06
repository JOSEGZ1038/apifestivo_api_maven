package com.example.apifestivo.infrastructure.persistence.repositories;

import com.example.apifestivo.infrastructure.persistence.entities.PaisJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;


@Repository
public interface SpringDataPaisRepository extends JpaRepository<PaisJpaEntity, Integer> {
    Optional<PaisJpaEntity> findByNombre(String nombre);
}