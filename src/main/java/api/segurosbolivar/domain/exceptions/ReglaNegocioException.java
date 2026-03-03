package api.segurosbolivar.domain.exceptions;

/**
 * Excepción para violaciones de reglas de negocio.
 */
public class ReglaNegocioException extends RuntimeException {

    public ReglaNegocioException(String mensaje) {
        super(mensaje);
    }
}
