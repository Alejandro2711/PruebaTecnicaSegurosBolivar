package api.segurosbolivar.api.dtos.request;

import api.segurosbolivar.domain.enums.TipoDocumento;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

/**
 * DTOs de request para operaciones de Cliente.
 */
public class ClienteRequest{

    /**
     * Request para crear un cliente.
     */
    public record CrearClienteRequest(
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
            LocalDate fechaNacimiento
    ) {}

    /**
     * Request para actualizar un cliente.
     */
    public record ActualizarClienteRequest(
            String nombres,
            String apellidos,
            @Email(message = "El email no es válido")
            String email,
            String telefono,
            @Past(message = "La fecha de nacimiento debe ser en el pasado")
            LocalDate fechaNacimiento
    ) {}
}
