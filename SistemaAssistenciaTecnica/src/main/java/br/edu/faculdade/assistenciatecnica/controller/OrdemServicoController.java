package br.edu.faculdade.assistenciatecnica.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import br.edu.faculdade.assistenciatecnica.model.Cliente;
import br.edu.faculdade.assistenciatecnica.model.OrdemServico;
import br.edu.faculdade.assistenciatecnica.service.OrdemServicoService;

@Component
public class OrdemServicoController {

    @Autowired
    private OrdemServicoService ordemServicoService;

    public OrdemServico cadastrar(Long clienteId, String equipamento, String defeito, String status, double valor) {
        Cliente cliente = ordemServicoService.listarClientes().stream().filter(c -> c.getId().equals(clienteId)).findFirst().orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado."));
        OrdemServico ordem = new OrdemServico(cliente, equipamento.trim(), defeito.trim(), status, valor);
        return ordemServicoService.salvar(ordem);
    }

    public OrdemServico atualizar(Long id, Long clienteId, String equipamento, String defeito, String status, double valor) {
        OrdemServico ordem = buscarPorId(id);
        Cliente cliente = ordemServicoService.listarClientes().stream().filter(c -> c.getId().equals(clienteId)).findFirst().orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado."));
        ordem.setCliente(cliente);
        ordem.setEquipamento(equipamento.trim());
        ordem.setDefeito(defeito.trim());
        ordem.setStatus(status);
        ordem.setValor(valor);
        return ordemServicoService.atualizar(ordem);
    }

    public void remover(Long id) { 
    	ordemServicoService.remover(id); 
    	}
    public List<OrdemServico> listar() {
    	return ordemServicoService.listar(); 
    	}
    public OrdemServico buscarPorId(Long id) { 
    	return ordemServicoService.buscarPorId(id);
    	}
    public List<Cliente> listarClientes() {
    	return ordemServicoService.listarClientes(); 
    	}
    public Cliente cadastrarCliente(String nome, String telefone, String email) {
        return ordemServicoService.cadastrarCliente(nome, telefone, email);
    }
}
