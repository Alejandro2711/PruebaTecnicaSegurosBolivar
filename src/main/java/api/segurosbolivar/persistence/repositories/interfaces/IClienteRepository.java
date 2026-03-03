package api.segurosbolivar.persistence.repositories.interfaces;

import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

import api.segurosbolivar.domain.entities.Cliente;
import api.segurosbolivar.domain.enums.TipoDocumento;

public interface IClienteRepository {
    Cliente save(Cliente persona);
    Optional<Cliente> findById(Long id);
    Page<Cliente> findAll(Pageable pageable);
    void deleteById(Long id);
    boolean existsByPersonaNumeroDocumentoAndPersonaTipoDocumentoAndActivoTrue(String numeroDocumento, TipoDocumento tipoDocumento);
    boolean existsByPersonaEmailAndActivoTrue(String email);
    Optional<Cliente> findByPersonaId(Long id);
    boolean existsByIdAndActivoTrue(Long id);
}
