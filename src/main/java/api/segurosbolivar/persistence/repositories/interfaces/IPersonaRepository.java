package api.segurosbolivar.persistence.repositories.interfaces;

import java.util.Optional;
import api.segurosbolivar.domain.entities.Persona;
import api.segurosbolivar.domain.enums.TipoDocumento;

/**
 * Interfaz de repositorio personalizada para la entidad Persona, que define métodos específicos para consultas relacionadas con personas. Esta interfaz se extiende en PersonaRepository para proporcionar implementaciones de los métodos definidos aquí, además de las operaciones CRUD básicas proporcionadas por JpaRepository.
 */
public interface IPersonaRepository {

    /**
     * Busca una persona por su número de documento y tipo de documento. Devuelve un Optional que contiene la persona si se encuentra, o está vacío si no se encuentra. Esta operación es útil para validar la existencia de una persona en la base de datos antes de realizar operaciones relacionadas con clientes, pólizas u otros servicios.
     * @param numeroDocumento El número de documento de la persona a buscar.
     * @param tipoDocumento El tipo de documento de la persona a buscar.
     * @return Un Optional que contiene la persona encontrada o está vacío si no se encuentra.
     */
    Optional<Persona> findByNumeroDocumentoAndTipoDocumento(String numeroDocumento, TipoDocumento tipoDocumento);

    /**
     * Verifica si existe una persona con el mismo número de documento y tipo de documento. Esta verificación es importante para garantizar la unicidad de cada persona en la base de datos y evitar duplicados que puedan causar problemas en la gestión de clientes, pólizas y otros servicios relacionados.
     * @param numeroDocumento El número de documento de la persona a verificar.
     * @param tipoDocumento El tipo de documento de la persona a verificar.
     * @return true si existe una persona con el mismo número de documento y tipo de documento, false en caso contrario.
     */
    boolean existsByNumeroDocumentoAndTipoDocumento(String numeroDocumento, TipoDocumento tipoDocumento);

    /**
     * Verifica si existe una persona con el mismo email. Esta verificación es importante para garantizar la unicidad de cada persona en la base de datos y evitar duplicados que puedan causar problemas en la gestión de clientes, pólizas y otros servicios relacionados.
     * @param email El email de la persona a verificar.
     * @return true si existe una persona con el mismo email, false en caso contrario.
     */
    boolean existsByEmail(String email);
}
