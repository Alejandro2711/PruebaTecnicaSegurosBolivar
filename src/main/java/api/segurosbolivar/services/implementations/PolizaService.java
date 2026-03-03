package api.segurosbolivar.services.implementations;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import api.segurosbolivar.api.dtos.mapper.PersonaMapper;
import api.segurosbolivar.api.dtos.mapper.PolizaMapper;
import api.segurosbolivar.api.dtos.request.PolizaRequests.BeneficiarioRequest;
import api.segurosbolivar.api.dtos.request.PolizaRequests.CrearPolizaSaludRequest;
import api.segurosbolivar.api.dtos.request.PolizaRequests.CrearPolizaVehiculoRequest;
import api.segurosbolivar.api.dtos.request.PolizaRequests.CrearPolizaVidaRequest;
import api.segurosbolivar.api.dtos.response.PolizaResponse.BeneficiarioResponse;
import api.segurosbolivar.api.dtos.response.PolizaResponse.PolizaResumenResponse;
import api.segurosbolivar.api.dtos.response.PolizaResponse.PolizaSaludResponse;
import api.segurosbolivar.api.dtos.response.PolizaResponse.PolizaVehiculoResponse;
import api.segurosbolivar.api.dtos.response.PolizaResponse.PolizaVidaResponse;
import api.segurosbolivar.domain.entities.Beneficiario;
import api.segurosbolivar.domain.entities.Cliente;
import api.segurosbolivar.domain.entities.MiembroFamilia;
import api.segurosbolivar.domain.entities.Persona;
import api.segurosbolivar.domain.entities.Poliza;
import api.segurosbolivar.domain.entities.PolizaSalud;
import api.segurosbolivar.domain.entities.PolizaVehiculo;
import api.segurosbolivar.domain.entities.PolizaVida;
import api.segurosbolivar.domain.entities.Vehiculo;
import api.segurosbolivar.domain.enums.CoberturaSalud;
import api.segurosbolivar.domain.enums.EstadoPoliza;
import api.segurosbolivar.domain.enums.TipoPoliza;
import api.segurosbolivar.domain.exceptions.RecursoNoEncontradoException;
import api.segurosbolivar.domain.exceptions.ReglaNegocioException;
import api.segurosbolivar.persistence.repositories.interfaces.IPolizaRepository;
import api.segurosbolivar.services.interfaces.IClienteService;
import api.segurosbolivar.services.interfaces.IPersonaService;
import api.segurosbolivar.services.interfaces.IPolizaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class PolizaService implements IPolizaService{

    private final IPolizaRepository polizaRepository;
    private final IClienteService clienteService;
    private final IPersonaService personaService;
    private final PolizaMapper polizaMapper;
    private final PersonaMapper personaMapper;

    @Override
    public List<PolizaResumenResponse> listarResumenPorCliente(Long clienteId) {

        log.debug("Listando pólizas para cliente id: {}", clienteId);
        if (!clienteService.existePorId(clienteId)) {
            throw new RecursoNoEncontradoException("Cliente", clienteId, "id");
        }

        List<Poliza> polizas = polizaRepository.findByClienteId(clienteId);

        return polizaMapper.toResumenResponseList(polizas);

    }

    @Override
    public Object detallePoliza(String numeroPoliza) {
        log.debug("Obteniendo detalle de póliza número: {}", numeroPoliza);
        Poliza poliza = polizaRepository.findByNumeroPoliza(numeroPoliza)
                .orElseThrow(() -> new RecursoNoEncontradoException("Póliza", numeroPoliza, "número de póliza"));

        return switch (poliza.getTipoPoliza()) {
            case SALUD -> polizaMapper.toPolizaSaludResponse((PolizaSalud) poliza);
            case VIDA -> polizaMapper.toPolizaVidaResponse((PolizaVida) poliza);
            case VEHICULO -> polizaMapper.toPolizaVehiculoResponse((PolizaVehiculo) poliza);
        };
    }

    @Override
    public List<BeneficiarioResponse> listarBeneficiarios(String numeroPoliza) {
        log.debug("Listando beneficiarios para póliza número: {}", numeroPoliza);
        Poliza poliza = polizaRepository.findByNumeroPoliza(numeroPoliza)
                .orElseThrow(() -> new RecursoNoEncontradoException("Póliza", numeroPoliza, "número de póliza"));

        if (poliza.getTipoPoliza() != TipoPoliza.VIDA) {
            throw new IllegalArgumentException("La póliza no es de tipo VIDA, no tiene beneficiarios");
        }

        PolizaVida polizaVida = (PolizaVida) poliza;
        return polizaMapper.toBeneficiarioResponseList(polizaVida.getBeneficiarios());
    }

    @Override
    @Transactional
    public PolizaVidaResponse creaPolizaVida(CrearPolizaVidaRequest request) {

        log.debug("Creando póliza de vida con datos: {}", request);
        Cliente cliente = clienteService.obtenerClientePorId(request.clienteId());

        if (polizaRepository.existsByClienteIdAndTipoPolizaAndEstado(
            request.clienteId(), TipoPoliza.VIDA, EstadoPoliza.ACTIVA)) {
            throw new ReglaNegocioException("El cliente ya tiene una póliza de vida activa. Solo se permite una por cliente.");
        }

        if (request.beneficiarios() != null && request.beneficiarios().size() > 2) {
            throw new ReglaNegocioException("Una póliza de vida puede tener máximo 2 beneficiarios.");
        }

        if (request.beneficiarios() != null && !request.beneficiarios().isEmpty()) {
            int totalPorcentaje = request.beneficiarios().stream().mapToInt(BeneficiarioRequest::porcentajeBeneficio).sum();
            if (totalPorcentaje != 100) {
                throw new ReglaNegocioException(
                        "Los porcentajes de beneficio deben sumar 100%. Actual: " + totalPorcentaje + "%");
            }
        }

        PolizaVida polizaVida = polizaMapper.toPolizaVida(request);

        polizaVida.setCliente(cliente);
        polizaVida.setNumeroPoliza(generarNumeroPoliza("VID"));

        for (Beneficiario beneficiario : polizaVida.getBeneficiarios()) {
            beneficiario.setPolizaVida(polizaVida);
            Persona persona =personaService.buscarPersonaPorNumeroDocumentoTipoDocumento(beneficiario.getPersona().getNumeroDocumento(), beneficiario.getPersona().getTipoDocumento());

            if (persona != null) {
                personaMapper.updatePersonaFromDto(beneficiario.getPersona(), persona);
                beneficiario.setPersona(persona);
                if (personaService.existePersonaPorEmail(beneficiario.getPersona().getEmail()) && !persona.getEmail().equals(beneficiario.getPersona().getEmail())) {
                    throw new ReglaNegocioException("El email " + beneficiario.getPersona().getEmail() + " ya existe y no corresponde al beneficiario");
                }
            }
            else {
                if (personaService.existePersonaPorEmail(beneficiario.getPersona().getEmail())) {
                    throw new ReglaNegocioException("El email " + beneficiario.getPersona().getEmail() + " ya esta en uso");
                }
            }


        }

        PolizaVida polizaGuardada = (PolizaVida) polizaRepository.save(polizaVida);

        return polizaMapper.toPolizaVidaResponse(polizaGuardada);
    }

    @Override
    @Transactional
    public PolizaSaludResponse creaPolizaSalud(CrearPolizaSaludRequest request) {
        log.debug("Creando póliza de salud con datos: {}", request);
        Cliente cliente = clienteService.obtenerClientePorId(request.clienteId());

        validarCoberturaSalud(request);

        PolizaSalud polizaSalud = polizaMapper.toPolizaSalud(request);
        polizaSalud.setCliente(cliente);
        polizaSalud.setNumeroPoliza(generarNumeroPoliza("SAL"));

        for (MiembroFamilia miembroFamilia : polizaSalud.getMiembrosFamilia()) {
            miembroFamilia.setPolizaSalud(polizaSalud);

            Persona persona = personaService.buscarPersonaPorNumeroDocumentoTipoDocumento(miembroFamilia.getPersona().getNumeroDocumento(), miembroFamilia.getPersona().getTipoDocumento());
            
            if (persona != null) {
                personaMapper.updatePersonaFromDto(miembroFamilia.getPersona(), persona);
                miembroFamilia.setPersona(persona);
                if (personaService.existePersonaPorEmail(miembroFamilia.getPersona().getEmail()) && !persona.getEmail().equals(miembroFamilia.getPersona().getEmail())) {
                    throw new ReglaNegocioException("El email " + miembroFamilia.getPersona().getEmail() + " ya existe y no corresponde al miembro familiar");
                }
            }
            else {
                if (personaService.existePersonaPorEmail(miembroFamilia.getPersona().getEmail())) {
                    throw new ReglaNegocioException("El email " + miembroFamilia.getPersona().getEmail() + " ya esta en uso");
                }
            }
        }
        PolizaSalud polizaGuardada = (PolizaSalud) polizaRepository.save(polizaSalud);
        return polizaMapper.toPolizaSaludResponse(polizaGuardada);
    }

    @Override
    @Transactional
    public PolizaVehiculoResponse creaPolizaVehiculo(CrearPolizaVehiculoRequest request) {
        log.debug("Creando póliza de vehículo con datos: {}", request);
        Cliente cliente = clienteService.obtenerClientePorId(request.clienteId());

        PolizaVehiculo polizaVehiculo = polizaMapper.toPolizaVehiculo(request);
        polizaVehiculo.setCliente(cliente);
        polizaVehiculo.setNumeroPoliza(generarNumeroPoliza("VEH"));

        for (Vehiculo vehiculo : polizaVehiculo.getVehiculos()) {
            vehiculo.setPolizaVehiculo(polizaVehiculo);
        }

        PolizaVehiculo polizaGuardada = (PolizaVehiculo) polizaRepository.save(polizaVehiculo);
        return polizaMapper.toPolizaVehiculoResponse(polizaGuardada);
    }

    /** Genera un número único de póliza con prefijo del tipo */
    private String generarNumeroPoliza(String prefijo) {
        return prefijo + "-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    /**
     * Valida que los miembros familiares correspondan al tipo de cobertura de salud.
     */
    private void validarCoberturaSalud(CrearPolizaSaludRequest request) {
        if (request.cobertura() == CoberturaSalud.SOLO_CLIENTE) {
            if (request.miembrosFamilia() != null && !request.miembrosFamilia().isEmpty()) {
                throw new ReglaNegocioException(
                        "La cobertura SOLO_CLIENTE no permite agregar miembros familiares.");
            }
            return;
        }

        if (request.miembrosFamilia() == null || request.miembrosFamilia().isEmpty()) return;

        if (request.cobertura() == CoberturaSalud.CLIENTE_PADRES) {
            boolean tieneParentescosInvalidos = request.miembrosFamilia().stream()
                    .anyMatch(m -> !m.parentesco().equalsIgnoreCase("PADRE")
                            && !m.parentesco().equalsIgnoreCase("MADRE"));
            if (tieneParentescosInvalidos) {
                throw new ReglaNegocioException(
                        "La cobertura CLIENTE_PADRES solo permite miembros con parentesco PADRE o MADRE.");
            }
        }

        if (request.cobertura() == CoberturaSalud.CLIENTE_FAMILIA) {
            boolean tieneParentescosInvalidos = request.miembrosFamilia().stream()
                    .anyMatch(m -> !m.parentesco().equalsIgnoreCase("CONYUGE")
                            && !m.parentesco().equalsIgnoreCase("HIJO"));
            if (tieneParentescosInvalidos) {
                throw new ReglaNegocioException(
                        "La cobertura CLIENTE_FAMILIA solo permite miembros con parentesco CONYUGE o HIJO.");
            }
        }
    }

}
