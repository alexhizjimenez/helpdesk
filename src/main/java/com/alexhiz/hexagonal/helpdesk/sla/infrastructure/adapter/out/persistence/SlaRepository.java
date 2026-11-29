package com.alexhiz.hexagonal.helpdesk.sla.infrastructure.adapter.out.persistence;

import java.util.Optional;
import java.util.UUID;

import com.alexhiz.hexagonal.helpdesk.sla.domain.model.SlaPriotity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SlaRepository extends JpaRepository<SlaEntity, Long> {
    boolean existsByPublicId(UUID id);

    boolean existsByName(String name);

    boolean existsByNameAndPublicIdNot(String name, UUID id);

    boolean existsByPriority(SlaPriotity priority);

    Optional<SlaEntity> findByPriority(SlaPriotity name);
    
    Optional<SlaEntity> findByPublicId(UUID id);
    
    void deleteByPublicId(UUID id);
    
}
