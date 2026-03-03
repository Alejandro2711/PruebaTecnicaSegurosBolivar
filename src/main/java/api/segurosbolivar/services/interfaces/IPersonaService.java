package api.segurosbolivar.services.interfaces;

import api.segurosbolivar.domain.entities.Persona;
import api.segurosbolivar.domain.enums.TipoDocumento;

public interface IPersonaService {


    Persona BuscarPersonaPorNumeroDocumentoTipoDocumento(String numeroDocumento, TipoDocumento tipoDocumento);

    boolean existePersonaPorEmail(String email);

}
