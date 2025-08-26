package dev.ramos.EventClean.infra.dtos;

import dev.ramos.EventClean.core.Enums.EventStatusEnum;
import dev.ramos.EventClean.core.entities.Address;
import dev.ramos.EventClean.core.entities.Organizer;

import java.time.LocalDateTime;
import java.util.UUID;

public record EventDto (String identifier, String name, LocalDateTime startDate, LocalDateTime finishDate, String description,
                        int capacity, EventStatusEnum eventStatus, String eventType, Address address, Organizer organizer) {
}
