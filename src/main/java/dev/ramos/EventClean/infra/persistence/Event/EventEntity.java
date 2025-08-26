package dev.ramos.EventClean.infra.persistence.Event;

import dev.ramos.EventClean.core.Enums.EventStatusEnum;
import dev.ramos.EventClean.core.Enums.EventTypeEnum;
import dev.ramos.EventClean.infra.persistence.Address.AddressEntity;
import dev.ramos.EventClean.infra.persistence.Organizer.OrganizerEntity;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "events_tb")
public record EventEntity(
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        Long id,
        String identifier,
        String name,
        LocalDateTime startDate,
        LocalDateTime finishDate,
        String description,
        int capacity,
        //@Enumerated(EnumType.STRING) PODERIA UTILIZAR ESSA ENUM, MAS A REGRA FOI APLICADA DIRETO NO BANCO
        EventStatusEnum eventStatus,
        EventTypeEnum eventType,
        @ManyToOne
        AddressEntity address,
        @ManyToOne
        OrganizerEntity client) {
}
