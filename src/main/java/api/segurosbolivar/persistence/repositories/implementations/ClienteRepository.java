package api.segurosbolivar.persistence.repositories.implementations;

import org.springframework.data.jpa.repository.JpaRepository;

import api.segurosbolivar.domain.entities.Cliente;
import api.segurosbolivar.persistence.repositories.interfaces.IClienteRepository;

/**
 * Repositorio para la entidad Cliente, que extiende JpaRepository para proporcionar operaciones CRUD básicas y IClienteRepository para operaciones personalizadas.
 */
public interface ClienteRepository extends JpaRepository<Cliente, Long>, IClienteRepository{

}
