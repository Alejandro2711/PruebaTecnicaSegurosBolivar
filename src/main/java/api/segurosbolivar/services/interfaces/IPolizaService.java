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

    List<PolizaResumenResponse> listarResumenPorCliente(Long clienteId);

    Object detallePoliza(String numeroPoliza);

    List<BeneficiarioResponse> listarBeneficiarios(String numeroPoliza);

    PolizaVidaResponse creaPolizaVida(CrearPolizaVidaRequest request);

    PolizaSaludResponse creaPolizaSalud(CrearPolizaSaludRequest request);

    PolizaVehiculoResponse creaPolizaVehiculo(CrearPolizaVehiculoRequest request);

}
