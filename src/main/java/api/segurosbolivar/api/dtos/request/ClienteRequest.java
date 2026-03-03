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
     * @param tipoDocumento El tipo de documento del cliente. Valores permitidos: CC, CE, NIT, PASAPORTE. Se valida que no sea nulo y que sea uno de los valores permitidos.
     * @param numeroDocumento El número de documento del cliente. Se valida que no sea nulo ni vacío, y que tenga un formato válido (solo dígitos o letras dependiendo del tipo de documento).
     * @param nombres Los nombres del cliente. No puede ser nulo ni vacío.
     * @param apellidos Los apellidos del cliente. No puede ser nulo ni vacío
     * @param email El email del cliente. No puede ser nulo ni vacío, y debe tener un formato válido.
     * @param telefono El teléfono del cliente. Puede ser nulo o vacío, pero si se proporciona debe tener un formato válido (solo dígitos, con o sin guiones).
     * @param fechaNacimiento La fecha de nacimiento del cliente. No puede ser nula, y debe ser una fecha en el pasado.
     */
    public record CrearClienteRequest(
        /***
         * El tipo de documento del cliente. Valores permitidos: CC, CE, NIT, PASAPORTE
         * Se valida que no sea nulo y que sea uno de los valores permitidos.
         */
            @NotNull(message = "El tipo de documento es requerido")
            TipoDocumento tipoDocumento,
        /***
         * El número de documento del cliente. Se valida que no sea nulo ni vacío, y que tenga un formato válido (solo dígitos o letras dependiendo del tipo de documento).
         */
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
     * @param nombres Los nuevos nombres del cliente. No puede ser nulo ni vacío.
     * @param apellidos Los nuevos apellidos del cliente. No puede ser nulo ni vacío.
     * @param email El nuevo email del cliente. No puede ser nulo ni vacío, y debe tener un formato válido.
     * @param telefono El nuevo teléfono del cliente. Puede ser nulo o vacío, pero si se proporciona debe tener un formato válido (solo dígitos, con o sin guiones).
     * @param fechaNacimiento La nueva fecha de nacimiento del cliente. No puede ser nula, y debe ser una fecha en el pasado.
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
