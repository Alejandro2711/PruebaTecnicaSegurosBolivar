package api.segurosbolivar.domain.exceptions;

/**
 * Excepción cuando no se encuentra un recurso.
 * Equivale a tus excepciones de dominio en .NET
 */
public class RecursoNoEncontradoException extends RuntimeException {

    private final String recurso;
    private final Object identificador;
    private final String dato;

    public RecursoNoEncontradoException(String recurso, Object identificador, String dato) {
        super(String.format("%s con %s '%s' no fue encontrado", recurso, dato, identificador));
        this.recurso = recurso;
        this.dato = dato;
        this.identificador = identificador;
    }

    public String getRecurso() { return recurso; }
    public Object getIdentificador() { return identificador; }
    public String getDato() { return dato; }
}
