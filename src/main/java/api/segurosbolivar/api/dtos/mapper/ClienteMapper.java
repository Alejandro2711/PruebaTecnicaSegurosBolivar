package api.segurosbolivar.api.dtos.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import api.segurosbolivar.api.dtos.request.ClienteRequest.ActualizarClienteRequest;
import api.segurosbolivar.api.dtos.request.ClienteRequest.CrearClienteRequest;
import api.segurosbolivar.api.dtos.response.ClienteResponse.DatosClienteResponse;
import api.segurosbolivar.domain.entities.Cliente;
import api.segurosbolivar.domain.entities.Persona;

@Mapper(componentModel = "spring") 
public interface ClienteMapper {
    @Mapping(target = "id", source = "cliente.id")
    @Mapping(target = "tipoDocumento", source = "cliente.persona.tipoDocumento")
    @Mapping(target = "numeroDocumento", source = "cliente.persona.numeroDocumento")
    @Mapping(target = "nombres", source = "cliente.persona.nombres")
    @Mapping(target = "apellidos", source = "cliente.persona.apellidos")
    @Mapping(target = "email", source = "cliente.persona.email")
    @Mapping(target = "telefono", source = "cliente.persona.telefono")
    @Mapping(target = "fechaNacimiento", source = "cliente.persona.fechaNacimiento")
    DatosClienteResponse toResponse(Cliente cliente);

    List<DatosClienteResponse> toResponseList(List<Cliente> clientes);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    Persona toEntity(CrearClienteRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    @Mapping(target = "tipoDocumento", ignore = true)
    @Mapping(target = "numeroDocumento", ignore = true)
    Persona toEntity(ActualizarClienteRequest request);
}
