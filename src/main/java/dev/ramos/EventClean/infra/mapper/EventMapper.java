package dev.ramos.EventClean.infra.mapper;

import dev.ramos.EventClean.core.entities.Event;
import dev.ramos.EventClean.infra.dtos.EventDto;
import dev.ramos.EventClean.infra.persistence.Address.AddressEntity;
import dev.ramos.EventClean.infra.persistence.Organizer.OrganizerEntity;
import dev.ramos.EventClean.infra.persistence.Event.EventEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface EventMapper {

//    EventMapper INSTANCE = Mappers.getMapper(EventMapper.class);


    Event fromRecord(EventDto eventDto);

    @InheritInverseConfiguration
    EventDto toRecord(Event eventEntity);
}
