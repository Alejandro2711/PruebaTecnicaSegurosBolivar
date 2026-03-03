package api.segurosbolivar.persistence.repositories.interfaces;

import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

import api.segurosbolivar.domain.entities.Cliente;
import api.segurosbolivar.domain.enums.TipoDocumento;
/**
 * Interfaz de repositorio para la entidad Cliente, que define las operaciones personalizadas que se pueden realizar sobre los clientes en la base de datos. Esta interfaz se implementa en ClienteRepository, que extiende JpaRepository para proporcionar operaciones CRUD básicas.
 */
public interface IClienteRepository {
    /**
     * Guarda un cliente en la base de datos. Si el cliente ya existe, se actualiza su información. Si no existe, se crea un nuevo registro. Se asegura que el número de documento y el email sean únicos para evitar duplicados en la base de datos.
     * @param cliente El cliente a guardar o actualizar.
     * @return El cliente guardado o actualizado con su ID asignado.
     * 
     */
    Cliente save(Cliente cliente);

    /**
     * Busca un cliente por su ID. Devuelve un Optional que contiene el cliente si se encuentra, o está vacío si no se encuentra o si el cliente está inactivo.
     * @param id El ID del cliente a buscar.
     * @return Un Optional que contiene el cliente encontrado o está vacío si no se encuentra o si el cliente está inactivo.
     */
    Optional<Cliente> findById(Long id);

    /**
     * Busca todos los clientes activos en la base de datos y los devuelve en una página. Se asegura que solo se devuelvan los clientes que están activos para evitar mostrar información de clientes inactivos.
     * @param pageable La información de paginación para limitar el número de clientes devueltos en una sola consulta.
     * @return Una página de clientes activos encontrados en la base de datos.
     */
    Page<Cliente> findAll(Pageable pageable);

    /**
     * Elimina un cliente por su ID. En lugar de eliminar físicamente el registro de la base de datos, se marca el cliente como inactivo para mantener la integridad de los datos históricos y permitir auditoría. Si el cliente no se encuentra o ya está inactivo, no se realiza ninguna acción.
     * @param id El ID del cliente a eliminar.
     */
    void deleteById(Long id);

    /**
     * Verifica si existe un cliente activo con el mismo número de documento y tipo de documento. Esta verificación es importante para garantizar la unicidad de cada cliente en la base de datos y evitar duplicados que puedan causar problemas en la gestión de pólizas y otros servicios relacionados.
     * @param numeroDocumento El número de documento del cliente a verificar.
     * @param tipoDocumento El tipo de documento del cliente a verificar.
     * @return true si existe un cliente activo con el mismo número de documento y tipo de documento, false en caso contrario.
     */
    boolean existsByPersonaNumeroDocumentoAndPersonaTipoDocumentoAndActivoTrue(String numeroDocumento, TipoDocumento tipoDocumento);

    /**
     * Verifica si existe un cliente activo con el mismo email. Esta verificación es importante para garantizar la unicidad de cada cliente en la base de datos y evitar duplicados que puedan causar problemas en la gestión de pólizas y otros servicios relacionados.
     * @param email El email del cliente a verificar.   
     * @return true si existe un cliente activo con el mismo email, false en caso contrario.
     */
    boolean existsByPersonaEmailAndActivoTrue(String email);

    /**
     * Busca un cliente activo por el ID de su persona. Devuelve un Optional que contiene el cliente si se encuentra, o está vacío si no se encuentra o si el cliente está inactivo. Esta operación es útil para obtener la información del cliente a partir de los datos personales almacenados en la entidad Persona.
     * @param id El ID de la persona asociada al cliente a buscar.
     * @return Un Optional que contiene el cliente encontrado o está vacío si no se encuentra o si el cliente está inactivo.
     */
    Optional<Cliente> findByPersonaId(Long id);

    /**
     * Verifica si existe un cliente activo con el mismo ID. Esta verificación es importante para garantizar que solo se realicen operaciones sobre clientes que están activos en el sistema, evitando así problemas relacionados con la gestión de pólizas y otros servicios relacionados.
     * @param id El ID del cliente a verificar.
     * @return true si existe un cliente activo con el mismo ID, false en caso contrario
     */
    boolean existsByIdAndActivoTrue(Long id);
}
