package api.segurosbolivar.api.dtos.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import api.segurosbolivar.api.dtos.response.ClienteResponse.DatosClienteResponse;
import api.segurosbolivar.domain.enums.CoberturaSalud;
import api.segurosbolivar.domain.enums.EstadoPoliza;
import api.segurosbolivar.domain.enums.TipoPoliza;

public class PolizaResponse {
/** Respuesta resumida de póliza */
    public record PolizaResumenResponse(
            Long id,
            String numeroPoliza,
            TipoPoliza tipoPoliza,
            EstadoPoliza estado,
            BigDecimal primaMensual,
            LocalDate fechaInicio,
            LocalDate fechaFin
    ) {}

    /** Respuesta de beneficiario */
    public record BeneficiarioResponse(
            Long id,
            String nombres,
            String apellidos,
            String numeroDocumento,
            String parentesco,
            Integer porcentajeBeneficio
    ) {}

    /** Respuesta de vehículo */
    public record VehiculoResponse(
            Long id,
            String placa,
            String marca,
            String modelo,
            Integer anio,
            String color
    ) {}

    /** Respuesta de miembro familiar */
    public record MiembroFamiliaResponse(
            Long id,
            String nombres,
            String apellidos,
            String parentesco,
            BigDecimal tarifaAdicional
    ) {}

    /** Respuesta detallada de póliza de vida */
    public record PolizaVidaResponse(
            Long id,
            String numeroPoliza,
            TipoPoliza tipoPoliza,
            EstadoPoliza estado,
            BigDecimal primaMensual,
            BigDecimal montoAsegurado,
            LocalDate fechaInicio,
            LocalDate fechaFin,
            DatosClienteResponse cliente,
            List<BeneficiarioResponse> beneficiarios
    ) {}

    /** Respuesta detallada de póliza de vehículo */
    public record PolizaVehiculoResponse(
            Long id,
            String numeroPoliza,
            TipoPoliza tipoPoliza,
            EstadoPoliza estado,
            BigDecimal primaMensual,
            LocalDate fechaInicio,
            LocalDate fechaFin,
            DatosClienteResponse cliente,
            List<VehiculoResponse> vehiculos
    ) {}

    /** Respuesta detallada de póliza de salud */
    public record PolizaSaludResponse(
            Long id,
            String numeroPoliza,
            TipoPoliza tipoPoliza,
            EstadoPoliza estado,
            BigDecimal primaMensual,
            CoberturaSalud cobertura,
            LocalDate fechaInicio,
            LocalDate fechaFin,
            DatosClienteResponse cliente,
            List<MiembroFamiliaResponse> miembrosFamilia
    ) {}
}
