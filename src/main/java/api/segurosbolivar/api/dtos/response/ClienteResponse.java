package api.segurosbolivar.api.dtos.response;

import java.time.LocalDate;

import api.segurosbolivar.domain.enums.TipoDocumento;

public class ClienteResponse {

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
