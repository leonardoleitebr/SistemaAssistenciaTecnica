package br.edu.faculdade.assistenciatecnica.view;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import br.edu.faculdade.assistenciatecnica.controller.OrdemServicoController;
import br.edu.faculdade.assistenciatecnica.model.Cliente;
import br.edu.faculdade.assistenciatecnica.model.OrdemServico;

public class TelaFormularioOrdem extends JDialog {

    private static final long serialVersionUID = 1L;
	private final OrdemServicoController controller;
    private final OrdemServico ordem;
    private final JComboBox<Cliente> campoCliente;
    private final JTextField campoEquipamento;
    private final JTextField campoDefeito;
    private final JComboBox<String> campoStatus;
    private final JTextField campoValor;
    private boolean salvo;

    public TelaFormularioOrdem(TelaListagemOrdens janela, OrdemServicoController controller, OrdemServico ordem) {
        super(janela, true);
        this.controller = controller;
        this.ordem = ordem;
        setTitle(ordem == null ? "Nova ordem de serviço" : "Alterar ordem de serviço");
        setSize(440, 300);
        setLocationRelativeTo(janela);

        List<Cliente> clientes = controller.listarClientes();
        campoCliente = new JComboBox<>(clientes.toArray(new Cliente[0]));
        campoEquipamento = new JTextField();
        campoDefeito = new JTextField();
        campoStatus = new JComboBox<>(new String[]{"Aberta", "Em andamento", "Concluída"});
        campoValor = new JTextField();

        JPanel formulario = new JPanel(new GridLayout(5, 2, 8, 8));
        formulario.add(new JLabel("Cliente:"));
        formulario.add(campoCliente);
        formulario.add(new JLabel("Equipamento:"));
        formulario.add(campoEquipamento);
        formulario.add(new JLabel("Defeito informado:"));
        formulario.add(campoDefeito);
        formulario.add(new JLabel("Status:"));
        formulario.add(campoStatus);
        formulario.add(new JLabel("Valor (R$):"));
        formulario.add(campoValor);

        JButton botaoSalvar = new JButton("Salvar");
        JButton botaoCancelar = new JButton("Cancelar");
        botaoSalvar.addActionListener(evento -> salvar());
        botaoCancelar.addActionListener(evento -> dispose());
        
        JPanel botoes = new JPanel();
        botoes.add(botaoSalvar);
        botoes.add(botaoCancelar);
        add(formulario, BorderLayout.CENTER);
        add(botoes, BorderLayout.SOUTH);

        if (ordem != null) {
            campoCliente.setSelectedItem(ordem.getCliente());
            campoEquipamento.setText(ordem.getEquipamento());
            campoDefeito.setText(ordem.getDefeito());
            campoStatus.setSelectedItem(ordem.getStatus());
            campoValor.setText(String.valueOf(ordem.getValor()));
        }
    }

    private void salvar() {
        try {
            if (campoCliente.getSelectedItem() == null) {
                throw new IllegalArgumentException("Cadastre um cliente antes de criar uma ordem.");
            }
            double valor = Double.parseDouble(campoValor.getText().trim().replace(",", "."));
            Cliente cliente = (Cliente) campoCliente.getSelectedItem();
            if (ordem == null) {
                controller.cadastrar(cliente.getId(), campoEquipamento.getText(), campoDefeito.getText(),
                        (String) campoStatus.getSelectedItem(), valor);
            } else {
                controller.atualizar(ordem.getId(), cliente.getId(), campoEquipamento.getText(), campoDefeito.getText(),
                        (String) campoStatus.getSelectedItem(), valor);
            }
            salvo = true;
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Informe um valor numérico válido.", "Atenção", JOptionPane.WARNING_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }

    public boolean exibir() {
        setVisible(true);
        return salvo;
    }
}
