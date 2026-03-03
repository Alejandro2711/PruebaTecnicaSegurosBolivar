package api.segurosbolivar.api.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import api.segurosbolivar.api.dtos.request.ClienteRequest.ActualizarClienteRequest;
import api.segurosbolivar.api.dtos.request.ClienteRequest.CrearClienteRequest;
import api.segurosbolivar.api.dtos.response.ApiResponseApp;
import api.segurosbolivar.api.dtos.response.ClienteResponse.DatosClienteResponse;
import api.segurosbolivar.services.interfaces.IClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Controlador REST para operaciones CRUD de Clientes.
 *
 * <p>Endpoints disponibles:
 * <ul>
 *   <li>GET    /api/v1/clientes         - Listar todos los clientes</li>
 *   <li>GET    /api/v1/clientes/{id}    - Obtener cliente por ID</li>
 *   <li>POST   /api/v1/clientes         - Crear cliente</li>
 *   <li>PUT    /api/v1/clientes/{id}    - Actualizar cliente</li>
 *   <li>DELETE /api/v1/clientes/{id}    - Eliminar cliente</li>
 * </ul>
 */
@RestController
@RequestMapping("/api/v1/clientes")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Clientes", description = "Operaciones CRUD para gestión de clientes")
public class ClienteController {

    private final IClienteService clienteService;

    /**
     * Crea un nuevo cliente.
     *
     * @param request datos del cliente a crear
     * @return cliente creado con status 201
     */
    @PostMapping
    @Operation(summary = "Crear cliente", description = "Registra un nuevo cliente en el sistema")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Cliente creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "422", description = "Email o documento ya registrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<ApiResponseApp<DatosClienteResponse>> crear(
            @Valid @RequestBody CrearClienteRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponseApp.ok(
                        clienteService.crear(request), "Cliente creado exitosamente"));
    }

    /**
     * Lista todos los clientes activos con paginación.
     *
     * @param pagina número de página (default 0)
     * @param tamano tamaño de la página (default 20)
     * @return lista de clientes
     */
    @GetMapping
    @Operation(summary = "Listar clientes", description = "Obtiene todos los clientes activos paginados")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista obtenida exitosamente"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<ApiResponseApp<List<DatosClienteResponse>>> listar(
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "20") int tamano
    ) {
        return ResponseEntity.ok(
                ApiResponseApp.ok(
                        clienteService.listar(pagina, tamano)));
    }

    /**
     * Obtiene un cliente por su ID.
     *
     * @param id identificador único del cliente
     * @return datos del cliente
     */
    @GetMapping("/{id}")
    @Operation(summary = "Obtener cliente por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cliente encontrado"),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<ApiResponseApp<DatosClienteResponse>> obtener(
            @Parameter(description = "ID del cliente") @PathVariable Long id
    ) {
        return ResponseEntity.ok(
                ApiResponseApp.ok(
                        clienteService.obtenerPorId(id)));
    }

    /**
     * Actualiza los datos de un cliente existente.
     *
     * @param id identificador del cliente
     * @param request datos a actualizar
     * @return cliente actualizado
     */
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar cliente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cliente actualizado"),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<ApiResponseApp<DatosClienteResponse>> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ActualizarClienteRequest request
    ) {
        return ResponseEntity.ok(
                ApiResponseApp.ok(
                        clienteService.actualizar(id, request), "Cliente actualizado exitosamente"));
    }

        /**
     * Elimina lógicamente un cliente.
     *
     * @param id identificador del cliente a eliminar
     * @return respuesta 204 sin contenido
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar cliente", description = "Realiza una eliminación lógica del cliente")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Cliente eliminado"),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        clienteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
