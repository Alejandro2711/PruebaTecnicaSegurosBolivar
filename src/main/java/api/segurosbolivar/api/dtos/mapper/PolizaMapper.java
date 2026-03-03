package api.segurosbolivar.api.dtos.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import api.segurosbolivar.api.dtos.request.PolizaRequests.BeneficiarioRequest;
import api.segurosbolivar.api.dtos.request.PolizaRequests.CrearPolizaSaludRequest;
import api.segurosbolivar.api.dtos.request.PolizaRequests.CrearPolizaVehiculoRequest;
import api.segurosbolivar.api.dtos.request.PolizaRequests.CrearPolizaVidaRequest;
import api.segurosbolivar.api.dtos.request.PolizaRequests.MiembroFamiliaRequest;
import api.segurosbolivar.api.dtos.request.PolizaRequests.VehiculoRequest;
import api.segurosbolivar.api.dtos.response.ClienteResponse.DatosClienteResponse;
import api.segurosbolivar.api.dtos.response.PolizaResponse.BeneficiarioResponse;
import api.segurosbolivar.api.dtos.response.PolizaResponse.MiembroFamiliaResponse;
import api.segurosbolivar.api.dtos.response.PolizaResponse.PolizaResumenResponse;
import api.segurosbolivar.api.dtos.response.PolizaResponse.PolizaSaludResponse;
import api.segurosbolivar.api.dtos.response.PolizaResponse.PolizaVehiculoResponse;
import api.segurosbolivar.api.dtos.response.PolizaResponse.PolizaVidaResponse;
import api.segurosbolivar.api.dtos.response.PolizaResponse.VehiculoResponse;
import api.segurosbolivar.domain.entities.Beneficiario;
import api.segurosbolivar.domain.entities.Cliente;
import api.segurosbolivar.domain.entities.MiembroFamilia;
import api.segurosbolivar.domain.entities.Poliza;
import api.segurosbolivar.domain.entities.PolizaSalud;
import api.segurosbolivar.domain.entities.PolizaVehiculo;
import api.segurosbolivar.domain.entities.PolizaVida;
import api.segurosbolivar.domain.entities.Vehiculo;

@Mapper(componentModel = "spring") 
public interface PolizaMapper {

    PolizaResumenResponse toResumenResponse(Poliza poliza);

    List<PolizaResumenResponse> toResumenResponseList(List<Poliza> polizas);

    @Mapping(target = "id", source = "cliente.id")
    @Mapping(target = "tipoDocumento", source = "cliente.persona.tipoDocumento")
    @Mapping(target = "numeroDocumento", source = "cliente.persona.numeroDocumento")
    @Mapping(target = "nombres", source = "cliente.persona.nombres")
    @Mapping(target = "apellidos", source = "cliente.persona.apellidos")
    @Mapping(target = "email", source = "cliente.persona.email")
    @Mapping(target = "telefono", source = "cliente.persona.telefono")
    @Mapping(target = "fechaNacimiento", source = "cliente.persona.fechaNacimiento")
    DatosClienteResponse toResponse(Cliente cliente);

    @Mapping(target = "id", source = "beneficiario.id")
    @Mapping(target = "nombres", source = "beneficiario.persona.nombres")
    @Mapping(target = "apellidos", source = "beneficiario.persona.apellidos")
    @Mapping(target = "numeroDocumento", source = "beneficiario.persona.numeroDocumento")
    @Mapping(target = "parentesco", source = "beneficiario.parentesco")
    @Mapping(target = "porcentajeBeneficio", source = "beneficiario.porcentajeBeneficio")
    BeneficiarioResponse toBeneficiarioResponse(Beneficiario beneficiario);

    @Mapping(target = "id", source = "miembro.id")
    @Mapping(target = "nombres", source = "miembro.persona.nombres")
    @Mapping(target = "apellidos", source = "miembro.persona.apellidos")
    @Mapping(target = "parentesco", source = "miembro.parentesco")
    MiembroFamiliaResponse toMiembroFamiliaResponse(MiembroFamilia miembro);

    VehiculoResponse toVehiculoResponse(Vehiculo vehiculo);

    List<BeneficiarioResponse> toBeneficiarioResponseList(List<Beneficiario> beneficiarios);

    List<MiembroFamiliaResponse> toMiembroFamiliaResponseList(List<MiembroFamilia> miembros);

    List<VehiculoResponse> toVehiculoResponseList(List<Vehiculo> vehiculos);

    PolizaSaludResponse toPolizaSaludResponse(PolizaSalud poliza);

    PolizaVidaResponse toPolizaVidaResponse(PolizaVida poliza);

    PolizaVehiculoResponse toPolizaVehiculoResponse(PolizaVehiculo poliza);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    @Mapping(target = "polizaVida", ignore = true)
    @Mapping(target = "persona.nombres", source = "beneficiarioRequest.nombres")
    @Mapping(target = "persona.apellidos", source = "beneficiarioRequest.apellidos")
    @Mapping(target = "persona.numeroDocumento", source = "beneficiarioRequest.numeroDocumento")
    @Mapping(target = "persona.tipoDocumento", source = "beneficiarioRequest.tipoDocumento")
    @Mapping(target = "persona.email", source = "beneficiarioRequest.email")
    @Mapping(target = "persona.telefono", source = "beneficiarioRequest.telefono")
    @Mapping(target = "persona.fechaNacimiento", source = "beneficiarioRequest.fechaNacimiento")
    @Mapping(target = "parentesco", source = "beneficiarioRequest.parentesco")
    @Mapping(target = "porcentajeBeneficio", source = "beneficiarioRequest.porcentajeBeneficio")
    Beneficiario toEntityBeneficiario(BeneficiarioRequest beneficiarioRequest);

    List<Beneficiario> toEntityBeneficiarioList(List<BeneficiarioRequest> beneficiarioRequests);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    @Mapping(target = "persona.nombres", source = "miembroRequest.nombres")
    @Mapping(target = "persona.apellidos", source = "miembroRequest.apellidos")
    @Mapping(target = "persona.numeroDocumento", source = "miembroRequest.numeroDocumento")
    @Mapping(target = "persona.tipoDocumento", source = "miembroRequest.tipoDocumento")
    @Mapping(target = "persona.email", source = "miembroRequest.email")
    @Mapping(target = "persona.telefono", source = "miembroRequest.telefono")
    @Mapping(target = "persona.fechaNacimiento", source = "miembroRequest.fechaNacimiento")
    @Mapping(target = "parentesco", source = "miembroRequest.parentesco")
    @Mapping(target = "polizaSalud", ignore = true)
    MiembroFamilia toEntityMiembroFamilia(MiembroFamiliaRequest miembroRequest);

    List<MiembroFamilia> toEntityMiembroFamiliaList(List<MiembroFamiliaRequest> miembroRequests);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    @Mapping(target = "polizaVehiculo", ignore = true)
    Vehiculo toEntityVehiculo(VehiculoRequest vehiculoRequest);

    List<Vehiculo> toEntityVehiculoList(List<VehiculoRequest> vehiculoRequests);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    @Mapping(target = "numeroPoliza", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "tipoPoliza", defaultValue = "SALUD", ignore = true)
    @Mapping(target = "estado", defaultValue = "ACTIVA", ignore = true)
    PolizaSalud toPolizaSalud(CrearPolizaSaludRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    @Mapping(target = "numeroPoliza", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "tipoPoliza", defaultValue = "VIDA", ignore = true)
    @Mapping(target = "estado", defaultValue = "ACTIVA", ignore = true)
    PolizaVida toPolizaVida(CrearPolizaVidaRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    @Mapping(target = "numeroPoliza", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "tipoPoliza", defaultValue = "VEHICULO", ignore = true)
    @Mapping(target = "estado", defaultValue = "ACTIVA", ignore = true)
    PolizaVehiculo toPolizaVehiculo(CrearPolizaVehiculoRequest request);

}
