package api.segurosbolivar.persistence.repositories.interfaces;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import api.segurosbolivar.domain.entities.Poliza;
import api.segurosbolivar.domain.entities.PolizaVida;
import api.segurosbolivar.domain.enums.EstadoPoliza;
import api.segurosbolivar.domain.enums.TipoPoliza;

public interface IPolizaRepository {
    
    /**
     * Guarda una póliza en la base de datos. Este método se utiliza para crear una nueva póliza o actualizar una existente. Recibe un objeto Poliza que contiene los datos de la póliza a guardar y devuelve el objeto Poliza guardado, que incluye el ID generado por la base de datos y cualquier otra información actualizada durante el proceso de guardado.
     * @param poliza El objeto Poliza que se desea guardar en la base de datos.
     * @return El objeto Poliza guardado, que incluye el ID generado por la base de datos y cualquier otra información actualizada durante el proceso de guardado.
     */
    Poliza save(Poliza poliza);

    /**
     * Busca una póliza por su ID de cliente. Devuelve una lista de pólizas que pertenecen al cliente especificado. Este método es útil para obtener los detalles de todas las pólizas asociadas a un cliente específico, lo que permite realizar operaciones adicionales como actualización o eliminación.
     * @param clienteId El ID del cliente cuyas pólizas se desean buscar.
     * @return Una lista de pólizas encontradas para el cliente especificado.
     */
    List<Poliza> findByClienteId(Long clienteId);

    /**
     * Verifica si existe una póliza con el mismo clienteId, tipo de póliza y estado. Esta verificación es importante para evitar duplicados de pólizas en la base de datos y garantizar que cada cliente tenga una única póliza activa de un tipo específico.
     * @param clienteId El ID del cliente asociado a la póliza a verificar.
     * @param tipo El tipo de póliza a verificar (por ejemplo, VIDA, VEH
     * @param estado El estado de la póliza a verificar (por ejemplo, ACTIVA, INACTIVA).
     * @return true si existe una póliza con el mismo clienteId, tipo de póliza y estado, false en caso contrario.
     */
    boolean existsByClienteIdAndTipoPolizaAndEstado(Long clienteId, TipoPoliza tipo, EstadoPoliza estado);

    /**
     * Busca una póliza por su número de póliza. Devuelve un Optional que contiene la póliza si se encuentra, o está vacío si no se encuentra. Este método es útil para obtener los detalles de una póliza específica a partir de su número de póliza, lo que permite realizar operaciones adicionales como actualización o eliminación.
     * @param numeroPoliza El número de póliza a buscar.
     * @return Un Optional que contiene la póliza encontrada o está vacío si no se encuentra.
     */
    Optional<Poliza> findByNumeroPoliza(String numeroPoliza);

    /**
     * Busca una póliza de vida activa por el ID del cliente. Devuelve un Optional que contiene la póliza de vida si se encuentra, o está vacío si no se encuentra o si la póliza no está activa. Este método es útil para obtener los detalles de la póliza de vida activa asociada a un cliente específico, lo que permite realizar operaciones adicionales como actualización o eliminación.
     * @param clienteId El ID del cliente asociado a la póliza de vida a buscar
     * @return Un Optional que contiene la póliza de vida activa encontrada o está vacío si no se encuentra o si la póliza no está activa.
     */
    @Query("SELECT p FROM PolizaVida p WHERE p.cliente.id = :clienteId AND p.estado = 'ACTIVA'")
    Optional<PolizaVida> findPolizaVidaActivaByClienteId(@Param("clienteId") Long clienteId);

}
