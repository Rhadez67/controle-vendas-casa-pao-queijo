package com.casadopaodequeijo.controlevendas;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class ControlevendasApplication {

    public static void main(String[] args) {
        // Configuramos o Spring para aceitar Interfaces Gráficas Desktop (headless = false)
        SpringApplicationBuilder builder = new SpringApplicationBuilder(ControlevendasApplication.class);
        builder.headless(false);
        ConfigurableApplicationContext context = builder.run(args);

        // Manda o Java abrir a nossa Tela Principal assim que o Spring terminar de ligar
        java.awt.EventQueue.invokeLater(() -> {
            MenuPrincipal telaPrincipal = context.getBean(MenuPrincipal.class);
            telaPrincipal.setVisible(true);
        });
    }
}