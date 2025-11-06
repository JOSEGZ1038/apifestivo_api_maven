package com.example.apifestivo.infrastructure.persistence.repositories;

import com.example.apifestivo.infrastructure.persistence.entities.TipoFestivoJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;


@Repository
public interface SpringDataTipoFestivoRepository extends JpaRepository<TipoFestivoJpaEntity, Integer> {
    Optional<TipoFestivoJpaEntity> findByTipo(String tipo);
}