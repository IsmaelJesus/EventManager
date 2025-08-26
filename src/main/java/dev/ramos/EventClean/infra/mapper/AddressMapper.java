package dev.ramos.EventClean.infra.mapper;

import dev.ramos.EventClean.infra.dtos.AddressDto;
import dev.ramos.EventClean.infra.persistence.Address.AddressEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface AddressMapper {

    AddressMapper INSTANCE = Mappers.getMapper(AddressMapper.class);

    AddressEntity fromRecord(AddressDto record);

    @InheritInverseConfiguration
    AddressDto toRecord(AddressEntity address);
}
