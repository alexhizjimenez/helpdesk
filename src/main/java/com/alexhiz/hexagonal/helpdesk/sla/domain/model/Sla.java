package com.alexhiz.hexagonal.helpdesk.sla.domain.model;

import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Sla {
    @EqualsAndHashCode.Include
    private Long id;
    private UUID publicId;
    private String name;
    private SlaPriotity priority;
    private String responseTimeMinutes;
    private String resolutionTimeMinutes;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
}
