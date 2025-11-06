package com.example.apifestivo.infrastructure.persistence.mappers;

import com.example.apifestivo.core.domain.entities.Festivo;
import com.example.apifestivo.infrastructure.persistence.entities.FestivoJpaEntity;


public class FestivoMapper {

    
    public static Festivo toDomain(FestivoJpaEntity jpaEntity) {
        if (jpaEntity == null) {
            return null;
        }

        Festivo festivo = new Festivo();
        festivo.setId(jpaEntity.getId());
        festivo.setPais(PaisMapper.toDomain(jpaEntity.getPais()));
        festivo.setTipoFestivo(TipoFestivoMapper.toDomain(jpaEntity.getTipoFestivo()));
        festivo.setNombre(jpaEntity.getNombre());
        festivo.setDia(jpaEntity.getDia());
        festivo.setMes(jpaEntity.getMes());
        festivo.setDiasPascua(jpaEntity.getDiasPascua());
        return festivo;
    }

    
    public static FestivoJpaEntity toJpaEntity(Festivo domainEntity) {
        if (domainEntity == null) {
            return null;
        }

        FestivoJpaEntity jpaEntity = new FestivoJpaEntity();
        jpaEntity.setId(domainEntity.getId());
        jpaEntity.setPais(PaisMapper.toJpaEntity(domainEntity.getPais()));
        jpaEntity.setTipoFestivo(TipoFestivoMapper.toJpaEntity(domainEntity.getTipoFestivo()));
        jpaEntity.setNombre(domainEntity.getNombre());
        jpaEntity.setDia(domainEntity.getDia());
        jpaEntity.setMes(domainEntity.getMes());
        jpaEntity.setDiasPascua(domainEntity.getDiasPascua());
        return jpaEntity;
    }
}