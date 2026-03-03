package api.segurosbolivar.persistence.repositories.implementations;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import api.segurosbolivar.domain.entities.Persona;
import api.segurosbolivar.persistence.repositories.interfaces.IPersonaRepository;

@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long>, IPersonaRepository {

}
