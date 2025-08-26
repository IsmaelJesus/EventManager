package dev.ramos.EventClean.core.entities;

import java.util.UUID;
public record Organizer(UUID id, String name, String surname, String cpf, String phone){
}
