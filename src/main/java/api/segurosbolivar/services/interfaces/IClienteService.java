package api.segurosbolivar.services.interfaces;

import java.util.List;

import api.segurosbolivar.api.dtos.request.ClienteRequest.ActualizarClienteRequest;
import api.segurosbolivar.api.dtos.request.ClienteRequest.CrearClienteRequest;
import api.segurosbolivar.api.dtos.response.ClienteResponse.DatosClienteResponse;
import api.segurosbolivar.domain.entities.Cliente;

public interface IClienteService {

    /**
     * Crea un nuevo cliente en el sistema. Este método recibe un objeto CrearClienteRequest que contiene los datos necesarios para crear un cliente, como el tipo y número de documento, nombres, apellidos, email, teléfono y fecha de nacimiento. El método valida que no exista un cliente activo con el mismo email o con el mismo tipo y número de documento antes de crear el nuevo cliente. Si la validación es exitosa, se crea un nuevo registro de persona (si no existe) y un nuevo registro de cliente asociado a esa persona. Finalmente, devuelve un objeto DatosClienteResponse que contiene los datos del cliente creado.
     * @param request El objeto CrearClienteRequest que contiene los datos necesarios para crear un cliente.
     * @return Un objeto DatosClienteResponse que contiene los datos del cliente creado.
     */
    DatosClienteResponse crear(CrearClienteRequest request);

    /**
     * Lista los clientes registrados en el sistema con paginación. Este método recibe dos parámetros, pagina y tamano, que se utilizan para determinar qué página de resultados devolver y cuántos clientes incluir en cada página. El método consulta la base de datos para obtener la lista de clientes según los parámetros de paginación y devuelve una lista de objetos DatosClienteResponse que contienen los datos de los clientes correspondientes a la página solicitada.
     * @param pagina El número de página a devolver (comenzando desde 0).
     * @param tamano El número de clientes a incluir en cada página.
     * @return Una lista de objetos DatosClienteResponse que contienen los datos de los clientes correspondientes a la página solicitada.
     */
    List<DatosClienteResponse> listar(int pagina, int tamano);

    /**
     * Obtiene los datos de un cliente por su ID. Este método recibe el ID del cliente que se desea obtener y consulta la base de datos para encontrar el cliente correspondiente. Si el cliente se encuentra, devuelve un objeto DatosClienteResponse que contiene los datos del cliente. Si el cliente no se encuentra, devuelve null o lanza una excepción según la implementación.
     * @param id El ID del cliente que se desea obtener.
     * @return Un objeto DatosClienteResponse que contiene los datos del cliente si se encuentra, o null/lanza una excepción si no se encuentra.
     */
    DatosClienteResponse obtenerPorId(Long id);

    /**
     * Obtiene un cliente por su ID. Este método recibe el ID del cliente que se desea obtener y consulta la base de datos para encontrar el cliente correspondiente. Si el cliente se encuentra, devuelve el objeto Cliente con todos sus datos. Si el cliente no se encuentra, devuelve null o lanza una excepción según la implementación.
     * @param id El ID del cliente que se desea obtener.
     * @return El objeto Cliente si se encuentra, o null/lanza una excepción si no se encuentra.
     */
    Cliente obtenerClientePorId(Long id);


    /**
     * Elimina un cliente por su ID. Este método recibe el ID del cliente que se desea eliminar y realiza una eliminación lógica marcando el cliente como inactivo en la base de datos. Si el cliente no se encuentra o ya está inactivo, no se realiza ninguna acción.
     * @param id El ID del cliente que se desea eliminar.
     */
    void eliminar(Long id);

    /**
     * Actualiza los datos de un cliente existente. Este método recibe el ID del cliente que se desea actualizar y un objeto ActualizarClienteRequest que contiene los nuevos datos para el cliente, como nombres, apellidos, email, teléfono y fecha de nacimiento. El método valida que el cliente exista y esté activo antes de realizar la actualización. También verifica que no exista otro cliente activo con el mismo email o con el mismo tipo y número de documento (si se actualizan). Si la validación es exitosa, se actualizan los datos del cliente en la base de datos y se devuelve un objeto DatosClienteResponse que contiene los datos actualizados del cliente.
     * @param id El ID del cliente que se desea actualizar.
     * @param request El objeto ActualizarClienteRequest que contiene los nuevos datos para el cliente.
     * @return Un objeto DatosClienteResponse que contiene los datos actualizados del cliente.
     */
    DatosClienteResponse actualizar(Long id, ActualizarClienteRequest request);

    /**
     * Verifica si existe un cliente activo con el ID proporcionado. Este método es útil para validar la existencia de un cliente antes de realizar operaciones que requieren que el cliente exista, como actualización o eliminación. Devuelve true si existe un cliente activo con el ID proporcionado, o false si no se encuentra o si el cliente está inactivo.
     * @param id El ID del cliente a verificar.
     * @return true si existe un cliente activo con el ID proporcionado, false en caso contrario.
     */
    boolean existePorId(Long id);
}
