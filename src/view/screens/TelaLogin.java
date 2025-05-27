package view.screens;

import model.Usuario;
import model.UsuarioParaBD;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Objects;

public class TelaLogin extends JFrame {
    private JTextField usuarioField;
    private JPasswordField senhaField;

    public TelaLogin() {
        super("Login - Emergia");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        ImageIcon bgIcon = new ImageIcon(Objects.requireNonNull(getClass().getResource("/view/resources/imagens/Login_Page.jpg")));
        JLabel background = new JLabel(bgIcon);
        background.setLayout(new BorderLayout());
        setContentPane(background);

        JPanel loginPanel = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0, 0, 0, 150));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
            }
        };
        loginPanel.setOpaque(false);
        loginPanel.setPreferredSize(new Dimension(450, 550));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        gbc.gridy = 0;
        JLabel loginLabel = new JLabel("LOGIN", SwingConstants.CENTER);
        loginLabel.setFont(new Font("Dialog", Font.BOLD, 28));
        loginLabel.setForeground(Color.WHITE);
        loginLabel.setHorizontalAlignment(SwingConstants.CENTER);
        loginPanel.add(loginLabel, gbc);

        gbc.gridy = 1;
        JLabel usuarioLabel = new JLabel("E-MAIL", SwingConstants.CENTER);
        usuarioLabel.setFont(new Font("Dialog", Font.BOLD, 16));
        usuarioLabel.setForeground(Color.WHITE);
        usuarioLabel.setHorizontalAlignment(SwingConstants.CENTER);
        loginPanel.add(usuarioLabel, gbc);

        gbc.gridy = 2;
        usuarioField = new JTextField(20);
        usuarioField.setFont(new Font("Dialog", Font.PLAIN, 16));
        usuarioField.setHorizontalAlignment(JTextField.CENTER);
        loginPanel.add(usuarioField, gbc);

        gbc.gridy = 3;
        JLabel senhaLabel = new JLabel("SENHA", SwingConstants.CENTER);
        senhaLabel.setFont(new Font("Dialog", Font.BOLD, 16));
        senhaLabel.setForeground(Color.WHITE);
        senhaLabel.setHorizontalAlignment(SwingConstants.CENTER);
        loginPanel.add(senhaLabel, gbc);

        gbc.gridy = 4;
        senhaField = new JPasswordField(20);
        senhaField.setFont(new Font("Dialog", Font.PLAIN, 16));
        senhaField.setHorizontalAlignment(JTextField.CENTER);
        loginPanel.add(senhaField, gbc);

        gbc.gridy = 5;
        JButton entrarButton = new JButton("ENTRAR");
        entrarButton.setFont(new Font("Dialog", Font.BOLD, 18));
        entrarButton.setFocusPainted(false);
        entrarButton.addActionListener(this::realizarLogin);
        loginPanel.add(entrarButton, gbc);

        gbc.gridy = 6;
        JButton criarContaButton = new JButton("CRIAR CONTA");
        estilizarLink(criarContaButton, Color.GREEN);
        criarContaButton.addActionListener(e -> {
            dispose();
            new TelaCadastro().setVisible(true);
        });
        loginPanel.add(criarContaButton, gbc);

        gbc.gridy = 7;
        JButton esqueceuSenhaButton = new JButton("ESQUECEU A SENHA");
        estilizarLink(esqueceuSenhaButton, Color.RED);
        esqueceuSenhaButton.addActionListener(e -> {
            dispose();
            new RedefinirSenha().setVisible(true);
        });
        loginPanel.add(esqueceuSenhaButton, gbc);

        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 100, 200));
        wrapper.setOpaque(false);
        wrapper.add(loginPanel);
        background.add(wrapper, BorderLayout.CENTER);
    }

    private void estilizarLink(AbstractButton b, Color cor) {
        b.setFont(new Font("Dialog", Font.BOLD, 14));
        b.setForeground(cor);
        b.setContentAreaFilled(false);
        b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void realizarLogin(ActionEvent e) {
        String email = usuarioField.getText().trim();
        String senha = new String(senhaField.getPassword());

        Usuario usuario = UsuarioParaBD.login(email, senha);

        if (usuario != null) {
            dispose();
            MainMenu menu = new MainMenu(usuario.getNome());
            menu.setVisible(true);
            menu.mostrarPaginaInicio(); // abre TelaInicio diretamente
        } else {
            JOptionPane.showMessageDialog(this, "Usuário ou senha incorretos.");
        }
    }
}
