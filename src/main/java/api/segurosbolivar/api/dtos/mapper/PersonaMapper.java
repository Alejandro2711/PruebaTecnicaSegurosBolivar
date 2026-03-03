package api.segurosbolivar.api.dtos.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import api.segurosbolivar.domain.entities.Persona;

@Mapper(componentModel = "spring") 
public interface PersonaMapper {


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    void updatePersonaFromDto(Persona dto, @MappingTarget Persona entity);
}
