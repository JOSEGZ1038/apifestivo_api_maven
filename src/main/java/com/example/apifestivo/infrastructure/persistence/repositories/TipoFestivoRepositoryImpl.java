package com.example.apifestivo.infrastructure.persistence.repositories;

import com.example.apifestivo.core.domain.entities.TipoFestivo;
import com.example.apifestivo.core.domain.repositories.TipoFestivoRepository;
import com.example.apifestivo.infrastructure.persistence.entities.TipoFestivoJpaEntity;
import com.example.apifestivo.infrastructure.persistence.mappers.TipoFestivoMapper;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Repository
public class TipoFestivoRepositoryImpl implements TipoFestivoRepository {

    private final SpringDataTipoFestivoRepository springDataRepository;

    public TipoFestivoRepositoryImpl(SpringDataTipoFestivoRepository springDataRepository) {
        this.springDataRepository = springDataRepository;
    }

    @Override
    public List<TipoFestivo> findAll() {
        return springDataRepository.findAll()
                .stream()
                .map(TipoFestivoMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<TipoFestivo> findById(Integer id) {
        return springDataRepository.findById(id)
                .map(TipoFestivoMapper::toDomain);
    }

    @Override
    public Optional<TipoFestivo> findByTipo(String tipo) {
        return springDataRepository.findByTipo(tipo)
                .map(TipoFestivoMapper::toDomain);
    }

    @Override
    public TipoFestivo save(TipoFestivo tipoFestivo) {
        TipoFestivoJpaEntity jpaEntity = TipoFestivoMapper.toJpaEntity(tipoFestivo);
        TipoFestivoJpaEntity savedEntity = springDataRepository.save(jpaEntity);
        return TipoFestivoMapper.toDomain(savedEntity);
    }

    @Override
    public void deleteById(Integer id) {
        springDataRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Integer id) {
        return springDataRepository.existsById(id);
    }
}