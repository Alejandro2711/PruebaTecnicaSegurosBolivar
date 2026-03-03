package api.segurosbolivar.persistence.repositories.interfaces;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import api.segurosbolivar.domain.entities.Poliza;
import api.segurosbolivar.domain.entities.PolizaVida;
import api.segurosbolivar.domain.enums.EstadoPoliza;
import api.segurosbolivar.domain.enums.TipoPoliza;

public interface IPolizaRepository {
    
    Poliza save(Poliza poliza);

    List<Poliza> findByClienteId(Long clienteId);

    boolean existsByClienteIdAndTipoPolizaAndEstado(Long clienteId, TipoPoliza tipo, EstadoPoliza estado);

    Optional<Poliza> findByNumeroPoliza(String numeroPoliza);

    @Query("SELECT p FROM PolizaVida p WHERE p.cliente.id = :clienteId AND p.estado = 'ACTIVA'")
    Optional<PolizaVida> findPolizaVidaActivaByClienteId(@Param("clienteId") Long clienteId);

}
