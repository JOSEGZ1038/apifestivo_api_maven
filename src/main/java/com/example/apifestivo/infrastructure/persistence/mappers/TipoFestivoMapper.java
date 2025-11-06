package com.example.apifestivo.infrastructure.persistence.mappers;

import com.example.apifestivo.core.domain.entities.TipoFestivo;
import com.example.apifestivo.infrastructure.persistence.entities.TipoFestivoJpaEntity;


public class TipoFestivoMapper {

    
    public static TipoFestivo toDomain(TipoFestivoJpaEntity jpaEntity) {
        if (jpaEntity == null) {
            return null;
        }

        TipoFestivo tipoFestivo = new TipoFestivo();
        tipoFestivo.setId(jpaEntity.getId());
        tipoFestivo.setTipo(jpaEntity.getTipo());
        return tipoFestivo;
    }

    
    public static TipoFestivoJpaEntity toJpaEntity(TipoFestivo domainEntity) {
        if (domainEntity == null) {
            return null;
        }

        TipoFestivoJpaEntity jpaEntity = new TipoFestivoJpaEntity();
        jpaEntity.setId(domainEntity.getId());
        jpaEntity.setTipo(domainEntity.getTipo());
        return jpaEntity;
    }
}