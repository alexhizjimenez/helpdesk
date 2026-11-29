package com.alexhiz.hexagonal.helpdesk.sla.infrastructure.adapter.out.persistence;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import com.alexhiz.hexagonal.helpdesk.sla.domain.exception.SlaNotFoundException;
import com.alexhiz.hexagonal.helpdesk.sla.domain.model.SlaPriotity;
import org.springframework.stereotype.Repository;

import com.alexhiz.hexagonal.helpdesk.sla.application.port.out.SlaRepositoryPort;
import com.alexhiz.hexagonal.helpdesk.sla.domain.model.Sla;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class SlaPersistenceAdapter implements SlaRepositoryPort {
    private final SlaRepository slaRepository;
    private final SlaPersistenceMapper slaPersistenceMapper;

    @Override
    public Sla save(Sla sla) {
        return slaPersistenceMapper.toDomain(slaRepository.save(slaPersistenceMapper.toEntity(sla)));
    }

    @Override
    public void delete(UUID id) {
        SlaEntity sla = slaRepository.findByPublicId(id).orElseThrow(()-> new SlaNotFoundException(id));
        sla.setDeletedAt(LocalDateTime.now());
        sla.setActive(false);
        slaRepository.saveAndFlush(sla);
    }

    @Override
    public Optional<Sla> getByPublicId(UUID id) {
        return slaRepository.findByPublicId(id).map(slaPersistenceMapper::toDomain);
    }

    @Override
    public List<Sla> findAll() {
        return slaRepository.findAll().stream().map(slaPersistenceMapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public boolean existsByPublicId(UUID id) {
        return slaRepository.existsByPublicId(id);
    }

    @Override
    public boolean existsByName(String name) {
        return slaRepository.existsByName(name);
    }

    @Override
    public boolean existsByNameAndPublicIdNot(String name, UUID id) {
        return slaRepository.existsByNameAndPublicIdNot(name, id);
    }

    @Override
    public Optional<Sla> getByPriority(SlaPriotity priotity) {
        return slaRepository.findByPriority(priotity).map(slaPersistenceMapper::toDomain);
    }

    @Override
    public Sla restoreSla(UUID id) {
        SlaEntity updated = slaRepository.findByPublicId(id).orElseThrow(()-> new SlaNotFoundException(id));
        updated.setDeletedAt(null);
        updated.setActive(true);
        return slaPersistenceMapper.toDomain(slaRepository.saveAndFlush(updated));
    }

}
