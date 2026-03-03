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

    /** Datos de beneficiario para póliza de vida
     * @param tipoDocumento El tipo de documento del beneficiario. Valores permitidos: CC, CE, NIT, PASAPORTE. Se valida que no sea nulo y que sea uno de los valores permitidos.
     * @param numeroDocumento El número de documento del beneficiario. Se valida que no sea nulo ni vacío, y que tenga un formato válido (solo dígitos o letras dependiendo del tipo de documento).
     * @param nombres Los nombres del beneficiario. No puede ser nulo
     * @param apellidos Los apellidos del beneficiario. No puede ser nulo ni vacío
     * @param email El email del beneficiario. No puede ser nulo ni vacío, y debe tener un formato válido.
     * @param telefono El teléfono del beneficiario. Puede ser nulo o vacío, pero si se proporciona debe tener un formato válido (solo dígitos, con o sin guiones).
     * @param fechaNacimiento La fecha de nacimiento del beneficiario. No puede ser nula, y debe ser una fecha en el pasado.
     * @param parentesco El parentesco del beneficiario con el cliente titular de la póliza. No puede ser nulo ni vacío.
     * @param porcentajeBeneficio El porcentaje de beneficio asignado al beneficiario (debe sumar 100% entre todos los beneficiarios). No puede ser nulo, y debe estar entre 1 y 100.
     */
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

    /** Datos de vehículo para póliza de vehículo
     * @param placa La placa del vehículo. No puede ser nula ni vacía.
     * @param marca La marca del vehículo. No puede ser nula ni vacía.
     * @param modelo El modelo del vehículo. No puede ser nulo ni vacío.
     * @param anio El año del vehículo. No puede ser nulo, y debe ser un número positivo.
     * @param color El color del vehículo. No puede ser nulo ni vacío.
     * @param vin El número de identificación del vehículo (VIN). No puede ser nulo ni vacío, y debe tener un formato válido (17 caracteres alfanuméricos).
     */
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

    /** Datos de miembro familiar para póliza de salud
     * @param tipoDocumento El tipo de documento del miembro familiar. Valores permitidos: CC, CE, NIT, PASAPORTE. Se valida que no sea nulo y que sea uno de los valores permitidos.
     * @param numeroDocumento El número de documento del miembro familiar. Se valida que no sea nulo ni vacío, y que tenga un formato válido (solo dígitos o letras dependiendo del tipo de documento).
     * @param nombres Los nombres del miembro familiar. No puede ser nulo ni vacío.
     * @param apellidos Los apellidos del miembro familiar. No puede ser nulo ni vacío.
     * @param email El email del miembro familiar. No puede ser nulo ni vacío, y debe tener un formato válido.
     * @param telefono El teléfono del miembro familiar. Puede ser nulo o vacío, pero si se proporciona debe tener un formato válido (solo dígitos, con o sin guiones).
     * @param fechaNacimiento La fecha de nacimiento del miembro familiar. No puede ser nula, y debe ser una fecha en el pasado.
     * @param parentesco El parentesco del miembro familiar con el cliente titular de la póliza. No puede ser nulo ni vacío.
     * @param tarifaAdicional La tarifa adicional que se aplica al miembro familiar según la cobertura de la póliza de salud. No puede ser nula, y debe ser un número positivo.
     */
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
     * @param clienteId El ID del cliente titular de la póliza. No puede ser nulo, y debe corresponder a un cliente existente en el sistema.
     * @param primaMensual La prima mensual de la póliza. No puede ser nula, y debe ser un número positivo.
     * @param montoAsegurado El monto asegurado de la póliza. No puede ser nulo, y debe ser un número positivo.
     * @param fechaInicio La fecha de inicio de la póliza. No puede ser nula, y debe ser una fecha actual o futura.
     * @param fechaFin La fecha de fin de la póliza. Puede ser nula, pero si se proporciona debe ser una fecha posterior a la fecha de inicio.
     * @param beneficiarios La lista de beneficiarios de la póliza de vida. No puede ser nula, y debe contener máximo 2 beneficiarios. Cada beneficiario debe cumplir con las validaciones definidas en BeneficiarioRequest, y el porcentaje de beneficio asignado a cada beneficiario debe sumar 100% entre todos los beneficiarios.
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
     * @param clienteId El ID del cliente titular de la póliza. No puede ser nulo, y debe corresponder a un cliente existente en el sistema.
     * @param primaMensual La prima mensual de la póliza. No puede ser nula, y debe ser un número positivo.
     * @param fechaInicio La fecha de inicio de la póliza. No puede ser nula, y debe ser una fecha actual o futura.
     * @param fechaFin La fecha de fin de la póliza. Puede ser nula, pero si se proporciona debe ser una fecha posterior a la fecha de inicio.
     * @param vehiculos La lista de vehículos asegurados por la póliza de vehículo. No puede ser nula, y debe contener al menos un vehículo. Cada vehículo debe cumplir con las validaciones definidas en VehiculoRequest.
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
     * @param clienteId El ID del cliente titular de la póliza. No puede ser nulo, y debe corresponder a un cliente existente en el sistema.
     * @param primaMensual La prima mensual de la póliza. No puede ser nula, y debe ser un número positivo.
     * @param fechaInicio La fecha de inicio de la póliza. No puede ser nula, y debe ser una fecha actual o futura.
     * @param fechaFin La fecha de fin de la póliza. Puede ser nula, pero si se proporciona debe ser una fecha posterior a la fecha de inicio.
     * @param cobertura La cobertura de la póliza de salud. No puede ser nula, y debe ser uno de los valores permitidos en el enum CoberturaSalud (BASICA, COMPLETA, FAMILIAR).
     * @param miembrosFamilia La lista de miembros familiares incluidos en la póliza de salud. Puede ser nula o vacía si la cobertura no lo requiere, pero si se proporciona debe contener miembros familiares válidos según las reglas de la cobertura. Cada miembro familiar debe cumplir con las validaciones definidas en MiembroFamiliaRequest, y la tarifa adicional asignada a cada miembro familiar debe ser coherente con la cobertura de la póliza de salud.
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
