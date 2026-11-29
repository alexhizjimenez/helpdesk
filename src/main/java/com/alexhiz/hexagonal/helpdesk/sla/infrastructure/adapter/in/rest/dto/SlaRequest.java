package com.alexhiz.hexagonal.helpdesk.sla.infrastructure.adapter.in.rest.dto;

import com.alexhiz.hexagonal.helpdesk.sla.domain.model.Sla;

import com.alexhiz.hexagonal.helpdesk.sla.domain.model.SlaPriotity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record SlaRequest(
        @NotBlank(message = "name is required") String name,
        @NotNull(message = "priority is required") SlaPriotity priority,
        @NotBlank(message = "responseTimeMinutes is required") String responseTimeMinutes,
        @NotBlank(message = "resolutionTimeMinutes is required") String resolutionTimeMinutes,
        @NotNull Boolean active) {
    public Sla toDomain() {
        return Sla.builder().name(name).priority(priority).resolutionTimeMinutes(resolutionTimeMinutes)
                .responseTimeMinutes(responseTimeMinutes).active(active).build();
    }
}
