package api.segurosbolivar.services.interfaces;

import java.util.List;

import api.segurosbolivar.api.dtos.request.PolizaRequests.CrearPolizaSaludRequest;
import api.segurosbolivar.api.dtos.request.PolizaRequests.CrearPolizaVehiculoRequest;
import api.segurosbolivar.api.dtos.request.PolizaRequests.CrearPolizaVidaRequest;
import api.segurosbolivar.api.dtos.response.PolizaResponse.BeneficiarioResponse;
import api.segurosbolivar.api.dtos.response.PolizaResponse.PolizaResumenResponse;
import api.segurosbolivar.api.dtos.response.PolizaResponse.PolizaSaludResponse;
import api.segurosbolivar.api.dtos.response.PolizaResponse.PolizaVehiculoResponse;
import api.segurosbolivar.api.dtos.response.PolizaResponse.PolizaVidaResponse;

public interface IPolizaService {

    /**
     * Lista un resumen de las pólizas asociadas a un cliente específico. Este método recibe el ID del cliente y consulta la base de datos para obtener una lista de pólizas asociadas a ese cliente. Devuelve una lista de objetos PolizaResumenResponse que contienen información resumida de cada póliza, como el número de póliza, tipo de póliza, estado y fecha de inicio. Esta funcionalidad es útil para mostrar al cliente un resumen de sus pólizas activas e inactivas.
     * @param clienteId El ID del cliente para el cual se desea listar el resumen de pólizas.
     * @return Una lista de objetos PolizaResumenResponse que contienen información resumida de las pólizas asociadas al cliente.
     */
    List<PolizaResumenResponse> listarResumenPorCliente(Long clienteId);

    /**
     * Obtiene los detalles de una póliza específica por su número de póliza. Este método recibe el número de póliza y consulta la base de datos para encontrar la póliza correspondiente. Si se encuentra la póliza, devuelve un objeto que contiene los detalles completos de la póliza, incluyendo información del cliente, tipo de póliza, estado, fecha de inicio, fecha de fin, cobertura y otros detalles relevantes. Si no se encuentra la póliza, devuelve null o lanza una excepción según la implementación.
     * @param numeroPoliza El número de póliza para el cual se desean obtener los detalles.
     * @return Un objeto que contiene los detalles completos de la póliza si se encuentra, o null/lanza una excepción si no se encuentra.
     */
    Object detallePoliza(String numeroPoliza);

    /**
     * Lista los beneficiarios asociados a una póliza específica. Este método recibe el número de póliza y consulta la base de datos para obtener la lista de beneficiarios asociados a esa póliza. Devuelve una lista de objetos BeneficiarioResponse que contienen información de cada beneficiario, como nombres, apellidos, fecha de nacimiento, relación con el asegurado y porcentaje de cobertura. Esta funcionalidad es útil para mostrar al cliente los beneficiarios que tiene registrados en cada una de sus pólizas.
     * @param numeroPoliza El número de póliza para el cual se desea listar los beneficiarios.
     * @return Una lista de objetos BeneficiarioResponse que contienen información de los beneficiarios asociados a la póliza.
     */
    List<BeneficiarioResponse> listarBeneficiarios(String numeroPoliza);

    /**
     * Crea una nueva póliza de vida para un cliente específico. Este método recibe un objeto CrearPolizaVidaRequest que contiene los datos necesarios para crear una póliza de vida, como el ID del cliente, la suma asegurada, la fecha de inicio, la fecha de fin y otros detalles relevantes. El método valida que el cliente exista y esté activo, y que no exista otra póliza de vida activa para ese cliente antes de crear la nueva póliza. Si la validación es exitosa, se crea un nuevo registro de póliza de vida en la base de datos y se devuelve un objeto PolizaVidaResponse que contiene los datos de la póliza creada.
     * @param request El objeto CrearPolizaVidaRequest que contiene los datos necesarios para crear una póliza de vida.
     * @return Un objeto PolizaVidaResponse que contiene los datos de la póliza de vida creada.
     */
    PolizaVidaResponse creaPolizaVida(CrearPolizaVidaRequest request);

    /**
     * Crea una nueva póliza de salud para un cliente específico. Este método recibe un objeto CrearPolizaSaludRequest que contiene los datos necesarios para crear una póliza de salud, como el ID del cliente, la cobertura, la fecha de inicio, la fecha de fin y otros detalles relevantes. El método valida que el cliente exista y esté activo, y que no exista otra póliza de salud activa para ese cliente antes de crear la nueva póliza. Si la validación es exitosa, se crea un nuevo registro de póliza de salud en la base de datos y se devuelve un objeto PolizaSaludResponse que contiene los datos de la póliza creada.
     * @param request El objeto CrearPolizaSaludRequest que contiene los datos necesarios para crear una póliza de salud.
     * @return Un objeto PolizaSaludResponse que contiene los datos de la póliza de salud creada.
     */
    PolizaSaludResponse creaPolizaSalud(CrearPolizaSaludRequest request);

    /**
     * Crea una nueva póliza de vehículo para un cliente específico. Este método recibe un objeto CrearPolizaVehiculoRequest que contiene los datos necesarios para crear una póliza de vehículo, como el ID del cliente, la marca, el modelo, el año del vehículo, la fecha de inicio, la fecha de fin y otros detalles relevantes. El método valida que el cliente exista y esté activo, y que no exista otra póliza de vehículo activa para ese cliente antes de crear la nueva póliza. Si la validación es exitosa, se crea un nuevo registro de póliza de vehículo en la base de datos y se devuelve un objeto PolizaVehiculoResponse que contiene los datos de la póliza creada.
     * @param request El objeto CrearPolizaVehiculoRequest que contiene los datos necesarios para crear una póliza de vehículo.
     * @return Un objeto PolizaVehiculoResponse que contiene los datos de la póliza de vehículo creada.
     */
    PolizaVehiculoResponse creaPolizaVehiculo(CrearPolizaVehiculoRequest request);

}
