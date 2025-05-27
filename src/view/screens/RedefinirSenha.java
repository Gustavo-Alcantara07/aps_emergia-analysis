package view.screens;

import model.UsuarioParaBD;

import javax.swing.*;
import java.awt.*;
import java.util.Objects;

public class RedefinirSenha extends JFrame {
    private final JTextField nomeField;
    private final JTextField emailField;
    private final JTextField cpfCnpjField;
    private final JPasswordField novaSenhaField;

    public RedefinirSenha() {
        super("Redefinir Senha - Emergia");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        ImageIcon bgIcon = new ImageIcon(Objects.requireNonNull(getClass().getResource("/view/resources/imagens/Login_Page.jpg")));
        JLabel background = new JLabel(bgIcon);
        background.setLayout(new BorderLayout());
        setContentPane(background);

        JPanel panel = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0, 0, 0, 150));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
            }
        };
        panel.setOpaque(false);
        panel.setPreferredSize(new Dimension(600, 500));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        gbc.gridy = 0;
        JLabel title = new JLabel("REDEFINIR SENHA", SwingConstants.CENTER);
        title.setFont(new Font("Dialog", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        panel.add(title, gbc);

        gbc.gridy = 1;
        JLabel nomeLabel = new JLabel("NOME", SwingConstants.CENTER);
        nomeLabel.setFont(new Font("Dialog", Font.BOLD, 16));
        nomeLabel.setForeground(Color.WHITE);
        panel.add(nomeLabel, gbc);

        gbc.gridy = 2;
        nomeField = new JTextField(25);
        nomeField.setFont(new Font("Dialog", Font.PLAIN, 16));
        nomeField.setHorizontalAlignment(JTextField.CENTER);
        panel.add(nomeField, gbc);

        gbc.gridy = 3;
        JLabel emailLabel = new JLabel("EMAIL", SwingConstants.CENTER);
        emailLabel.setFont(new Font("Dialog", Font.BOLD, 16));
        emailLabel.setForeground(Color.WHITE);
        panel.add(emailLabel, gbc);

        gbc.gridy = 4;
        emailField = new JTextField(25);
        emailField.setFont(new Font("Dialog", Font.PLAIN, 16));
        emailField.setHorizontalAlignment(JTextField.CENTER);
        panel.add(emailField, gbc);

        gbc.gridy = 5;
        JLabel cpfLabel = new JLabel("CPF/CNPJ", SwingConstants.CENTER);
        cpfLabel.setFont(new Font("Dialog", Font.BOLD, 16));
        cpfLabel.setForeground(Color.WHITE);
        panel.add(cpfLabel, gbc);

        gbc.gridy = 6;
        cpfCnpjField = new JTextField(25);
        cpfCnpjField.setFont(new Font("Dialog", Font.PLAIN, 16));
        cpfCnpjField.setHorizontalAlignment(JTextField.CENTER);
        panel.add(cpfCnpjField, gbc);

        gbc.gridy = 7;
        JLabel novaSenhaLabel = new JLabel("NOVA SENHA", SwingConstants.CENTER);
        novaSenhaLabel.setFont(new Font("Dialog", Font.BOLD, 16));
        novaSenhaLabel.setForeground(Color.WHITE);
        panel.add(novaSenhaLabel, gbc);

        gbc.gridy = 8;
        novaSenhaField = new JPasswordField(25);
        novaSenhaField.setFont(new Font("Dialog", Font.PLAIN, 16));
        novaSenhaField.setHorizontalAlignment(JTextField.CENTER);
        panel.add(novaSenhaField, gbc);

        gbc.gridy = 9;
        JButton redefinir = new JButton("SALVAR NOVA SENHA");
        redefinir.setFont(new Font("Dialog", Font.BOLD, 14));
        redefinir.setFocusPainted(false);
        redefinir.addActionListener(e -> {
            String nome = nomeField.getText().trim();
            String email = emailField.getText().trim();
            String cpf = cpfCnpjField.getText().trim();
            String novaSenha = new String(novaSenhaField.getPassword()).trim();

            if (nome.isEmpty() || email.isEmpty() || cpf.isEmpty() || novaSenha.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha todos os campos.");
            } else if (UsuarioParaBD.verificarUsuario(nome, email, cpf)) {
                boolean redefiniu = UsuarioParaBD.redefinirSenha(email, novaSenha);
                if (redefiniu) {
                    JOptionPane.showMessageDialog(this, "Senha redefinida com sucesso!");
                    dispose();
                    new TelaLogin().setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Erro ao atualizar a senha.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Dados não encontrados.");
            }
        });
        panel.add(redefinir, gbc);

        gbc.gridy = 10;
        JButton voltar = new JButton("VOLTAR");
        voltar.setFont(new Font("Dialog", Font.BOLD, 14));
        voltar.setFocusPainted(false);
        voltar.addActionListener(e -> {
            dispose();
            new TelaLogin().setVisible(true);
        });
        panel.add(voltar, gbc);

        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 150, 150));
        wrapper.setOpaque(false);
        wrapper.add(panel);
        background.add(wrapper, BorderLayout.CENTER);
    }
}
