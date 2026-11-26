package br.edu.faculdade.assistenciatecnica.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;
import java.util.Locale;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import br.edu.faculdade.assistenciatecnica.controller.OrdemServicoController;
import br.edu.faculdade.assistenciatecnica.model.Cliente;
import br.edu.faculdade.assistenciatecnica.model.OrdemServico;

public class TelaListagemOrdens extends JFrame {

    private static final long serialVersionUID = 1L;
	private final OrdemServicoController controller;
    private final DefaultTableModel modelo;
    private final JTable tabela;
    private final JLabel status;

    public TelaListagemOrdens(OrdemServicoController controller) {
        super("Ordens de Serviço");
        this.controller = controller;
        this.modelo = criarModelo();
        this.tabela = new JTable(modelo);
        this.status = new JLabel(" ");
        configurarJanela();
        configurarTabela();
        configurarBotoes();
        atualizarTabela();
    }

    public void atualizarTabela() {
        modelo.setRowCount(0);
        List<OrdemServico> ordens = controller.listar();
        for (OrdemServico ordem : ordens) {
            modelo.addRow(new Object[]{ordem.getId(), ordem.getCliente().getNome(), ordem.getEquipamento(),
                    ordem.getDefeito(), ordem.getStatus(), formatarValor(ordem.getValor()), ordem.getDataAbertura()});
        }
        status.setText(ordens.isEmpty() ? "Nenhuma ordem cadastrada." : ordens.size() + " ordem(ns) cadastrada(s).");
    }

    private DefaultTableModel criarModelo() {
        String[] colunas = {"ID", "Cliente", "Equipamento", "Defeito", "Status", "Valor", "Abertura"};
        return new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
    }

    private void configurarJanela() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1000, 430);
        setLocationRelativeTo(null);
    }

    private void configurarTabela() {
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(status, BorderLayout.NORTH);
    }

    private void configurarBotoes() {
        JButton botaoCliente = new JButton("Cadastrar cliente");
        JButton botaoIncluir = new JButton("Incluir ordem");
        JButton botaoAlterar = new JButton("Alterar");
        JButton botaoRemover = new JButton("Remover");
        botaoCliente.addActionListener(evento -> cadastrarCliente());
        botaoIncluir.addActionListener(evento -> incluir());
        botaoAlterar.addActionListener(evento -> alterar());
        botaoRemover.addActionListener(evento -> remover());
        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botoes.add(botaoCliente);
        botoes.add(botaoIncluir);
        botoes.add(botaoAlterar);
        botoes.add(botaoRemover);
        add(botoes, BorderLayout.SOUTH);
    }

    private void cadastrarCliente() {
        JTextField nome = new JTextField();
        JTextField telefone = new JTextField();
        JTextField email = new JTextField();
        JPanel painel = new JPanel(new GridLayout(3, 2, 5, 5));
        painel.add(new JLabel("Nome:")); painel.add(nome);
        painel.add(new JLabel("Telefone:")); painel.add(telefone);
        painel.add(new JLabel("E-mail:")); painel.add(email);
        int opcao = JOptionPane.showConfirmDialog(this, painel, "Cadastrar cliente", JOptionPane.OK_CANCEL_OPTION);
        if (opcao == JOptionPane.OK_OPTION) {
            try {
                Cliente cliente = controller.cadastrarCliente(nome.getText(), telefone.getText(), email.getText());
                JOptionPane.showMessageDialog(this, "Cliente " + cliente.getNome() + " cadastrado.");
            } catch (IllegalArgumentException ex) {
                mostrarAviso(ex.getMessage());
            }
        }
    }

    private void incluir() {
        if (controller.listarClientes().isEmpty()) {
            mostrarAviso("Cadastre pelo menos um cliente antes de abrir uma ordem.");
            return;
        }
        TelaFormularioOrdem formulario = new TelaFormularioOrdem(this, controller, null);
        if (formulario.exibir()) atualizarTabela();
    }

    private void alterar() {
        Long id = idSelecionado();
        if (id == null) return;
        try {
            TelaFormularioOrdem formulario = new TelaFormularioOrdem(this, controller, controller.buscarPorId(id));
            if (formulario.exibir()) atualizarTabela();
        } catch (IllegalArgumentException ex) { mostrarAviso(ex.getMessage()); }
    }

    private void remover() {
        Long id = idSelecionado();
        if (id == null) return;
        int confirmacao = JOptionPane.showConfirmDialog(this, "Deseja remover a ordem selecionada?",
                "Remover ordem", JOptionPane.YES_NO_OPTION);
        if (confirmacao != JOptionPane.YES_OPTION) return;
        try {
            controller.remover(id);
            atualizarTabela();
        } catch (IllegalArgumentException ex) { mostrarAviso(ex.getMessage()); }
    }

    private Long idSelecionado() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) { mostrarAviso("Selecione uma ordem de serviço."); return null; }
        return (Long) modelo.getValueAt(linha, 0);
    }

    private void mostrarAviso(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Atenção", JOptionPane.WARNING_MESSAGE);
    }

    private String formatarValor(double valor) {
        return String.format(Locale.forLanguageTag("pt-BR"), "R$ %.2f", valor);
    }
}
