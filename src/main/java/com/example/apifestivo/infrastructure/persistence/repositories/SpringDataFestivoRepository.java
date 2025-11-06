package com.example.apifestivo.infrastructure.persistence.repositories;

import com.example.apifestivo.infrastructure.persistence.entities.FestivoJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;


@Repository
public interface SpringDataFestivoRepository extends JpaRepository<FestivoJpaEntity, Integer> {
        List<FestivoJpaEntity> findByPaisId(Integer paisId);

        @Query("SELECT f FROM FestivoJpaEntity f WHERE f.pais.id = :paisId AND " +
                        "((f.tipoFestivo.id = 1 AND f.dia = :dia AND f.mes = :mes) OR " +
                        "(f.tipoFestivo.id IN (2,3,4)))")
        Optional<FestivoJpaEntity> findByPaisIdAndFecha(@Param("paisId") Integer paisId,
                        @Param("dia") int dia,
                        @Param("mes") int mes);
}