package dev.ramos.EventClean.infra.persistence.Address;

import jakarta.persistence.*;

@Entity
@Table(name = "Addresses_tb")
public record AddressEntity(
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        Long id,
        String city,
        String state,
        String street,
        int number) {
}
