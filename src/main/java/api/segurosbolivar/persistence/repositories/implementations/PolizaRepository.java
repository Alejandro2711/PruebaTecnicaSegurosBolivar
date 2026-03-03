package api.segurosbolivar.persistence.repositories.implementations;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import api.segurosbolivar.domain.entities.Poliza;
import api.segurosbolivar.persistence.repositories.interfaces.IPolizaRepository;

/**
 * Repositorio para la entidad Poliza, que extiende JpaRepository para proporcionar operaciones CRUD básicas y IPolizaRepository para operaciones personalizadas.
 */
@Repository
public interface PolizaRepository extends JpaRepository<Poliza, Long>, IPolizaRepository {

}
