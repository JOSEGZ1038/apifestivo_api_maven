package com.example.apifestivo.infrastructure.persistence.repositories;

import com.example.apifestivo.core.domain.entities.Pais;
import com.example.apifestivo.core.domain.repositories.PaisRepository;
import com.example.apifestivo.infrastructure.persistence.entities.PaisJpaEntity;
import com.example.apifestivo.infrastructure.persistence.mappers.PaisMapper;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class PaisRepositoryImpl implements PaisRepository {

    private final SpringDataPaisRepository springDataRepository;

    public PaisRepositoryImpl(SpringDataPaisRepository springDataRepository) {
        this.springDataRepository = springDataRepository;
    }

    @Override
    public List<Pais> findAll() {
        return springDataRepository.findAll()
                .stream()
                .map(PaisMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Pais> findById(Integer id) {
        return springDataRepository.findById(id)
                .map(PaisMapper::toDomain);
    }

    @Override
    public Optional<Pais> findByNombre(String nombre) {
        return springDataRepository.findByNombre(nombre)
                .map(PaisMapper::toDomain);
    }

    @Override
    public Pais save(Pais pais) {
        PaisJpaEntity jpaEntity = PaisMapper.toJpaEntity(pais);
        PaisJpaEntity savedEntity = springDataRepository.save(jpaEntity);
        return PaisMapper.toDomain(savedEntity);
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