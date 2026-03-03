package api.segurosbolivar.persistence.repositories.implementations;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import api.segurosbolivar.domain.entities.Persona;
import api.segurosbolivar.persistence.repositories.interfaces.IPersonaRepository;

/**
 * Repositorio para la entidad Persona, que extiende JpaRepository para proporcionar operaciones CRUD básicas y IPersonaRepository para operaciones personalizadas.
 */
@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long>, IPersonaRepository {

}
