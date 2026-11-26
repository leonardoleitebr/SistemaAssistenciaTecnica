package br.edu.faculdade.assistenciatecnica.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import br.edu.faculdade.assistenciatecnica.model.Cliente;
import br.edu.faculdade.assistenciatecnica.model.OrdemServico;
import br.edu.faculdade.assistenciatecnica.repository.ClienteRepository;
import br.edu.faculdade.assistenciatecnica.repository.OrdemServicoRepository;

@Service
public class OrdemServicoService {

    @Autowired
    private OrdemServicoRepository ordemServicoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    public OrdemServico salvar(OrdemServico ordem) {
        validar(ordem);
        return ordemServicoRepository.save(ordem);
    }

    public List<OrdemServico> listar() {
        return ordemServicoRepository.findAll();
    }

    public OrdemServico buscarPorId(Long id) {
        return ordemServicoRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Ordem de serviço não encontrada."));
    }

    public OrdemServico atualizar(OrdemServico ordem) {
        if (ordem.getId() == null || !ordemServicoRepository.existsById(ordem.getId())) {
            throw new IllegalArgumentException("Ordem de serviço não encontrada.");
        }
        validar(ordem);
        return ordemServicoRepository.save(ordem);
    }

    public void remover(Long id) {
        if (id == null || !ordemServicoRepository.existsById(id)) {
            throw new IllegalArgumentException("Ordem de serviço não encontrada.");
        }
        ordemServicoRepository.deleteById(id);
    }

    @Transactional
    public Cliente cadastrarCliente(String nome, String telefone, String email) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do cliente é obrigatório.");
        }
        return clienteRepository.save(new Cliente(nome.trim(), telefone.trim(), email.trim()));
    }

    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }

    private void validar(OrdemServico ordem) {
        if (ordem.getCliente() == null || ordem.getCliente().getId() == null) {
            throw new IllegalArgumentException("Selecione um cliente.");
        }
        if (ordem.getEquipamento() == null || ordem.getEquipamento().isBlank()) {
            throw new IllegalArgumentException("O equipamento é obrigatório.");
        }
        if (ordem.getDefeito() == null || ordem.getDefeito().isBlank()) {
            throw new IllegalArgumentException("A descrição do defeito é obrigatória.");
        }
        if (!Double.isFinite(ordem.getValor()) || ordem.getValor() < 0) {
            throw new IllegalArgumentException("O valor do serviço não pode ser negativo.");
        }
        if (!List.of("Aberta", "Em andamento", "Concluída").contains(ordem.getStatus())) {
            throw new IllegalArgumentException("Selecione um status válido.");
        }
        Cliente cliente = clienteRepository.findById(ordem.getCliente().getId()).orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado."));
        ordem.setCliente(cliente);
    }
}
