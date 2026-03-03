package api.segurosbolivar.api.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import api.segurosbolivar.api.dtos.request.PolizaRequests.CrearPolizaSaludRequest;
import api.segurosbolivar.api.dtos.request.PolizaRequests.CrearPolizaVehiculoRequest;
import api.segurosbolivar.api.dtos.request.PolizaRequests.CrearPolizaVidaRequest;
import api.segurosbolivar.api.dtos.response.ApiResponseApp;
import api.segurosbolivar.api.dtos.response.PolizaResponse.BeneficiarioResponse;
import api.segurosbolivar.api.dtos.response.PolizaResponse.PolizaResumenResponse;
import api.segurosbolivar.api.dtos.response.PolizaResponse.PolizaSaludResponse;
import api.segurosbolivar.api.dtos.response.PolizaResponse.PolizaVehiculoResponse;
import api.segurosbolivar.api.dtos.response.PolizaResponse.PolizaVidaResponse;
import api.segurosbolivar.services.interfaces.IPolizaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Controlador REST para gestión de Pólizas.
 *
 * <p>Endpoints disponibles:
 * <ul>
 *   <li>GET  /api/v1/polizas/cliente/{clienteId}     - Listar pólizas de un cliente</li>
 *   <li>GET  /api/v1/polizas/{id}                    - Detalle de una póliza</li>
 *   <li>GET  /api/v1/polizas/{id}/beneficiarios      - Beneficiarios de una póliza de vida</li>
 *   <li>POST /api/v1/polizas/vida                    - Crear póliza de vida</li>
 *   <li>POST /api/v1/polizas/vehiculo                - Crear póliza de vehículo</li>
 *   <li>POST /api/v1/polizas/salud                   - Crear póliza de salud</li>
 * </ul>
 */
@RestController
@RequestMapping("/api/v1/polizas")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Pólizas", description = "Gestión de pólizas de vida, vehículo y salud")
public class PolizaController {

    private final IPolizaService polizaService;

    /**
     * Lista todas las pólizas de un cliente.
     *
     * @param clienteId identificador del cliente
     * @return lista de pólizas del cliente
     */
    @GetMapping("/cliente/{clienteId}")
    @Operation(summary = "Listar pólizas por cliente",
               description = "Obtiene todas las pólizas asociadas a un cliente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista obtenida exitosamente"),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<ApiResponseApp<List<PolizaResumenResponse>>> listarPorCliente(
            @Parameter(description = "ID del cliente") @PathVariable Long clienteId
    ) {
        return ResponseEntity.ok(
                ApiResponseApp.ok(polizaService.listarResumenPorCliente(clienteId)));
    }

    /**
     * Obtiene el detalle completo de una póliza según su tipo.
     *
     * @param numeroPoliza Número de la póliza
     * @return detalle de la póliza (tipo varía según VIDA, VEHICULO o SALUD)
     */
    @GetMapping("/{numeroPoliza}")
    @Operation(summary = "Obtener detalle de póliza",
               description = "Retorna el detalle completo de la póliza según su tipo")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Póliza encontrada"),
            @ApiResponse(responseCode = "404", description = "Póliza no encontrada"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<ApiResponseApp<Object>> obtenerDetalle(
            @Parameter(description = "Número Poliza") @PathVariable String numeroPoliza
    ) {
        return ResponseEntity.ok(ApiResponseApp.ok(polizaService.detallePoliza(numeroPoliza)));
    }

    /**
     * Lista los beneficiarios de una póliza de vida.
     *
     * @param numeroPoliza número de la póliza de vida
     * @return lista de beneficiarios
     */
    @GetMapping("/{numeroPoliza}/beneficiarios")
    @Operation(summary = "Listar beneficiarios de póliza de vida",
               description = "Obtiene los beneficiarios registrados en una póliza de vida")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Beneficiarios obtenidos"),
            @ApiResponse(responseCode = "404", description = "Póliza no encontrada"),
            @ApiResponse(responseCode = "422", description = "La póliza no es de tipo vida"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<ApiResponseApp<List<BeneficiarioResponse>>> listarBeneficiarios(
            @Parameter(description = "Número de la póliza de vida") @PathVariable String numeroPoliza
    ) {
        return ResponseEntity.ok(
                ApiResponseApp.ok(polizaService.listarBeneficiarios(numeroPoliza)));
    }

    /**
     * Crea una póliza de vida para un cliente.
     * Solo puede existir una póliza de vida activa por cliente.
     *
     * @param request datos de la póliza de vida
     * @return póliza creada con status 201
     */
    @PostMapping("/vida")
    @Operation(summary = "Crear póliza de vida",
               description = "Crea una póliza de vida. Solo se permite 1 activa por cliente. Máximo 2 beneficiarios.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Póliza creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado"),
            @ApiResponse(responseCode = "422", description = "Regla de negocio violada"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<ApiResponseApp<PolizaVidaResponse>> crearVida(
            @Valid @RequestBody CrearPolizaVidaRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponseApp.ok(
                        polizaService.creaPolizaVida(request), "Póliza de vida creada exitosamente"));
    }

    /**
     * Crea una póliza de vehículo para un cliente.
     * Un cliente puede tener múltiples pólizas de vehículo.
     *
     * @param request datos de la póliza con los vehículos a asegurar
     * @return póliza creada con status 201
     */
    @PostMapping("/vehiculo")
    @Operation(summary = "Crear póliza de vehículo",
               description = "Crea una póliza de vehículo. Un cliente puede tener N vehículos asegurados.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Póliza creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<ApiResponseApp<PolizaVehiculoResponse>> crearVehiculo(
            @Valid @RequestBody CrearPolizaVehiculoRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponseApp.ok(
                        polizaService.creaPolizaVehiculo(request), "Póliza de vehículo creada exitosamente"));
    }

    /**
     * Crea una póliza de salud para un cliente.
     *
     * @param request datos con tipo de cobertura y miembros familiares
     * @return póliza creada con status 201
     */
    @PostMapping("/salud")
    @Operation(summary = "Crear póliza de salud",
               description = "Crea una póliza de salud con cobertura: SOLO_CLIENTE, CLIENTE_PADRES o CLIENTE_FAMILIA")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Póliza creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado"),
            @ApiResponse(responseCode = "422", description = "Regla de cobertura violada"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<ApiResponseApp<PolizaSaludResponse>> crearSalud(
            @Valid @RequestBody CrearPolizaSaludRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponseApp.ok(
                        polizaService.creaPolizaSalud(request), "Póliza de salud creada exitosamente"));
    }
}
