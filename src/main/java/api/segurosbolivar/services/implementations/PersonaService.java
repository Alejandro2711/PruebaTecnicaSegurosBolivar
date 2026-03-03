package api.segurosbolivar.services.implementations;

import org.springframework.stereotype.Service;

import api.segurosbolivar.domain.entities.Persona;
import api.segurosbolivar.domain.enums.TipoDocumento;
import api.segurosbolivar.persistence.repositories.interfaces.IPersonaRepository;
import api.segurosbolivar.services.interfaces.IPersonaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class PersonaService implements IPersonaService {

    private final IPersonaRepository personaRepository;

    @Override
    public Persona buscarPersonaPorNumeroDocumentoTipoDocumento(String numeroDocumento, TipoDocumento tipoDocumento) {
        return personaRepository.findByNumeroDocumentoAndTipoDocumento(numeroDocumento, tipoDocumento).orElse(null);
    }

    @Override
    public boolean existePersonaPorEmail(String email) {
        return personaRepository.existsByEmail(email);
    }


    
}
