package br.edu.faculdade.assistenciatecnica.view;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import br.edu.faculdade.assistenciatecnica.controller.OrdemServicoController;

public class TelaInicial extends JFrame {

   
	private static final long serialVersionUID = 1L;
	private final OrdemServicoController ordemServicoController;
    private TelaListagemOrdens telaListagem;

    public TelaInicial(OrdemServicoController ordemServicoController) {
        super("Sistema de Assistência Técnica");
        this.ordemServicoController = ordemServicoController;
        configurarJanela();
        configurarMenu();
        configurarConteudo();
    }

    private void configurarJanela() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 380);
        setLocationRelativeTo(null);
    }

    private void configurarMenu() {
        JMenuItem itemListar = new JMenuItem("Ordens de serviço");     
        itemListar.addActionListener(evento -> abrirListagem());
        
        JMenu menuOrdens = new JMenu("Atendimentos");
        menuOrdens.add(itemListar);
        
        JMenuBar barraMenu = new JMenuBar();
        barraMenu.add(menuOrdens);
        setJMenuBar(barraMenu);
    }

    private void configurarConteudo() {
        JLabel titulo = new JLabel("Sistema de Assistência Técnica", SwingConstants.CENTER);
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 22f));
        
        JLabel orientacao = new JLabel("Gerencie clientes e ordens de serviço.", SwingConstants.CENTER);
        
        JPanel centro = new JPanel(new GridLayout(2, 1));
        centro.add(titulo);
        centro.add(orientacao);
        add(centro, BorderLayout.CENTER);
    }

    private void abrirListagem() {
        if (telaListagem == null || !telaListagem.isDisplayable()) {
            telaListagem = new TelaListagemOrdens(ordemServicoController);
        }
        telaListagem.atualizarTabela();
        telaListagem.setVisible(true);
        telaListagem.toFront();
    }
}
