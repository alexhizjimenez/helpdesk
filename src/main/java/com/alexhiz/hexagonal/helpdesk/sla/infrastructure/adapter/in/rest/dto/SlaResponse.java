package com.alexhiz.hexagonal.helpdesk.sla.infrastructure.adapter.in.rest.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import com.alexhiz.hexagonal.helpdesk.sla.domain.model.Sla;

import com.alexhiz.hexagonal.helpdesk.sla.domain.model.SlaPriotity;
import lombok.Builder;

@Builder
public record SlaResponse(
        UUID id,
        String name,
        SlaPriotity priority,
        String responseTimeMinutes,
        String resolutionTimeMinutes,
        Boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        LocalDateTime deletedAt) {

    public static SlaResponse from(Sla sla) {
        return SlaResponse.builder().id(sla.getPublicId()).name(sla.getName()).priority(sla.getPriority())
                .resolutionTimeMinutes(sla.getResolutionTimeMinutes()).responseTimeMinutes(sla.getResponseTimeMinutes())
                .active(sla.getActive()).createdAt(sla.getCreatedAt()).updatedAt(sla.getUpdatedAt())
                .deletedAt(sla.getDeletedAt()).build();
    }
}
