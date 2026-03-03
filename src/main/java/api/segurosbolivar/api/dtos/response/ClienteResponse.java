package api.segurosbolivar.api.dtos.response;

import java.time.LocalDate;

import api.segurosbolivar.domain.enums.TipoDocumento;

public class ClienteResponse {

        /** Respuesta detallada de cliente
         * @param id El ID del cliente.
         * @param tipoDocumento El tipo de documento del cliente. Valores permitidos: CC, CE, NIT, PASAPORTE.
         * @param numeroDocumento El número de documento del cliente.
         * @param nombres Los nombres del cliente.
         * @param apellidos Los apellidos del cliente.
         * @param email El email del cliente.
         * @param telefono El teléfono del cliente.
         * @param fechaNacimiento La fecha de nacimiento del cliente.
         */
        public record DatosClienteResponse(
            Long id,
            TipoDocumento tipoDocumento,
            String numeroDocumento,
            String nombres,
            String apellidos,
            String email,
            String telefono,
            LocalDate fechaNacimiento
    ) {}

}
