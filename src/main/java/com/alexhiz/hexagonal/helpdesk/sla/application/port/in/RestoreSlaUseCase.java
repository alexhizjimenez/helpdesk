package com.alexhiz.hexagonal.helpdesk.sla.application.port.in;

import com.alexhiz.hexagonal.helpdesk.sla.domain.model.Sla;

import java.util.UUID;

public interface RestoreSlaUseCase {
    Sla restore(UUID id);
}
