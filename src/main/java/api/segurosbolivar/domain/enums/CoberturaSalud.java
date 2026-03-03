package api.segurosbolivar.domain.enums;

/**
 * Tipos de cobertura para póliza de salud.
 */
public enum CoberturaSalud {
    /** Solo aplica para el cliente titular */
    SOLO_CLIENTE,
    /** Aplica para el cliente y sus padres (tarifa adicional por cada padre) */
    CLIENTE_PADRES,
    /** Aplica para el cliente, esposa e hijos (tarifa adicional por cada uno) */
    CLIENTE_FAMILIA
}
