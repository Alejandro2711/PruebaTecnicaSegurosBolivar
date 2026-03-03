package api.segurosbolivar.persistence.repositories.interfaces;

import java.util.Optional;
import api.segurosbolivar.domain.entities.Persona;
import api.segurosbolivar.domain.enums.TipoDocumento;

public interface IPersonaRepository {
    Optional<Persona> findByNumeroDocumentoAndTipoDocumento(String numeroDocumento, TipoDocumento tipoDocumento);

    boolean existsByEmail(String email);
}
