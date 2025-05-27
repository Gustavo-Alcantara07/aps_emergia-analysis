import view.screens.TelaLogin;
import model.InicializadorBanco;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Cria a estrutura e insere dados no banco de dados
        InicializadorBanco.criarEstruturaInicial();

        // Abre a tela de login
        SwingUtilities.invokeLater(() -> {
            new TelaLogin().setVisible(true);
        });
    }
}
