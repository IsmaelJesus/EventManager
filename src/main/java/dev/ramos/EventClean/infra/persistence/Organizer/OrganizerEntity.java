package dev.ramos.EventClean.infra.persistence.Organizer;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "organizer_tb")
public record OrganizerEntity(
        @Id
        @GeneratedValue(strategy = GenerationType.UUID)
        UUID id,
        String name,
        String surname,
        String cpf,
        String phone) {
}
