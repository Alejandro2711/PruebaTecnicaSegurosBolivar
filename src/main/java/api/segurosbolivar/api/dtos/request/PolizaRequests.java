package api.segurosbolivar.api.dtos.request;

import api.segurosbolivar.domain.enums.CoberturaSalud;
import api.segurosbolivar.domain.enums.TipoDocumento;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * DTOs de request para operaciones de Pólizas.
 */
public class PolizaRequests {

    /** Datos de beneficiario para póliza de vida */
    public record BeneficiarioRequest(
            @NotNull(message = "El tipo de documento es requerido")
            TipoDocumento tipoDocumento,

            @NotBlank(message = "El número de documento es requerido")
            String numeroDocumento,

            @NotBlank(message = "Los nombres son requeridos")
            String nombres,

            @NotBlank(message = "Los apellidos son requeridos")
            String apellidos,

            @NotBlank(message = "El email es requerido")
            @Email(message = "El email no es válido")
            String email,

            String telefono,

            @NotNull(message = "La fecha de nacimiento es requerida")
            @Past(message = "La fecha de nacimiento debe ser en el pasado")
            LocalDate fechaNacimiento,

            @NotBlank(message = "El parentesco es requerido")
            String parentesco,

            @NotNull(message = "El porcentaje de beneficio es requerido")
            @Min(1) 
            @Max(100) 
            Integer porcentajeBeneficio
    ) {}

    /** Datos de vehículo para póliza de vehículo */
    public record VehiculoRequest(
            @NotBlank(message = "La placa es requerida")
            String placa,

            @NotBlank(message = "La marca es requerida")
            String marca,

            @NotBlank(message = "El modelo es requerido")
            String modelo,

            @NotNull(message = "El año es requerido")
            Integer anio,

            @NotBlank(message = "El color es requerido")
            String color,

            @NotBlank(message = "El VIN es requerido")
            String vin
    ) {}

    /** Datos de miembro familiar para póliza de salud */
    public record MiembroFamiliaRequest(
            @NotNull(message = "El tipo de documento es requerido")
            TipoDocumento tipoDocumento,

            @NotBlank(message = "El número de documento es requerido")
            String numeroDocumento,

            @NotBlank(message = "Los nombres son requeridos")
            String nombres,

            @NotBlank(message = "Los apellidos son requeridos")
            String apellidos,

            @NotBlank(message = "El email es requerido")
            @Email(message = "El email no es válido")
            String email,

            String telefono,

            @NotNull(message = "La fecha de nacimiento es requerida")
            @Past(message = "La fecha de nacimiento debe ser en el pasado")
            LocalDate fechaNacimiento,

            @NotBlank(message = "El parentesco es requerido")
            String parentesco,

            BigDecimal tarifaAdicional
    ) {}

    /**
     * Request para crear póliza de vida.
     * Regla: máximo 2 beneficiarios y sus porcentajes deben sumar 100%.
     */
    public record CrearPolizaVidaRequest(
            @NotNull(message = "El ID del cliente es requerido")
            Long clienteId,

            @NotNull(message = "La prima mensual es requerida")
            BigDecimal primaMensual,

            @NotNull(message = "El monto asegurado es requerido")
            BigDecimal montoAsegurado,
            
            @NotNull(message = "La fecha de inicio es requerida")
            LocalDate fechaInicio,
            
            LocalDate fechaFin,

            @Valid
            @Size(max = 2, message = "Una póliza de vida puede tener máximo 2 beneficiarios")
            List<BeneficiarioRequest> beneficiarios
    ) {}

    /**
     * Request para crear póliza de vehículo.
     * Un cliente puede tener N vehículos asegurados.
     */
    public record CrearPolizaVehiculoRequest(
            @NotNull(message = "El ID del cliente es requerido")
            Long clienteId,

            @NotNull(message = "La prima mensual es requerida")
            BigDecimal primaMensual,

            @NotNull(message = "La fecha de inicio es requerida")
            LocalDate fechaInicio,

            LocalDate fechaFin,

            @Valid
            @NotEmpty(message = "Debe incluir al menos un vehículo")
            List<VehiculoRequest> vehiculos
    ) {}

    /**
     * Request para crear póliza de salud.
     * La cobertura determina qué miembros pueden incluirse.
     */
    public record CrearPolizaSaludRequest(
            @NotNull(message = "El ID del cliente es requerido")
            Long clienteId,

            @NotNull(message = "La prima mensual es requerida")
            BigDecimal primaMensual,

            @NotNull(message = "La fecha de inicio es requerida")
            LocalDate fechaInicio,

            LocalDate fechaFin,

            @NotNull(message = "La cobertura es requerida")
            CoberturaSalud cobertura,

            @Valid
            List<MiembroFamiliaRequest> miembrosFamilia
    ) {}
}
