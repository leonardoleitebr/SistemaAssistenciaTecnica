package br.edu.faculdade.assistenciatecnica;

import javax.swing.SwingUtilities;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import br.edu.faculdade.assistenciatecnica.controller.OrdemServicoController;
import br.edu.faculdade.assistenciatecnica.view.TelaInicial;

@SpringBootApplication
public class SistemaAssistenciaTecnicaApplication implements CommandLineRunner {

    @Autowired
    private OrdemServicoController ordemServicoController;

    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(SistemaAssistenciaTecnicaApplication.class);
        application.setHeadless(false);
        application.run(args);
    }

    @Override
    public void run(String... args) {
        SwingUtilities.invokeLater(() -> new TelaInicial(ordemServicoController).setVisible(true));
    }
}
