package com.example.apifestivo.infrastructure.persistence.mappers;

import com.example.apifestivo.core.domain.entities.Pais;
import com.example.apifestivo.infrastructure.persistence.entities.PaisJpaEntity;


public class PaisMapper {

    
    public static Pais toDomain(PaisJpaEntity jpaEntity) {
        if (jpaEntity == null) {
            return null;
        }

        Pais pais = new Pais();
        pais.setId(jpaEntity.getId());
        pais.setNombre(jpaEntity.getNombre());
        return pais;
    }

    
    public static PaisJpaEntity toJpaEntity(Pais domainEntity) {
        if (domainEntity == null) {
            return null;
        }

        PaisJpaEntity jpaEntity = new PaisJpaEntity();
        jpaEntity.setId(domainEntity.getId());
        jpaEntity.setNombre(domainEntity.getNombre());
        return jpaEntity;
    }
}