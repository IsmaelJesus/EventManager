package dev.ramos.EventClean.infra.persistence.Organizer;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface OrganizerRepository extends CrudRepository<OrganizerEntity, UUID> {
}
