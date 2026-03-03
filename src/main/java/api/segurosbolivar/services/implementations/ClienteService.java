package api.segurosbolivar.services.implementations;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import api.segurosbolivar.api.dtos.mapper.ClienteMapper;
import api.segurosbolivar.api.dtos.mapper.PersonaMapper;
import api.segurosbolivar.api.dtos.request.ClienteRequest.ActualizarClienteRequest;
import api.segurosbolivar.api.dtos.request.ClienteRequest.CrearClienteRequest;
import api.segurosbolivar.api.dtos.response.ClienteResponse.DatosClienteResponse;
import api.segurosbolivar.domain.entities.Cliente;
import api.segurosbolivar.domain.entities.Persona;
import api.segurosbolivar.domain.exceptions.RecursoNoEncontradoException;
import api.segurosbolivar.domain.exceptions.ReglaNegocioException;
import api.segurosbolivar.persistence.repositories.interfaces.IClienteRepository;
import api.segurosbolivar.services.interfaces.IClienteService;
import api.segurosbolivar.services.interfaces.IPersonaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ClienteService implements IClienteService {

    private final IClienteRepository clienteRepository;
    private final IPersonaService personaService;
    private final ClienteMapper clienteMapper;
    private final PersonaMapper personaMapper;
         

    @Override
    @Transactional
    public DatosClienteResponse crear(CrearClienteRequest request) {
        log.info("Creando cliente: {}", request.email());

        if (clienteRepository.existsByPersonaEmailAndActivoTrue(request.email())) {
            throw new ReglaNegocioException(
                "Ya existe una cliente con estos datos: " + request.email());
        }

        if (clienteRepository.existsByPersonaNumeroDocumentoAndPersonaTipoDocumentoAndActivoTrue(request.numeroDocumento(), request.tipoDocumento())) {
            throw new ReglaNegocioException(
                "Ya existe un cliente con "+ request.tipoDocumento() +" "+  request.numeroDocumento());
        }
        Persona persona = clienteMapper.toEntity(request);

        Persona personaGuardada = personaService.buscarPersonaPorNumeroDocumentoTipoDocumento(request.numeroDocumento(), request.tipoDocumento());

        Cliente clienteExistente = new Cliente();

        if (personaGuardada != null) {

            personaMapper.updatePersonaFromDto(persona, personaGuardada);
            persona = personaGuardada;
            clienteExistente = clienteRepository.findByPersonaId(personaGuardada.getId()).orElse(null);
        }

        Cliente cliente = Cliente.builder()
                .persona(persona)
                .activo(true)
                .build();

        if (clienteExistente != null) {
            cliente.setId(clienteExistente.getId());
        }

        Cliente clienteGuardado = clienteRepository.save(cliente);

        return clienteMapper.toResponse(clienteGuardado);
    }

    @Override
    public List<DatosClienteResponse> listar(int pagina, int tamano) {
        log.info("Listando clientes - Página: {}, Tamaño: {}", pagina, tamano);

        Page<Cliente> clientesPage = clienteRepository.findAll(PageRequest.of(pagina, tamano));

        return clienteMapper.toResponseList(clientesPage.filter(Cliente::getActivo).toList());
    }

    @Override
    public DatosClienteResponse obtenerPorId(Long id) {
        log.info("Obteniendo cliente por ID: {}", id);

        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ReglaNegocioException("Cliente no encontrado con ID: " + id));

        if (!cliente.getActivo()) {
            throw new ReglaNegocioException("Cliente no encontrado con ID: " + id);
        }

        return clienteMapper.toResponse(cliente);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        log.info("Eliminando cliente por ID: {}", id);

        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ReglaNegocioException("Cliente no encontrado con ID: " + id));

        if (!cliente.getActivo()) {
            throw new ReglaNegocioException("Cliente no encontrado con ID: " + id);
        }

        cliente.setActivo(false);
        clienteRepository.save(cliente);
    }

    @Override
    @Transactional
    public DatosClienteResponse actualizar(Long id, ActualizarClienteRequest request) {
        log.info("Actualizando cliente ID: {} con datos: {}", id, request);

        Cliente clienteExistente = clienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cliente", id, "id"));

        if (!clienteExistente.getActivo()) {
            throw new ReglaNegocioException("Cliente no encontrado con ID: " + id);
        }

        if (clienteRepository.existsByPersonaEmailAndActivoTrue(request.email()) && !clienteExistente.getPersona().getEmail().equals(request.email())) {
            throw new ReglaNegocioException(
                "Ya existe una cliente con estos datos: " + request.email());
        }

        Persona personaActualizada = clienteMapper.toEntity(request);
        personaActualizada.setId(clienteExistente.getPersona().getId());
        personaActualizada.setTipoDocumento(clienteExistente.getPersona().getTipoDocumento());
        personaActualizada.setNumeroDocumento(clienteExistente.getPersona().getNumeroDocumento());

        Cliente clienteActualizado = Cliente.builder()
                .id(clienteExistente.getId())
                .persona(personaActualizada)
                .activo(true)
                .build();

        Cliente clienteGuardado = clienteRepository.save(clienteActualizado);

        return clienteMapper.toResponse(clienteGuardado);
    }

    @Override
    public boolean existePorId(Long id) {
        return clienteRepository.existsByIdAndActivoTrue(id);
    }

    @Override
    public Cliente obtenerClientePorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cliente", id, "id"));
    }

}
