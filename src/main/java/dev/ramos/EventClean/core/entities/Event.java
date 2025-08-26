package dev.ramos.EventClean.core.entities;

import dev.ramos.EventClean.core.Enums.EventStatusEnum;
import dev.ramos.EventClean.core.Enums.EventTypeEnum;

import java.time.LocalDateTime;

public record Event (Long id, String identifier, String name, LocalDateTime startDate, LocalDateTime finishDate, String description,
                     int capacity, EventStatusEnum eventStatus, EventTypeEnum eventType, Address address, Organizer organizer) {

}
