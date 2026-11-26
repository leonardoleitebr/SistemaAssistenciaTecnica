package br.edu.faculdade.assistenciatecnica.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.edu.faculdade.assistenciatecnica.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
