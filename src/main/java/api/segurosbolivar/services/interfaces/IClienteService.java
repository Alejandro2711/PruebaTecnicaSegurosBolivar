package api.segurosbolivar.services.interfaces;

import java.util.List;

import api.segurosbolivar.api.dtos.request.ClienteRequest.ActualizarClienteRequest;
import api.segurosbolivar.api.dtos.request.ClienteRequest.CrearClienteRequest;
import api.segurosbolivar.api.dtos.response.ClienteResponse.DatosClienteResponse;
import api.segurosbolivar.domain.entities.Cliente;

public interface IClienteService {

    DatosClienteResponse crear(CrearClienteRequest request);

    List<DatosClienteResponse> listar(int pagina, int tamano);

    DatosClienteResponse obtenerPorId(Long id);

    Cliente obtenerClientePorId(Long id);


    void eliminar(Long id);

    DatosClienteResponse actualizar(Long id, ActualizarClienteRequest request);

    boolean existePorId(Long id);
}
