package api.segurosbolivar.persistence.repositories.implementations;

import org.springframework.data.jpa.repository.JpaRepository;

import api.segurosbolivar.domain.entities.Cliente;
import api.segurosbolivar.persistence.repositories.interfaces.IClienteRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long>, IClienteRepository{

}
