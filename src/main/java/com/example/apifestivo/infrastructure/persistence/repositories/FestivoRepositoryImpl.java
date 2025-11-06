package com.example.apifestivo.infrastructure.persistence.repositories;

import com.example.apifestivo.core.domain.entities.Festivo;
import com.example.apifestivo.core.domain.repositories.FestivoRepository;
import com.example.apifestivo.infrastructure.persistence.entities.FestivoJpaEntity;
import com.example.apifestivo.infrastructure.persistence.mappers.FestivoMapper;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class FestivoRepositoryImpl implements FestivoRepository {

    private final SpringDataFestivoRepository springDataRepository;

    public FestivoRepositoryImpl(SpringDataFestivoRepository springDataRepository) {
        this.springDataRepository = springDataRepository;
    }

    @Override
    public List<Festivo> findAll() {
        return springDataRepository.findAll()
                .stream()
                .map(FestivoMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Festivo> findById(Integer id) {
        return springDataRepository.findById(id)
                .map(FestivoMapper::toDomain);
    }

    @Override
    public List<Festivo> findByPaisId(Integer paisId) {
        return springDataRepository.findByPaisId(paisId)
                .stream()
                .map(FestivoMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Festivo> findByPaisIdAndFecha(Integer paisId, LocalDate fecha, int year) {
        return springDataRepository.findByPaisIdAndFecha(paisId, fecha.getDayOfMonth(), fecha.getMonthValue())
                .map(FestivoMapper::toDomain);
    }

    @Override
    public Festivo save(Festivo festivo) {
        FestivoJpaEntity jpaEntity = FestivoMapper.toJpaEntity(festivo);
        FestivoJpaEntity savedEntity = springDataRepository.save(jpaEntity);
        return FestivoMapper.toDomain(savedEntity);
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