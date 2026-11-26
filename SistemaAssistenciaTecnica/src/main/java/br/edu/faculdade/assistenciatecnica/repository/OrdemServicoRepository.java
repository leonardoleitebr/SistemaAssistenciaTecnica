package br.edu.faculdade.assistenciatecnica.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.edu.faculdade.assistenciatecnica.model.OrdemServico;

public interface OrdemServicoRepository extends JpaRepository<OrdemServico, Long> {
}
