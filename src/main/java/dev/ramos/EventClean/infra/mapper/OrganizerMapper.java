package dev.ramos.EventClean.infra.mapper;

import dev.ramos.EventClean.core.entities.Organizer;
import dev.ramos.EventClean.infra.dtos.OrganizerDto;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface OrganizerMapper {

    OrganizerMapper INSTANCE = Mappers.getMapper(OrganizerMapper.class);

    Organizer fromRecord(OrganizerDto record);

    @InheritInverseConfiguration
    OrganizerDto toRecord(Organizer entity);
}
