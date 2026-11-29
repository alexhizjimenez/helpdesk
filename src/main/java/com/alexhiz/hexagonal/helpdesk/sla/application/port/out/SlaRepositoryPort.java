package com.alexhiz.hexagonal.helpdesk.sla.application.port.out;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.alexhiz.hexagonal.helpdesk.sla.domain.model.Sla;
import com.alexhiz.hexagonal.helpdesk.sla.domain.model.SlaPriotity;

public interface SlaRepositoryPort {
    Sla save(Sla sla);

    void delete(UUID id);

    Optional<Sla> getByPublicId(UUID id);

    List<Sla> findAll();

    boolean existsByPublicId(UUID id);

    boolean existsByName(String name);

    boolean existsByNameAndPublicIdNot(String name, UUID id);

    Optional<Sla> getByPriority(SlaPriotity priotity);

    Sla restoreSla(UUID id);

}
